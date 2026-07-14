$ErrorActionPreference = "Stop"
$ProjectRef = "anaxolmolhexorfokofk"

Write-Host "== Fluxus PDV - Setup Supabase ANAX ==" -ForegroundColor Cyan
Write-Host "Projeto: $ProjectRef" -ForegroundColor Cyan

npx supabase@latest link --project-ref $ProjectRef
npx supabase@latest db push

Write-Host "Banco aplicado. Agora configure os secrets SMTP e faça deploy das Edge Functions." -ForegroundColor Green
