# Fluxus Auth Landing - correção do retorno para o app

Copie `index.html` para a raiz do seu site GitHub Pages e também para `auth/callback/index.html`.

O botão usa:

```js
fluxuspdv://auth?status=confirmed
```

E tem fallback Android Intent:

```js
intent://auth?status=confirmed#Intent;scheme=fluxuspdv;end
```

Depois faça commit/push no repositório do site.
