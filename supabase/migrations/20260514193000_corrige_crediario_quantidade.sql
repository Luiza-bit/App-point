-- ============================================================
-- FLUXUS PDV - Correção profissional do crediário por quantidade
-- Base ANAX: https://dldlwzczukfxcujekztq.supabase.co
-- Objetivo:
--   1) garantir paid_quantity nos itens;
--   2) impedir quantidade paga maior que quantidade vendida;
--   3) criar view leve para auditoria do saldo aberto por cliente;
--   4) manter compatibilidade com o app local-first.
-- ============================================================

alter table public.pdv_sale_items
  add column if not exists paid_quantity integer not null default 0;

alter table public.pdv_sale_items
  drop constraint if exists pdv_sale_items_quantity_positive;

alter table public.pdv_sale_items
  add constraint pdv_sale_items_quantity_positive
  check (quantity > 0);

alter table public.pdv_sale_items
  drop constraint if exists pdv_sale_items_paid_quantity_valid;

alter table public.pdv_sale_items
  add constraint pdv_sale_items_paid_quantity_valid
  check (paid_quantity >= 0 and paid_quantity <= quantity);

create index if not exists idx_pdv_sale_items_owner_open
on public.pdv_sale_items(owner_email, sale_local_id, paid_quantity, quantity);

create or replace view public.pdv_open_crediario_by_customer as
select
  s.owner_email,
  s.customer_local_id,
  coalesce(sum((si.quantity - si.paid_quantity) * si.unit_price_snapshot), 0)::numeric(14,2) as open_amount,
  coalesce(sum(si.quantity - si.paid_quantity), 0)::integer as open_quantity
from public.pdv_sales s
join public.pdv_sale_items si
  on si.owner_email = s.owner_email
 and si.sale_local_id = s.local_id
where s.payment_method = 'CREDIARIO'
  and s.status = 'PENDENTE_CREDIARIO'
  and (si.quantity - si.paid_quantity) > 0
  and s.customer_local_id is not null
group by s.owner_email, s.customer_local_id;

grant select on public.pdv_open_crediario_by_customer to authenticated;
