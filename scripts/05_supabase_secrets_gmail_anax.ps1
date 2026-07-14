$ErrorActionPreference = "Stop"
$ProjectRef = "anaxolmolhexorfokofk"
$SmtpUser = "fluxus.pontodevenda@gmail.com"
$SmtpPass = Read-Host "Cole a SENHA DE APP do Gmail (não é a senha normal)"

npx supabase@latest secrets set `
  SMTP_HOST=smtp.gmail.com `
  SMTP_PORT=587 `
  SMTP_SECURE=false `
  SMTP_USER=$SmtpUser `
  SMTP_PASS=$SmtpPass `
  SMTP_FROM="Fluxus PDV <$SmtpUser>" `
  RECOVERY_CODE_PEPPER="fluxus-pdv-anax-2026" `
  --project-ref $ProjectRef

npx supabase@latest functions deploy send-recovery-code --no-verify-jwt --project-ref $ProjectRef
npx supabase@latest functions deploy verify-recovery-code --no-verify-jwt --project-ref $ProjectRef
npx supabase@latest functions deploy reset-admin-password --no-verify-jwt --project-ref $ProjectRef
npx supabase@latest functions deploy send-sale-alert --no-verify-jwt --project-ref $ProjectRef
npx supabase@latest functions deploy send-sale-cancelled-alert --no-verify-jwt --project-ref $ProjectRef

Write-Host "Secrets e Edge Functions configurados." -ForegroundColor Green
