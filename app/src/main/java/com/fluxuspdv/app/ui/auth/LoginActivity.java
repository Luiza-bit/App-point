package com.fluxuspdv.app.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.fluxuspdv.app.FluxusPdvApp;
import com.fluxuspdv.app.R;
import com.fluxuspdv.app.data.local.AppDatabase;
import com.fluxuspdv.app.data.local.entity.ProfileEntity;
import com.fluxuspdv.app.data.prefs.SessionPrefs;
import com.fluxuspdv.app.data.remote.SupabaseClient;
import com.fluxuspdv.app.ui.main.MainActivity;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

/**
 * Tela de login. Ponto de entrada do app.
 * Suporta login por apelido (resolve via RPC) ou por e-mail direto.
 * Captura deep links fluxuspdv://auth.
 */
public class LoginActivity extends AppCompatActivity {

    private EditText editLogin, editPassword;
    private Button btnLogin;
    private ProgressBar progress;
    private TextView textError, textForgotPassword, textSignUp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Se já tem sessão ativa, vai direto para a tela principal
        SessionPrefs prefs = FluxusPdvApp.getInstance().getSessionPrefs();
        if (prefs.isLoggedIn()) {
            goToMain();
            return;
        }

        setContentView(R.layout.activity_login);

        editLogin = findViewById(R.id.editLogin);
        editPassword = findViewById(R.id.editPassword);
        btnLogin = findViewById(R.id.btnLogin);
        progress = findViewById(R.id.progressLogin);
        textError = findViewById(R.id.textError);
        textForgotPassword = findViewById(R.id.textForgotPassword);
        textSignUp = findViewById(R.id.textSignUp);

        btnLogin.setOnClickListener(v -> doLogin());

        textSignUp.setOnClickListener(v -> {
            startActivity(new Intent(this, SignUpActivity.class));
        });

        textForgotPassword.setOnClickListener(v -> {
            startActivity(new Intent(this, RecoveryActivity.class));
        });

        // Tratar deep link se veio de redirecionamento
        handleDeepLink(getIntent());
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        handleDeepLink(intent);
    }

    private void handleDeepLink(Intent intent) {
        if (intent != null && intent.getData() != null) {
            String scheme = intent.getData().getScheme();
            if ("fluxuspdv".equals(scheme)) {
                // Deep link capturado com sucesso
                Toast.makeText(this, "Autenticação confirmada!", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void doLogin() {
        String loginText = editLogin.getText().toString().trim().toLowerCase();
        String password = editPassword.getText().toString();

        if (loginText.isEmpty() || password.isEmpty()) {
            showError(getString(R.string.login_error_empty));
            return;
        }

        setLoading(true);

        new Thread(() -> {
            try {
                String email = loginText;

                // Se não é e-mail, resolve o apelido via RPC
                if (!loginText.contains("@")) {
                    JsonObject params = new JsonObject();
                    params.addProperty("p_login", loginText);
                    email = SupabaseClient.rpc("resolve_pdv_login", params, null)
                            .getAsString();
                }

                // Login via Supabase Auth
                JsonObject authResult = SupabaseClient.signIn(email, password);
                String accessToken = authResult.get("access_token").getAsString();
                String refreshToken = authResult.get("refresh_token").getAsString();

                // Salvar tokens
                SessionPrefs prefs = FluxusPdvApp.getInstance().getSessionPrefs();
                prefs.saveTokens(accessToken, refreshToken);

                // Buscar perfil do Supabase
                String finalEmail = email;
                JsonArray profiles = SupabaseClient.select(
                        "pdv_profiles",
                        "owner_email=eq." + finalEmail,
                        accessToken
                );

                if (profiles.size() > 0) {
                    JsonObject profile = profiles.get(0).getAsJsonObject();
                    String fullName = profile.has("full_name") ? profile.get("full_name").getAsString() : "";
                    String login = profile.has("login") ? profile.get("login").getAsString() : "";
                    prefs.saveProfile(finalEmail, fullName, login);

                    // Salvar perfil localmente
                    ProfileEntity entity = new ProfileEntity();
                    entity.ownerEmail = finalEmail;
                    entity.fullName = fullName;
                    entity.login = login;
                    entity.recoveryEmail = profile.has("recovery_email") ? profile.get("recovery_email").getAsString() : "";
                }

                runOnUiThread(() -> {
                    setLoading(false);
                    goToMain();
                });

            } catch (Exception e) {
                runOnUiThread(() -> {
                    setLoading(false);
                    showError(e.getMessage() != null ? e.getMessage() : getString(R.string.error_generic));
                });
            }
        }).start();
    }

    private void goToMain() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    private void setLoading(boolean loading) {
        progress.setVisibility(loading ? View.VISIBLE : View.GONE);
        btnLogin.setEnabled(!loading);
        editLogin.setEnabled(!loading);
        editPassword.setEnabled(!loading);
    }

    private void showError(String message) {
        textError.setText(message);
        textError.setVisibility(View.VISIBLE);
    }
}
