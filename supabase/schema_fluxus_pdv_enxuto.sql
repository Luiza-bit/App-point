-- ============================================================
-- FLUXUS PDV - Supabase enxuto para plano grátis (500 MB)
-- Projeto: https://anaxolmolhexorfokofk.supabase.co
-- Uso: Supabase > SQL Editor > New Query > Run
-- ============================================================

create extension if not exists pgcrypto;

create or replace function public.set_updated_at()
returns trigger
language plpgsql
as $$
begin
  new.updated_at = now();
  return new;
end;
$$;

-- Perfil principal da conta. O e-mail é usado pelo Supabase Auth e mensagens;
-- o campo login é o apelido usado na tela Entrar.
create table if not exists public.pdv_profiles (
  owner_email text primary key,
  login text not null unique,
  full_name text not null,
  recovery_email text not null,
  terms_version text not null default '2.0',
  updated_at_ms bigint not null default 0,
  created_at timestamptz not null default now(),
  updated_at timestamptz not null default now(),
  constraint pdv_profiles_owner_email_lower check (owner_email = lower(owner_email)),
  constraint pdv_profiles_login_lower check (login = lower(login))
);

create table if not exists public.pdv_operator_users (
  id uuid primary key default gen_random_uuid(),
  owner_email text not null references public.pdv_profiles(owner_email) on delete cascade,
  local_id bigint not null,
  full_name text not null,
  username text not null,
  role text not null,
  recovery_email text,
  password_hash text not null default '',
  is_active boolean not null default true,
  updated_at_ms bigint not null default 0,
  created_at timestamptz not null default now(),
  updated_at timestamptz not null default now(),
  unique(owner_email, local_id),
  unique(owner_email, username)
);

create table if not exists public.pdv_categories (
  id uuid primary key default gen_random_uuid(),
  owner_email text not null references public.pdv_profiles(owner_email) on delete cascade,
  local_id bigint not null,
  name text not null,
  sort_order integer not null default 0,
  is_active boolean not null default true,
  updated_at_ms bigint not null default 0,
  created_at timestamptz not null default now(),
  updated_at timestamptz not null default now(),
  unique(owner_email, local_id)
);

create table if not exists public.pdv_products (
  id uuid primary key default gen_random_uuid(),
  owner_email text not null references public.pdv_profiles(owner_email) on delete cascade,
  local_id bigint not null,
  name text not null,
  price numeric(14,2) not null default 0,
  category_local_id bigint not null default 0,
  photo_url text,
  is_active boolean not null default true,
  created_at_ms bigint not null default 0,
  updated_at_ms bigint not null default 0,
  created_at timestamptz not null default now(),
  updated_at timestamptz not null default now(),
  unique(owner_email, local_id)
);

create table if not exists public.pdv_customers (
  id uuid primary key default gen_random_uuid(),
  owner_email text not null references public.pdv_profiles(owner_email) on delete cascade,
  local_id bigint not null,
  name text not null,
  phone text not null,
  is_active boolean not null default true,
  created_at_ms bigint not null default 0,
  created_at timestamptz not null default now(),
  updated_at timestamptz not null default now(),
  unique(owner_email, local_id)
);

create table if not exists public.pdv_sales (
  id uuid primary key default gen_random_uuid(),
  owner_email text not null references public.pdv_profiles(owner_email) on delete cascade,
  local_id bigint not null,
  user_local_id bigint not null,
  customer_local_id bigint,
  payment_method text not null,
  subtotal numeric(14,2) not null default 0,
  discount numeric(14,2) not null default 0,
  total numeric(14,2) not null default 0,
  status text not null,
  created_at_ms bigint not null default 0,
  created_at timestamptz not null default now(),
  updated_at timestamptz not null default now(),
  unique(owner_email, local_id)
);

create table if not exists public.pdv_sale_items (
  id uuid primary key default gen_random_uuid(),
  owner_email text not null references public.pdv_profiles(owner_email) on delete cascade,
  local_id bigint not null,
  sale_local_id bigint not null,
  product_local_id bigint not null,
  product_name_snapshot text not null,
  unit_price_snapshot numeric(14,2) not null default 0,
  quantity integer not null default 1,
  total_price numeric(14,2) not null default 0,
  paid_quantity integer not null default 0,
  created_at timestamptz not null default now(),
  unique(owner_email, local_id)
);

