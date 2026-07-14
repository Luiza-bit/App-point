-- Fluxus PDV 4.7.2 - eventos remotos para notificação entre dispositivos.
-- Necessário para que venda/cancelamento feitos em um aparelho apareçam no histórico
-- e disparem notificação nos demais aparelhos logados na mesma conta.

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

create index if not exists idx_pdv_app_events_owner_date
on public.pdv_app_events(owner_email, created_at_ms desc);

alter table public.pdv_app_events enable row level security;

drop policy if exists "owner can manage own rows" on public.pdv_app_events;
create policy "owner can manage own rows"
on public.pdv_app_events
for all
to authenticated
using (lower(owner_email) = lower(auth.jwt() ->> 'email'))
with check (lower(owner_email) = lower(auth.jwt() ->> 'email'));

grant select, insert, update, delete on public.pdv_app_events to authenticated;
