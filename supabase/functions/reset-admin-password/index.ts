import { createClient } from "https://esm.sh/@supabase/supabase-js@2";

const corsHeaders = {
  "Access-Control-Allow-Origin": "*",
  "Access-Control-Allow-Headers": "authorization, x-client-info, apikey, content-type",
};

async function sha256(value: string): Promise<string> {
  const data = new TextEncoder().encode(value);
  const hashBuffer = await crypto.subtle.digest("SHA-256", data);
  return Array.from(new Uint8Array(hashBuffer))
    .map((b) => b.toString(16).padStart(2, "0"))
    .join("");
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
    const { email, code, new_password } = await req.json();
    const normalizedEmail = String(email ?? "").trim().toLowerCase();
    const normalizedCode = String(code ?? "").trim();
    const newPassword = String(new_password ?? "");

    if (!normalizedEmail.includes("@") || !/^\d{6}$/.test(normalizedCode)) {
      return jsonResponse({ ok: false, message: "E-mail ou código inválido." }, 400);
    }

    if (newPassword.length < 4) {
      return jsonResponse({ ok: false, message: "A senha deve ter no mínimo 4 caracteres." }, 400);
    }

    const supabase = createClient(
      Deno.env.get("SUPABASE_URL")!,
      Deno.env.get("SUPABASE_SERVICE_ROLE_KEY")!,
      { auth: { persistSession: false } },
    );

    const { data: profile } = await supabase
      .from("pdv_profiles")
      .select("owner_email,recovery_email")
      .or(`owner_email.eq.${normalizedEmail},recovery_email.eq.${normalizedEmail}`)
      .limit(1)
      .maybeSingle();

    if (!profile) {
      return jsonResponse({ ok: false, message: "E-mail não encontrado." }, 404);
    }

    const ownerEmail = String(profile.owner_email).trim().toLowerCase();
    const codeHash = await sha256(
      `${normalizedEmail}:recovery:${normalizedCode}:${Deno.env.get("RECOVERY_CODE_PEPPER") ?? ""}`,
    );

    const { data: codeRow, error: codeError } = await supabase
      .from("pdv_recovery_codes")
      .select("id,attempt_count")
      .eq("email", normalizedEmail)
      .eq("purpose", "recovery")
      .eq("code_hash", codeHash)
      .eq("used", false)
      .gt("expires_at", new Date().toISOString())
      .order("created_at", { ascending: false })
      .limit(1)
      .maybeSingle();

    if (codeError || !codeRow) {
      await supabase.rpc("increment_pdv_recovery_attempts", {
        p_email: normalizedEmail,
        p_purpose: "recovery",
      });
      return jsonResponse({ ok: false, message: "Código incorreto, usado ou expirado." }, 400);
    }

    if (Number(codeRow.attempt_count ?? 0) >= 5) {
      await supabase.from("pdv_recovery_codes").update({ used: true }).eq("id", codeRow.id);
      return jsonResponse({ ok: false, message: "Código bloqueado. Solicite um novo." }, 429);
    }

    const { data: userId, error: userIdError } = await supabase.rpc("get_auth_user_id_by_email", {
      p_email: ownerEmail,
    });

    if (userIdError || !userId) {
      return jsonResponse({ ok: false, message: "Usuário Auth não encontrado." }, 404);
    }

    const { error: updateError } = await supabase.auth.admin.updateUserById(String(userId), {
      password: newPassword,
      email_confirm: true,
    });

    if (updateError) {
      return jsonResponse({ ok: false, message: "Não foi possível atualizar a senha Auth." }, 500);
    }

    await supabase.from("pdv_recovery_codes").update({ used: true }).eq("id", codeRow.id);
    await supabase.rpc("clean_pdv_recovery_codes");

    return jsonResponse({ ok: true, message: "Senha atualizada." });
  } catch (_error) {
    return jsonResponse({ ok: false, message: "Falha interna ao redefinir senha." }, 500);
  }
});
