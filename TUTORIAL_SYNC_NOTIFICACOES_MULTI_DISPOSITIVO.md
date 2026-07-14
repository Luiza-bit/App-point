# Fluxus PDV 4.7.2 — sincronização e notificações entre dispositivos

Esta versão corrige dois pontos:

1. Venda feita por operador em outro celular passa a subir com IDs locais únicos, evitando conflito com vendas do administrador.
2. Venda e cancelamento criam eventos remotos no Supabase para os outros dispositivos da mesma conta baixarem histórico e exibirem notificação no app.

## 1. Aplicar a migration nova no Supabase

Na pasta do projeto:

```powershell
cd C:\Projetos\FluxusPDV_ANAX
npx supabase@latest link --project-ref anaxolmolhexorfokofk
npx supabase@latest db push
```

A migration nova é:

```text
supabase/migrations/20260514120000_pdv_app_events_remote_sync.sql
```

Ela cria a tabela:

```text
pdv_app_events
```

Essa tabela é leve e guarda apenas eventos de venda/cancelamento para sincronização de notificações entre aparelhos.

## 2. Build do APK

No Android Studio Panda 4 ou terminal:

```powershell
.\gradlew.bat --stop
.\gradlew.bat clean
.\gradlew.bat assembleDebug --stacktrace
```

O APK sai em:

```text
app\build\outputs\apk\debug\app-debug.apk
```

## 3. Como testar

1. Instale o APK no celular do administrador.
2. Faça login na conta principal.
3. Instale o APK no celular do operador.
4. Faça login/prepare o operador dentro da mesma conta.
5. No celular do operador, faça uma venda.
6. No celular do administrador, deixe o app aberto na Home ou Histórico.
7. Em poucos segundos, o histórico deve atualizar.
8. Se a opção de notificação no app estiver ativada, o administrador recebe notificação da venda.

## 4. Configuração necessária no app

Em Configurações > Notificações, deixe ligado:

```text
Venda realizada
Venda cancelada
```

Se quiser e-mail também, ligue:

```text
Enviar e-mail a cada venda
Enviar e-mail em cancelamento
```

## 5. Observação importante

Quando o app está aberto, a sincronização roda em loop leve. Quando está fechado, o Android limita tarefas em segundo plano, então a checagem fica periódica pelo WorkManager.

Para notificação instantânea com app totalmente fechado, o próximo nível profissional seria adicionar FCM/Push Notification. Esta versão mantém tudo mais leve e sem Firebase, usando Supabase + sincronização periódica.

## 6. Fluxo correto para operador em outro celular

Para o operador vender em outro aparelho e sincronizar com o administrador:

1. Faça login uma vez com a conta principal/admin no celular do operador.
2. Espere baixar produtos, clientes e operadores.
3. Saia do usuário local pelo botão Sair.
4. Entre com o login do operador.
5. Faça a venda.

Nesta versão o botão Sair não derruba mais a sessão Supabase da conta, apenas troca o usuário local do PDV. Assim o operador continua vendendo e sincronizando no mesmo `owner_email`, e o administrador recebe histórico/notificação no outro dispositivo.

## Dispositivos conectados por conta — versão 4.7.3

Agora a tela **Configurações > Apps e dispositivos** mostra todos os aparelhos logados na conta, com modelo, versão Android, versão do app, usuário e último acesso.

Rode também:

```powershell
npx supabase@latest db push
```

para aplicar a migration:

```text
supabase/migrations/20260514153000_pdv_connected_devices.sql
```
