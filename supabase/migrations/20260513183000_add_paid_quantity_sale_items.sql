-- Fluxus PDV 4.6.8
-- Permite baixa parcial por produtos no crediário.
-- Quando um produto é marcado como pago, ele sai da cobrança do cliente
-- e a alteração sincroniza entre dispositivos pelo Supabase.

alter table public.pdv_sale_items
add column if not exists paid_quantity integer not null default 0;