create table if not exists public.pdv_receivables (
  id uuid primary key default gen_random_uuid(),
  owner_email text not null references public.pdv_profiles(owner_email) on delete cascade,
  local_id bigint not null,
  customer_local_id bigint not null,
  sale_local_id bigint not null,
  original_amount numeric(14,2) not null default 0,
  paid_amount numeric(14,2) not null default 0,
  remaining_amount numeric(14,2) not null default 0,
  due_date_ms bigint,
  status text not null,
  created_at_ms bigint not null default 0,
  created_at timestamptz not null default now(),
  updated_at timestamptz not null default now(),
  unique(owner_email, local_id)
);

create table if not exists public.pdv_receivable_payments (
  id uuid primary key default gen_random_uuid(),
  owner_email text not null references public.pdv_profiles(owner_email) on delete cascade,
  local_id bigint not null,
  receivable_local_id bigint not null,
  amount numeric(14,2) not null default 0,
  payment_method text not null,
  note text,
  created_at_ms bigint not null default 0,
  created_at timestamptz not null default now(),
  unique(owner_email, local_id)
);


create table if not exists public.pdv_notification_settings (
  owner_email text primary key references public.pdv_profiles(owner_email) on delete cascade,
  sale_notifications boolean not null default true,
  cancel_notifications boolean not null default true,
  receivable_due_notifications boolean not null default true,
  sale_email_notifications boolean not null default false,
  cancel_email_notifications boolean not null default false,
  receivable_due_email_notifications boolean not null default false,
  updated_at timestamptz not null default now()
);

alter table public.pdv_notification_settings add column if not exists sale_email_notifications boolean not null default false;
alter table public.pdv_notification_settings add column if not exists cancel_email_notifications boolean not null default false;
alter table public.pdv_notification_settings add column if not exists receivable_due_email_notifications boolean not null default false;

create table if not exists public.pdv_app_events (
  id uuid primary key default gen_random_uuid(),
  owner_email text not null references public.pdv_profiles(owner_email) on delete cascade,
  event_id text not null,
  event_type text not null,
  title text not null,
  message text not null,
  sale_local_id bigint,
  total numeric(14,2),
  created_at_ms bigint not null default 0,
  origin_device_id text,
  created_at timestamptz not null default now(),
  unique(owner_email, event_id)
);

create table if not exists public.pdv_recovery_codes (
  id uuid primary key default gen_random_uuid(),
  email text not null,
  code_hash text not null,
  purpose text not null default 'recovery',
  expires_at timestamptz not null,
  used boolean not null default false,
  attempt_count smallint not null default 0,
  created_at timestamptz not null default now()
);

create index if not exists idx_pdv_profiles_login on public.pdv_profiles(login);
create index if not exists idx_pdv_products_owner on public.pdv_products(owner_email, is_active, updated_at_ms desc);
create index if not exists idx_pdv_sales_owner_date on public.pdv_sales(owner_email, created_at_ms desc);
alter table public.pdv_sale_items add column if not exists paid_quantity integer not null default 0;

create index if not exists idx_pdv_sale_items_owner_sale on public.pdv_sale_items(owner_email, sale_local_id);
create index if not exists idx_pdv_receivables_owner on public.pdv_receivables(owner_email, status, due_date_ms);
create index if not exists idx_pdv_receivable_payments_owner on public.pdv_receivable_payments(owner_email, receivable_local_id, created_at_ms desc);
create index if not exists idx_pdv_recovery_email on public.pdv_recovery_codes(email, purpose, expires_at desc);
create index if not exists idx_pdv_app_events_owner_date on public.pdv_app_events(owner_email, created_at_ms desc);
create index if not exists idx_pdv_recovery_cleanup on public.pdv_recovery_codes(expires_at, used);

-- Triggers updated_at.
do $$
declare tbl text;
begin
  foreach tbl in array array[
    'pdv_profiles','pdv_operator_users','pdv_categories','pdv_products',
    'pdv_customers','pdv_sales','pdv_receivables','pdv_notification_settings'
  ] loop
    execute format('drop trigger if exists trg_%s_updated_at on public.%I', tbl, tbl);
    execute format('create trigger trg_%s_updated_at before update on public.%I for each row execute function public.set_updated_at()', tbl, tbl);
  end loop;
end $$;

-- RPC pública e enxuta para converter login/apelido em e-mail de autenticação.
-- Ela não retorna senha nem dados pessoais além do e-mail necessário para Auth.
create or replace function public.resolve_pdv_login(p_login text)
returns text
language plpgsql
security definer
set search_path = public
as $$
declare v_owner_email text;
begin
  select owner_email into v_owner_email
  from public.pdv_profiles
  where login = lower(trim(p_login))
  limit 1;

  if v_owner_email is null then
    raise exception 'Login não encontrado.' using errcode = 'P0002';
  end if;

  return v_owner_email;
