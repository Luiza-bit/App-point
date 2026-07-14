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

function moneyBr(value: unknown): string {
  const number = Number(value ?? 0);
  return number.toLocaleString("pt-BR", { style: "currency", currency: "BRL" });
}

Deno.serve(async (req) => {
  if (req.method === "OPTIONS") return new Response("ok", { headers: corsHeaders });

  try {
    const { email, sale_id, total, customer_name, payment_method } = await req.json();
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
      .select("sale_notifications,sale_email_notifications")
      .eq("owner_email", normalizedEmail)
      .maybeSingle();

    if (settings && (settings.sale_email_notifications === false || settings.sale_notifications === false)) {
      return jsonResponse({ ok: true, skipped: true, message: "Notificação de venda por e-mail desativada." });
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

    const customer = String(customer_name ?? "Cliente não informado");
    const method = String(payment_method ?? "Forma não informada");

    await transporter.sendMail({
      from: Deno.env.get("SMTP_FROM") ?? "Fluxus PDV <no-reply@example.com>",
      to: normalizedEmail,
      subject: "Venda realizada - Fluxus PDV",
      html: `<div style="font-family:Arial,sans-serif;color:#1f2937;line-height:1.5"><h2>Venda realizada</h2><p>Uma venda foi registrada no Fluxus PDV.</p><p><b>Venda local:</b> ${sale_id}</p><p><b>Cliente:</b> ${customer}</p><p><b>Forma:</b> ${method}</p><p><b>Total:</b> ${moneyBr(total)}</p></div>`,
      text: `Venda realizada no Fluxus PDV. Venda local: ${sale_id}. Cliente: ${customer}. Forma: ${method}. Total: ${moneyBr(total)}.`,
    });

    return jsonResponse({ ok: true });
  } catch (_error) {
    return jsonResponse({ ok: false, message: "Falha interna ao enviar alerta de venda." }, 500);
  }
});
