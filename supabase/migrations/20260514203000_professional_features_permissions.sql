-- Fluxus PDV 4.8.0 - recursos profissionais enxutos
-- Mantém a base leve no plano grátis: permissões ficam na tabela de usuários,
-- fechamento/recibos/exportações são calculados no app e não geram tabelas pesadas.

alter table if exists public.pdv_operator_users
  add column if not exists can_sell boolean not null default true,
  add column if not exists can_manage_products boolean not null default false,
  add column if not exists can_receive_payments boolean not null default true,
  add column if not exists can_view_reports boolean not null default false,
  add column if not exists can_cancel_sales boolean not null default false;

-- Views leves para conferência administrativa, sem duplicar dados.
create or replace view public.pdv_cash_closing_today as
select
  owner_email,
  coalesce(sum(total) filter (where status <> 'CANCELADA'), 0) as total_vendido,
  coalesce(sum(total) filter (where status <> 'CANCELADA' and payment_method = 'DINHEIRO'), 0) as dinheiro,
  coalesce(sum(total) filter (where status <> 'CANCELADA' and payment_method = 'PIX'), 0) as pix,
  coalesce(sum(total) filter (where status <> 'CANCELADA' and payment_method in ('CARTAO_DEBITO','CARTAO_CREDITO')), 0) as cartao,
  coalesce(sum(total) filter (where status <> 'CANCELADA' and payment_method = 'CREDIARIO'), 0) as crediario,
  coalesce(sum(discount) filter (where status <> 'CANCELADA'), 0) as descontos,
  count(*) filter (where status = 'CANCELADA') as vendas_canceladas,
  current_date as data_ref
from public.pdv_sales
where to_timestamp(created_at_ms / 1000)::date = current_date
group by owner_email;

-- Limpeza recomendada para manter Supabase enxuto. Execute manualmente no SQL Editor quando quiser.
-- delete from public.pdv_app_events where created_at_ms < ((extract(epoch from now() - interval '60 days')) * 1000)::bigint;
-- delete from public.pdv_recovery_codes where expires_at < now() - interval '2 days';