end;
$$;

grant execute on function public.resolve_pdv_login(text) to anon, authenticated;


-- Usada apenas por Edge Function com SERVICE_ROLE_KEY para recuperar/resetar senha Auth.
create or replace function public.get_auth_user_id_by_email(p_email text)
returns uuid
language sql
security definer
set search_path = public, auth
as $$
  select id
  from auth.users
  where lower(email) = lower(trim(p_email))
  limit 1;
$$;

grant execute on function public.get_auth_user_id_by_email(text) to service_role;

create or replace function public.clean_pdv_recovery_codes()
returns integer
language plpgsql
security definer
as $$
declare deleted_count integer;
begin
  delete from public.pdv_recovery_codes
  where used = true
     or expires_at < now()
     or created_at < now() - interval '1 day';
  get diagnostics deleted_count = row_count;
  return deleted_count;
end;
$$;

create or replace function public.increment_pdv_recovery_attempts(p_email text, p_purpose text)
returns integer
language plpgsql
security definer
as $$
declare updated_count integer;
begin
  update public.pdv_recovery_codes
  set attempt_count = least(attempt_count + 1, 32767)
  where lower(email) = lower(p_email)
    and purpose = p_purpose
    and used = false
    and expires_at > now();
  get diagnostics updated_count = row_count;
  return updated_count;
end;
$$;

-- RLS.
-- Compatível com projeto criado usando Enable automatic RLS; as policies abaixo garantem que cada conta veja apenas os próprios dados.
alter table public.pdv_profiles enable row level security;
alter table public.pdv_operator_users enable row level security;
alter table public.pdv_categories enable row level security;
alter table public.pdv_products enable row level security;
alter table public.pdv_customers enable row level security;
alter table public.pdv_sales enable row level security;
alter table public.pdv_sale_items enable row level security;
alter table public.pdv_receivables enable row level security;
alter table public.pdv_receivable_payments enable row level security;
alter table public.pdv_notification_settings enable row level security;
alter table public.pdv_app_events enable row level security;
alter table public.pdv_recovery_codes enable row level security;

do $$
declare tbl text;
begin
  foreach tbl in array array[
    'pdv_profiles','pdv_operator_users','pdv_categories','pdv_products',
    'pdv_customers','pdv_sales','pdv_sale_items','pdv_receivables',
    'pdv_receivable_payments','pdv_notification_settings','pdv_app_events'
  ] loop
    execute format('drop policy if exists "owner can manage own rows" on public.%I', tbl);
    execute format('create policy "owner can manage own rows" on public.%I for all to authenticated using (lower(owner_email) = lower(auth.jwt() ->> ''email'')) with check (lower(owner_email) = lower(auth.jwt() ->> ''email''))', tbl);
  end loop;
end $$;

drop policy if exists "no client access to recovery codes" on public.pdv_recovery_codes;
create policy "no client access to recovery codes"
on public.pdv_recovery_codes for all to authenticated using (false) with check (false);

grant select, insert, update, delete on public.pdv_profiles to authenticated;
grant select, insert, update, delete on public.pdv_operator_users to authenticated;
grant select, insert, update, delete on public.pdv_categories to authenticated;
grant select, insert, update, delete on public.pdv_products to authenticated;
grant select, insert, update, delete on public.pdv_customers to authenticated;
grant select, insert, update, delete on public.pdv_sales to authenticated;
grant select, insert, update, delete on public.pdv_sale_items to authenticated;
grant select, insert, update, delete on public.pdv_receivables to authenticated;
grant select, insert, update, delete on public.pdv_receivable_payments to authenticated;
grant select, insert, update, delete on public.pdv_notification_settings to authenticated;
grant select, insert, update, delete on public.pdv_app_events to authenticated;

-- Storage enxuto: imagens até 2 MB; o app já comprime para JPEG menor antes de subir.
insert into storage.buckets (id, name, public, file_size_limit, allowed_mime_types)
values ('pdv-product-photos','pdv-product-photos',true,2097152,array['image/jpeg','image/png','image/webp'])
on conflict (id) do update set
  public = excluded.public,
  file_size_limit = excluded.file_size_limit,
  allowed_mime_types = excluded.allowed_mime_types;

