import { createClient } from "https://esm.sh/@supabase/supabase-js@2";
import nodemailer from "npm:nodemailer@6.9.16";

const corsHeaders = {
  "Access-Control-Allow-Origin": "*",
  "Access-Control-Allow-Headers": "authorization, x-client-info, apikey, content-type",
};

function jsonResponse(body: Record<string, unknown>, status = 200) {
  return new Response(JSON.stringify(body), {
    status,
    headers: { ...corsHeaders, "Content-Type": "application/json" },
  });
}

Deno.serve(async (req) => {
  if (req.method === "OPTIONS") return new Response("ok", { headers: corsHeaders });

  try {
    const { email, sale_id, total } = await req.json();
    const normalizedEmail = String(email ?? "").trim().toLowerCase();

    if (!normalizedEmail.includes("@")) {
      return jsonResponse({ ok: false, message: "E-mail inválido." }, 400);
    }

    const supabase = createClient(
      Deno.env.get("SUPABASE_URL")!,
      Deno.env.get("SUPABASE_SERVICE_ROLE_KEY")!,
      { auth: { persistSession: false } },
    );

    const { data: settings } = await supabase
      .from("pdv_notification_settings")
      .select("cancel_notifications,cancel_email_notifications")
      .eq("owner_email", normalizedEmail)
      .maybeSingle();

    if (settings && (settings.cancel_notifications === false || settings.cancel_email_notifications === false)) {
      return jsonResponse({ ok: true, skipped: true, message: "Notificação de cancelamento por e-mail desativada." });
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

    await transporter.sendMail({
      from: Deno.env.get("SMTP_FROM") ?? "Fluxus PDV <no-reply@example.com>",
      to: normalizedEmail,
      subject: "Alerta: venda cancelada - Fluxus PDV",
      html: `<div style="font-family:Arial,sans-serif;color:#1f2937;line-height:1.5"><h2>Venda cancelada</h2><p>Uma venda foi cancelada no Fluxus PDV.</p><p><b>Venda local:</b> ${sale_id}</p><p><b>Total:</b> R$ ${Number(total ?? 0).toFixed(2)}</p><p>Confira o histórico do sistema.</p></div>`,
      text: `Uma venda foi cancelada no Fluxus PDV. Venda local: ${sale_id}. Total: R$ ${Number(total ?? 0).toFixed(2)}. Confira o histórico do sistema.`,
    });

    return jsonResponse({ ok: true });
  } catch (_error) {
    return jsonResponse({ ok: false, message: "Falha interna ao enviar alerta." }, 500);
  }
});
