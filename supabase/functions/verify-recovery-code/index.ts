import { createClient } from "https://esm.sh/@supabase/supabase-js@2";

const corsHeaders = {
  "Access-Control-Allow-Origin": "*",
  "Access-Control-Allow-Headers": "authorization, x-client-info, apikey, content-type",
};

type CodePurpose = "recovery" | "verification";

async function sha256(value: string): Promise<string> {
  const data = new TextEncoder().encode(value);
  const hashBuffer = await crypto.subtle.digest("SHA-256", data);
  return Array.from(new Uint8Array(hashBuffer))
    .map((b) => b.toString(16).padStart(2, "0"))
    .join("");
}

function normalizePurpose(value: unknown): CodePurpose {
  return value === "verification" ? "verification" : "recovery";
}

function jsonResponse(body: Record<string, unknown>, status = 200) {
  return new Response(JSON.stringify(body), {
    status,
    headers: { ...corsHeaders, "Content-Type": "application/json" },
  });
}

Deno.serve(async (req) => {
  if (req.method === "OPTIONS") return new Response("ok", { headers: corsHeaders });

  try {
    const { email, code, purpose: rawPurpose } = await req.json();
    const normalizedEmail = String(email ?? "").trim().toLowerCase();
    const normalizedCode = String(code ?? "").trim();
    const purpose = normalizePurpose(rawPurpose);

    if (!normalizedEmail.includes("@") || !/^\d{6}$/.test(normalizedCode)) {
      return jsonResponse({ ok: false, message: "Código inválido." }, 400);
    }

    const supabase = createClient(
      Deno.env.get("SUPABASE_URL")!,
      Deno.env.get("SUPABASE_SERVICE_ROLE_KEY")!,
      { auth: { persistSession: false } },
    );

    const codeHash = await sha256(
      `${normalizedEmail}:${purpose}:${normalizedCode}:${Deno.env.get("RECOVERY_CODE_PEPPER") ?? ""}`,
    );

    const { data, error } = await supabase
      .from("pdv_recovery_codes")
      .select("id,attempt_count")
      .eq("email", normalizedEmail)
      .eq("purpose", purpose)
      .eq("code_hash", codeHash)
      .eq("used", false)
      .gt("expires_at", new Date().toISOString())
      .order("created_at", { ascending: false })
      .limit(1)
      .maybeSingle();

    if (error || !data) {
      // Aumenta tentativas dos códigos ativos deste e-mail/finalidade sem revelar dados.
      await supabase.rpc("increment_pdv_recovery_attempts", {
        p_email: normalizedEmail,
        p_purpose: purpose,
      });
      return jsonResponse({ ok: false, message: "Código incorreto, usado ou expirado." }, 400);
    }

    if (Number(data.attempt_count ?? 0) >= 5) {
      await supabase.from("pdv_recovery_codes").update({ used: true }).eq("id", data.id);
      return jsonResponse({ ok: false, message: "Código bloqueado por muitas tentativas. Solicite um novo." }, 429);
    }

    // Uso único: marca como usado imediatamente após validar.
    await supabase.from("pdv_recovery_codes").update({ used: true }).eq("id", data.id);
    await supabase.rpc("clean_pdv_recovery_codes");

    return jsonResponse({ ok: true, message: "Código confirmado." });
  } catch (_error) {
    return jsonResponse({ ok: false, message: "Falha interna ao validar o código." }, 500);
  }
});
