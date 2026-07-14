# Fluxus PDV 4.7.1 — Instalação do zero com Supabase ANAX

## Dados da nova base

- URL: `https://anaxolmolhexorfokofk.supabase.co`
- Project REF: `anaxolmolhexorfokofk`
- Publish key configurada no app: `sb_publishable_t4iNUbJMJyHGtE9o5RqN9g_Xe18CSG-`

> A senha de app do Gmail deve ser colocada como Supabase Secret, nunca dentro do APK.

---

## 1. Extrair em pasta limpa

Evite OneDrive para build Android. Use, por exemplo:

```powershell
mkdir C:\Projetos
```

Extraia o ZIP em:

```text
C:\Projetos\FluxusPDV_ANAX
```

A raiz correta precisa conter:

```text
settings.gradle.kts
build.gradle.kts
gradle.properties
app\
supabase\
scripts\
```

---

## 2. Configurar Supabase Auth

No painel do Supabase, entre no projeto `anaxolmolhexorfokofk`.

Vá em:

```text
Authentication > Providers > Email
```

Configure:

```text
Enable Email provider: ON
Confirm email: OFF
```

Isso evita o erro de RLS no cadastro inicial, porque o app cria o usuário e já precisa gravar o perfil `pdv_profiles` na mesma ativação.

---

## 3. Configurar URLs de redirecionamento do site

Vá em:

```text
Authentication > URL Configuration
```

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

O app já está preparado para abrir com:

```text
fluxuspdv://auth?status=confirmed
```

---

## 4. Login no Supabase CLI pelo PowerShell

Abra o PowerShell na pasta do projeto:

```powershell
cd C:\Projetos\FluxusPDV_ANAX
```

Tente login normal:

```powershell
npx supabase@latest login
```

Se der erro `Supabase could not create the CLI sign-in session`, use token manual:

1. Acesse: `https://supabase.com/dashboard/account/tokens`
2. Gere um token.
3. Rode:

```powershell
npx supabase@latest login --token SEU_TOKEN_AQUI
```

---

## 5. Linkar o projeto

```powershell
npx supabase@latest link --project-ref anaxolmolhexorfokofk
```

Se pedir a senha do banco, use a senha definida ao criar o projeto Supabase.

---

## 6. Aplicar banco/migrations

```powershell
npx supabase@latest db push
```

Isso cria as tabelas enxutas, RLS, policies, bucket de fotos e a correção de crediário por quantidade.

A migration principal é:

```text
supabase\migrations\20260512190000_fluxus_pdv_enxuto.sql
```

A migration da correção de produtos repetidos no crediário é:

```text
supabase\migrations\20260514193000_corrige_crediario_quantidade.sql
```

---

## 7. Configurar Gmail/SMTP

O e-mail remetente configurado no script é:

```text
fluxus.pontodevenda@gmail.com
```

Rode:

```powershell
scripts\05_supabase_secrets_gmail_anax.ps1
```

Quando pedir a senha, cole a senha de app do Gmail.

O script configura:

```text
SMTP_HOST=smtp.gmail.com
SMTP_PORT=587
SMTP_SECURE=false
SMTP_USER=fluxus.pontodevenda@gmail.com
SMTP_PASS=(senha de app digitada no PowerShell)
SMTP_FROM=Fluxus PDV <fluxus.pontodevenda@gmail.com>
RECOVERY_CODE_PEPPER=fluxus-pdv-anax-2026
```

E faz deploy das funções:

```text
send-recovery-code
verify-recovery-code
reset-admin-password
send-sale-alert
send-sale-cancelled-alert
```

---

## 8. Edge Functions sem JWT onde precisa

O arquivo `supabase/config.toml` já deixa sem JWT as funções que precisam rodar antes do login:

```toml
[functions.send-recovery-code]
verify_jwt = false

[functions.verify-recovery-code]
verify_jwt = false

[functions.reset-admin-password]
verify_jwt = false
```

As funções de alerta também estão sem JWT neste pacote para evitar bloqueio no fluxo atual; a proteção fica pelas configurações e pelo service role dentro da função.

---

## 9. Android Studio Panda 4

Abra no Android Studio a pasta:

```text
C:\Projetos\FluxusPDV_ANAX
```

Não abra apenas a pasta `app`.

Vá em:

```text
File > Settings > Build, Execution, Deployment > Build Tools > Gradle
```

Configure:

```text
Distribution: Wrapper
Gradle JDK: GRADLE_LOCAL_JAVA_HOME / JetBrains Runtime 21
```

---

## 10. SDK necessário

No SDK Manager, instale:

```text
Android SDK Platform 37
Android SDK Build-Tools 36.0.0 ou superior
Android SDK Platform-Tools
Android SDK Command-line Tools
```

---

## 11. Gradle Wrapper

Se o projeto não tiver `gradlew.bat`, gere:

```powershell
gradle wrapper --gradle-version 9.3.1
```

Se o comando `gradle` não existir, instale:

```powershell
winget install Gradle.Gradle
```

Se já tiver wrapper, confira:

```text
gradle\wrapper\gradle-wrapper.properties
```

A linha precisa ser:

```properties
distributionUrl=https\://services.gradle.org/distributions/gradle-9.3.1-bin.zip
```

---

## 12. Build do APK

Na raiz:

```powershell
.\gradlew.bat --stop
.\gradlew.bat clean
.\gradlew.bat assembleDebug --stacktrace
```

APK:

```text
app\build\outputs\apk\debug\app-debug.apk
```

---

## 13. O que foi corrigido no crediário

Antes, se o mesmo produto entrasse 2x no crediário, o pagamento parcial podia tratar a linha inteira como paga ou ignorar a quantidade.

Agora o fluxo é:

```text
Produto A x2 no crediário
quantity = 2
paidQuantity = 0
aberto = 2 unidades
```

Se pagar só 1 unidade:

```text
paidQuantity = 1
aberto = 1 unidade
```

Se pagar a segunda:

```text
paidQuantity = 2
produto sai da cobrança
```

A tela Cobrança agora mostra controles de quantidade:

```text
[-] Pagar: 1/2 [+]
```

---

## 14. Teste obrigatório

1. Ative o app.
2. Cadastre um produto de R$ 10,00.
3. Lance esse mesmo produto 2x no crediário para o João.
4. Vá em Receber > João.
5. Deve mostrar 2 unidades pendentes e R$ 20,00.
6. Em Pagamento parcial, marque apenas 1 unidade.
7. Deve ficar 1 unidade pendente e R$ 10,00.
8. Pague a outra unidade.
9. O produto deve sair da cobrança.
10. Cancele uma venda no crediário e confira se o valor sai do saldo do cliente.

---

## 15. Se der erro

Me mande o erro a partir de:

```text
e: file:///
```

ou:

```text
FAILURE: Build failed with an exception.
```
