-- Sprintly cloud sync: run once in Supabase > SQL Editor.
create table if not exists public.user_data (
  user_id uuid not null references auth.users(id) on delete cascade,
  key text not null,
  value jsonb,
  updated_at timestamptz not null default now(),
  primary key (user_id, key)
);
create table if not exists public.daily_progress (
  id bigint generated always as identity primary key,
  user_id uuid not null references auth.users(id) on delete cascade,
  date date not null,
  category jsonb,
  unique (user_id, date)
);
create table if not exists public.push_subscriptions (
  endpoint text primary key,
  user_id uuid not null references auth.users(id) on delete cascade,
  p256dh text, auth text,
  tz_offset_min int,
  updated_at timestamptz not null default now()
);
alter table public.user_data enable row level security;
alter table public.daily_progress enable row level security;
alter table public.push_subscriptions enable row level security;
do $$ declare t text; begin
  foreach t in array array['user_data','daily_progress','push_subscriptions'] loop
    execute format('drop policy if exists "own rows" on public.%I', t);
    execute format('create policy "own rows" on public.%I for all using (auth.uid() = user_id) with check (auth.uid() = user_id)', t);
  end loop;
end $$;
