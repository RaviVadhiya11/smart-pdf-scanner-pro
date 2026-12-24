-- Separate OPPO-only quota. UTC calendar day, atomic global and per-user caps.
-- Apply in the existing Supabase project before deploying docnexa-oppo-ai.
begin;
create table if not exists public.docnexa_oppo_ai_daily_global (
  usage_day date primary key,
  attempts integer not null default 0 check (attempts between 0 and 100)
);
create table if not exists public.docnexa_oppo_ai_daily_user (
  usage_day date not null,
  user_id uuid not null references auth.users(id) on delete cascade,
  attempts integer not null default 0 check (attempts between 0 and 3),
  primary key (usage_day, user_id)
);
alter table public.docnexa_oppo_ai_daily_global enable row level security;
alter table public.docnexa_oppo_ai_daily_user enable row level security;
revoke all on public.docnexa_oppo_ai_daily_global, public.docnexa_oppo_ai_daily_user from public, anon, authenticated;

create or replace function public.reserve_docnexa_oppo_ai(p_user uuid)
returns text language plpgsql security definer set search_path = '' as $$
declare
  d date := (pg_catalog.now() at time zone 'UTC')::date;
  g integer;
  u integer;
begin
  if p_user is null or not exists (select 1 from auth.users where id = p_user) then
    return 'invalid_user';
  end if;
  -- Lock the shared daily row first in all transactions. This serializes
  -- reservations for a day across all edge isolates and avoids races.
  insert into public.docnexa_oppo_ai_daily_global (usage_day) values (d) on conflict do nothing;
  select attempts into g from public.docnexa_oppo_ai_daily_global where usage_day = d for update;
  if g >= 100 then return 'global_limit'; end if;
  insert into public.docnexa_oppo_ai_daily_user (usage_day, user_id) values (d, p_user) on conflict do nothing;
  select attempts into u from public.docnexa_oppo_ai_daily_user where usage_day = d and user_id = p_user for update;
  if u >= 3 then return 'user_limit'; end if;
  update public.docnexa_oppo_ai_daily_global set attempts = attempts + 1 where usage_day = d;
  update public.docnexa_oppo_ai_daily_user set attempts = attempts + 1 where usage_day = d and user_id = p_user;
  -- Retain at most 30 days of usage metadata. No request text is stored.
  delete from public.docnexa_oppo_ai_daily_user where usage_day < d - 30;
  delete from public.docnexa_oppo_ai_daily_global where usage_day < d - 30;
  return 'ok';
end;
$$;
revoke all on function public.reserve_docnexa_oppo_ai(uuid) from public, anon, authenticated;
grant execute on function public.reserve_docnexa_oppo_ai(uuid) to service_role;
commit;
