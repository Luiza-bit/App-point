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
