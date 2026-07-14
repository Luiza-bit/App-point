# Fluxus PDV 4.7.3 — Dispositivos conectados por conta

Esta versão adiciona a tela **Configurações > Apps e dispositivos** mostrando todos os celulares/tablets logados na mesma conta.

Cada dispositivo envia para o Supabase:

- ID seguro do aparelho Android
- Fabricante
- Modelo
- Marca
- Versão Android
- SDK Android
- Versão do app
- Usuário/login logado
- Nome do usuário logado
- Último acesso
- Status logado/desconectado

## 1. Aplicar a migration nova no Supabase

Na pasta do projeto:

```powershell
cd C:\Projetos\FluxusPDV_ANAX
npx supabase@latest link --project-ref anaxolmolhexorfokofk
npx supabase@latest db push
```

A migration nova é:

```text
supabase/migrations/20260514153000_pdv_connected_devices.sql
```

Ela cria a tabela:

```text
pdv_connected_devices
```

## 2. Conferir RLS

A migration já ativa RLS e cria policy por `owner_email`:

```text
usuário autenticado só vê dispositivos da própria conta
```

## 3. Build no Android Studio Panda 4

```powershell
.\gradlew.bat --stop
.\gradlew.bat clean
.\gradlew.bat assembleDebug --stacktrace
```

APK:

```text
app\build\outputs\apk\debug\app-debug.apk
```

## 4. Teste correto

1. Instale o APK no celular/tablet do administrador.
2. Faça login na conta.
3. Vá em **Configurações > Apps e dispositivos**.
4. O aparelho atual deve aparecer com modelo e versão Android.
5. Instale o APK em outro celular/tablet.
6. Faça login com a mesma conta ou com um operador da mesma conta.
7. Volte no administrador e toque em **Atualizar dispositivos**.
8. O outro aparelho deve aparecer na lista.

## 5. Observação

A lista mostra os dispositivos com `is_logged_in = true`. Ao tocar em **Sair**, o app marca o aparelho como desconectado no Supabase.
