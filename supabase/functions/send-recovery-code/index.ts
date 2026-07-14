import { createClient } from "https://esm.sh/@supabase/supabase-js@2";
import nodemailer from "npm:nodemailer@6.9.16";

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

function generateSixDigitCode(): string {
  const buffer = new Uint32Array(1);
  crypto.getRandomValues(buffer);
  const number = 100000 + (buffer[0] % 900000);
  return String(number);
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
    const { email, purpose: rawPurpose } = await req.json();
    const normalizedEmail = String(email ?? "").trim().toLowerCase();
    const purpose = normalizePurpose(rawPurpose);

    if (!normalizedEmail.includes("@") || !normalizedEmail.includes(".")) {
      return jsonResponse({ ok: false, message: "Informe um e-mail válido." }, 400);
    }

    const supabase = createClient(
      Deno.env.get("SUPABASE_URL")!,
      Deno.env.get("SUPABASE_SERVICE_ROLE_KEY")!,
      { auth: { persistSession: false } },
    );

    await supabase.rpc("clean_pdv_recovery_codes");

    if (purpose === "recovery") {
      const { data: profile } = await supabase
        .from("pdv_profiles")
        .select("owner_email,recovery_email")
        .or(`owner_email.eq.${normalizedEmail},recovery_email.eq.${normalizedEmail}`)
        .limit(1)
        .maybeSingle();

      if (!profile) {
        return jsonResponse({ ok: false, message: "E-mail não encontrado no Supabase." }, 404);
      }
    }

    // Código de uso único: qualquer código anterior do mesmo e-mail/finalidade é invalidado.
    await supabase
      .from("pdv_recovery_codes")
      .update({ used: true })
      .eq("email", normalizedEmail)
      .eq("purpose", purpose)
      .eq("used", false);

    const code = generateSixDigitCode();
    const codeHash = await sha256(
      `${normalizedEmail}:${purpose}:${code}:${Deno.env.get("RECOVERY_CODE_PEPPER") ?? ""}`,
    );
    const expiresAt = new Date(Date.now() + 10 * 60 * 1000).toISOString();

    const { error: insertError } = await supabase.from("pdv_recovery_codes").insert({
      email: normalizedEmail,
      code_hash: codeHash,
      expires_at: expiresAt,
      used: false,
      purpose,
      attempt_count: 0,
    });

    if (insertError) {
      return jsonResponse({ ok: false, message: "Não foi possível registrar o código." }, 500);
    }

    const transporter = nodemailer.createTransport({
      host: Deno.env.get("SMTP_HOST"),
      port: Number(Deno.env.get("SMTP_PORT") ?? "587"),
      secure: String(Deno.env.get("SMTP_SECURE") ?? "false") === "true",
      auth: {
        user: Deno.env.get("SMTP_USER"),
        pass: Deno.env.get("SMTP_PASS"),
      },
    });

    const subject = purpose === "verification"
      ? "Código de ativação - Fluxus PDV"
      : "Código de recuperação - Fluxus PDV";

    const title = purpose === "verification"
      ? "Código de ativação do Fluxus PDV"
      : "Código de recuperação do Fluxus PDV";

    await transporter.sendMail({
      from: Deno.env.get("SMTP_FROM") ?? "Fluxus PDV <no-reply@example.com>",
      to: normalizedEmail,
      subject,
      html: `
        <div style="font-family:Arial,sans-serif;color:#1f2937;line-height:1.5">
          <h2>${title}</h2>
          <p>Use o código abaixo para continuar:</p>
          <div style="font-size:28px;font-weight:700;letter-spacing:6px;padding:14px 18px;background:#eef7ff;border-radius:12px;display:inline-block;color:#0f172a">${code}</div>
          <p>Este código tem 6 dígitos, é de uso único e expira em 10 minutos.</p>
          <p>Se você não solicitou este código, ignore este e-mail.</p>
        </div>
      `,
      text: `${title}: ${code}. Este código é de uso único e expira em 10 minutos.`,
    });

    return jsonResponse({ ok: true, message: "Código enviado." });
  } catch (_error) {
    return jsonResponse({ ok: false, message: "Falha interna ao enviar o código." }, 500);
  }
});