drop policy if exists "owner can manage product photos" on storage.objects;
create policy "owner can manage product photos"
on storage.objects
for all
to authenticated
using (
  bucket_id = 'pdv-product-photos'
  and (storage.foldername(name))[1] = lower(auth.jwt() ->> 'email')
)
with check (
  bucket_id = 'pdv-product-photos'
  and (storage.foldername(name))[1] = lower(auth.jwt() ->> 'email')
);

-- Realtime não é habilitado por padrão para manter a base leve no plano grátis.

create or replace view public.pdv_sales_report_daily as
with sale_totals as (
  select
    owner_email,
    local_id,
    date_trunc('day', to_timestamp(created_at_ms / 1000.0)) as sale_day,
    total
  from public.pdv_sales
  where status <> 'CANCELADA'
), item_totals as (
  select
    s.owner_email,
    s.local_id,
    coalesce(sum(si.quantity), 0) as items_sold
  from public.pdv_sales s
  left join public.pdv_sale_items si
    on si.owner_email = s.owner_email
   and si.sale_local_id = s.local_id
  where s.status <> 'CANCELADA'
  group by s.owner_email, s.local_id
)
select
  st.owner_email,
  st.sale_day,
  count(st.local_id) as sales_count,
  coalesce(sum(st.total), 0) as total_sold,
  coalesce(sum(it.items_sold), 0) as items_sold
from sale_totals st
left join item_totals it
  on it.owner_email = st.owner_email
 and it.local_id = st.local_id
group by st.owner_email, st.sale_day;

grant select on public.pdv_sales_report_daily to authenticated;
-- ============================================================
-- FLUXUS PDV - Correção profissional do crediário por quantidade
-- Base ANAX: https://anaxolmolhexorfokofk.supabase.co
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
-- Fluxus PDV 4.7.3 - dispositivos conectados por conta.
-- Mostra todos os celulares/tablets logados na mesma conta com modelo,
-- fabricante, versão Android, versão do app, usuário e último acesso.

create table if not exists public.pdv_connected_devices (
  id uuid primary key default gen_random_uuid(),
  owner_email text not null references public.pdv_profiles(owner_email) on delete cascade,
  device_id text not null,
  manufacturer text not null default '',
  brand text not null default '',
  model text not null default '',
  android_version text not null default '',
  sdk_int integer not null default 0,
  app_version text not null default '',
  user_local_id bigint,
  username text,
  user_full_name text,
  is_logged_in boolean not null default true,
  first_seen_at_ms bigint not null default 0,
  last_seen_at_ms bigint not null default 0,
  created_at timestamptz not null default now(),
  updated_at timestamptz not null default now(),
  unique(owner_email, device_id)
);

alter table public.pdv_connected_devices add column if not exists manufacturer text not null default '';
alter table public.pdv_connected_devices add column if not exists brand text not null default '';
alter table public.pdv_connected_devices add column if not exists model text not null default '';
alter table public.pdv_connected_devices add column if not exists android_version text not null default '';
alter table public.pdv_connected_devices add column if not exists sdk_int integer not null default 0;
alter table public.pdv_connected_devices add column if not exists app_version text not null default '';
alter table public.pdv_connected_devices add column if not exists user_local_id bigint;
alter table public.pdv_connected_devices add column if not exists username text;
alter table public.pdv_connected_devices add column if not exists user_full_name text;
alter table public.pdv_connected_devices add column if not exists is_logged_in boolean not null default true;
alter table public.pdv_connected_devices add column if not exists first_seen_at_ms bigint not null default 0;
alter table public.pdv_connected_devices add column if not exists last_seen_at_ms bigint not null default 0;

create index if not exists idx_pdv_connected_devices_owner_logged
on public.pdv_connected_devices(owner_email, is_logged_in, last_seen_at_ms desc);

alter table public.pdv_connected_devices enable row level security;

drop policy if exists "owner can manage own rows" on public.pdv_connected_devices;
create policy "owner can manage own rows"
on public.pdv_connected_devices
for all
to authenticated
using (lower(owner_email) = lower(auth.jwt() ->> 'email'))
with check (lower(owner_email) = lower(auth.jwt() ->> 'email'));

grant select, insert, update, delete on public.pdv_connected_devices to authenticated;

-- Fluxus PDV 4.8.0 - permissões por operador e fechamento leve
alter table if exists public.pdv_operator_users
  add column if not exists can_sell boolean not null default true,
  add column if not exists can_manage_products boolean not null default false,
  add column if not exists can_receive_payments boolean not null default true,
  add column if not exists can_view_reports boolean not null default false,
  add column if not exists can_cancel_sales boolean not null default false;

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
