# Fluxus PDV 4.8.0 — Profissional ANAX

## Base Supabase

- URL: https://anaxolmolhexorfokofk.supabase.co
- Project ref: anaxolmolhexorfokofk
- Publish key já configurada no APK.

## O que entrou nesta versão

- Fechamento de caixa em Relatórios.
- PDF profissional do fechamento.
- Backup/exportação em CSV de vendas e crediário.
- Recibo profissional da venda pelo Histórico.
- Senha do usuário atual para ações sensíveis:
  - cancelar venda;
  - excluir produto;
  - marcar crediário como quitado;
  - lançar pagamento parcial por produto.
- Permissões por operador configuráveis pelo administrador:
  - pode vender;
  - pode cadastrar/alterar produtos;
  - pode receber crediário;
  - pode ver relatórios/fechamento;
  - pode cancelar vendas.
- Termos de uso como mensagem do sistema sobrepondo login/primeiro acesso.
- Botão `Sign-in: cadastrar nova conta` na tela de login.
- Base Supabase mantida enxuta: fechamento, recibos e backups são calculados/exportados no app, sem salvar PDFs ou CSVs no banco.

## 1. Supabase do zero

No painel do Supabase:

Authentication > Providers > Email

Configure:

- Enable Email provider: ON
- Confirm email: OFF

Authentication > URL Configuration

Site URL:

```text
https://http-gauchin.github.io/fluxus-auth-landing/
```

Redirect URLs:

```text
https://http-gauchin.github.io/fluxus-auth-landing/**
https://http-gauchin.github.io/fluxus-auth-landing/auth/callback/**
fluxuspdv://auth
fluxuspdv://callback
pdvpremium://auth
```

## 2. PowerShell

Extraia o projeto em uma pasta limpa, fora do OneDrive:

```powershell
cd C:\Projetos\FluxusPDV_ANAX
```

Faça login:

```powershell
npx supabase@latest login
```

Se der erro, use token:

```powershell
npx supabase@latest login --token SEU_TOKEN_AQUI
```

Linke o projeto:

```powershell
npx supabase@latest link --project-ref anaxolmolhexorfokofk
```

Aplique o banco:

```powershell
npx supabase@latest db push
```

## 3. SMTP Gmail

Use senha de app do Gmail, não a senha normal.

```powershell
npx supabase@latest secrets set SMTP_HOST=smtp.gmail.com --project-ref anaxolmolhexorfokofk
npx supabase@latest secrets set SMTP_PORT=587 --project-ref anaxolmolhexorfokofk
npx supabase@latest secrets set SMTP_SECURE=false --project-ref anaxolmolhexorfokofk
npx supabase@latest secrets set SMTP_USER=fluxus.pontodevenda@gmail.com --project-ref anaxolmolhexorfokofk
npx supabase@latest secrets set SMTP_PASS="SUA_SENHA_DE_APP" --project-ref anaxolmolhexorfokofk
npx supabase@latest secrets set SMTP_FROM="Fluxus PDV <fluxus.pontodevenda@gmail.com>" --project-ref anaxolmolhexorfokofk
npx supabase@latest secrets set APP_NAME="Fluxus PDV" --project-ref anaxolmolhexorfokofk
npx supabase@latest secrets set RECOVERY_CODE_PEPPER="fluxus-pdv-anax-2026" --project-ref anaxolmolhexorfokofk
```

Deploy das funções:

```powershell
npx supabase@latest functions deploy send-recovery-code --no-verify-jwt --project-ref anaxolmolhexorfokofk
npx supabase@latest functions deploy verify-recovery-code --no-verify-jwt --project-ref anaxolmolhexorfokofk
npx supabase@latest functions deploy reset-admin-password --no-verify-jwt --project-ref anaxolmolhexorfokofk
npx supabase@latest functions deploy send-sale-alert --project-ref anaxolmolhexorfokofk
npx supabase@latest functions deploy send-sale-cancelled-alert --project-ref anaxolmolhexorfokofk
```

## 4. Android Studio Panda 4

Abra a pasta raiz, a que contém:

```text
settings.gradle.kts
build.gradle.kts
app/
supabase/
```

Configuração recomendada:

- Distribution: Wrapper
- Gradle JDK: GRADLE_LOCAL_JAVA_HOME / JetBrains Runtime 21
- SDK Platform: Android API 37

Se o wrapper estiver em Gradle antigo, edite:

```text
gradle/wrapper/gradle-wrapper.properties
```

Deixe:

```properties
distributionUrl=https\://services.gradle.org/distributions/gradle-9.3.1-bin.zip
```

Build:

```powershell
.\gradlew.bat --stop
.\gradlew.bat clean
.\gradlew.bat assembleDebug --stacktrace
```

APK:

```text
app\build\outputs\apk\debug\app-debug.apk
```

## 5. Testes obrigatórios

1. Criar conta pelo Sign-in/primeiro acesso.
2. Criar operador com permissões limitadas.
3. Logar como operador e validar menus permitidos.
4. Fazer venda com Dinheiro/Pix/Cartão/Crediário.
5. Ver Fechamento de caixa em Relatórios.
6. Gerar recibo pelo Histórico.
7. Exportar vendas e crediário em CSV.
8. Tentar excluir produto e baixar crediário: deve pedir senha do usuário atual.
9. Fazer venda em outro dispositivo e conferir histórico/notificação na conta.

## Observação sobre economia no Supabase

Esta versão não salva PDFs, CSVs nem fechamentos em tabela. Esses documentos são gerados localmente no app e compartilhados quando o usuário solicita. Isso mantém o banco pequeno para o plano grátis de 500 MB.
