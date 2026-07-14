package com.fluxuspdv.app.ui.auth;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.fluxuspdv.app.FluxusPdvApp;
import com.fluxuspdv.app.R;
import com.fluxuspdv.app.data.prefs.SessionPrefs;
import com.fluxuspdv.app.data.remote.SupabaseClient;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

/**
 * Tela de cadastro de nova conta.
 * Refatorada para estabilidade e nova identidade visual PointMais.
 */
public class SignUpActivity extends AppCompatActivity {

    private static final String TAG = "SignUpActivity";

    private EditText editFullName, editLoginName, editEmail, editRecoveryEmail;
    private EditText editPassword, editConfirmPassword;
    private Button btnSignUp;
    private ProgressBar progress;
    private TextView textError, textHasAccount, textTermsLink;
    private android.widget.CheckBox checkTerms;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        // Referências da UI
        editFullName = findViewById(R.id.editFullName);
        editLoginName = findViewById(R.id.editLoginName);
        editEmail = findViewById(R.id.editEmail);
        editRecoveryEmail = findViewById(R.id.editRecoveryEmail);
        editPassword = findViewById(R.id.editPassword);
        editConfirmPassword = findViewById(R.id.editConfirmPassword);
        btnSignUp = findViewById(R.id.btnSignUp);
        progress = findViewById(R.id.progressSignUp);
        textError = findViewById(R.id.textError);
        textHasAccount = findViewById(R.id.textHasAccount);
        checkTerms = findViewById(R.id.checkTerms);
        textTermsLink = findViewById(R.id.textTermsLink);

        // Listeners
        textTermsLink.setOnClickListener(v -> showTermsDialog());
        btnSignUp.setOnClickListener(v -> doSignUp());
        textHasAccount.setOnClickListener(v -> finish());
    }

    private void showTermsDialog() {
        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle(R.string.terms_title)
                .setMessage(R.string.terms_content)
                .setPositiveButton(R.string.ok, null)
                .show();
    }

    private void doSignUp() {
        String fullName = editFullName.getText().toString().trim();
        String login = editLoginName.getText().toString().trim().toLowerCase();
        String email = editEmail.getText().toString().trim().toLowerCase();
        String recoveryEmail = editRecoveryEmail.getText().toString().trim().toLowerCase();
        String password = editPassword.getText().toString();
        String confirmPassword = editConfirmPassword.getText().toString();

        // Validações básicas
        if (fullName.isEmpty() || login.isEmpty() || email.isEmpty() ||
                recoveryEmail.isEmpty() || password.isEmpty()) {
            showError(getString(R.string.signup_error_empty));
            return;
        }

        if (!checkTerms.isChecked()) {
            showError("Você deve aceitar os Termos de Uso para continuar.");
            return;
        }

        if (!password.equals(confirmPassword)) {
            showError(getString(R.string.signup_error_passwords));
            return;
        }

        if (password.length() < 6) {
            showError("A senha deve ter pelo menos 6 caracteres.");
            return;
        }

        setLoading(true);

        new Thread(() -> {
            try {
                // 1. Criar usuário no Supabase Auth
                JsonObject authResult = SupabaseClient.signUp(email, password);
                
                // Correção do erro de NullPointerException: Verificar se os campos existem antes de dar getAsString()
                if (authResult == null || !authResult.has("access_token")) {
                    // Verificando se é o caso onde o Supabase exige confirmação de email (retorna user mas não token imediato)
                    if (authResult != null && authResult.has("user")) {
                        runOnUiThread(() -> {
                            setLoading(false);
                            Toast.makeText(this, "Conta criada! Verifique seu e-mail para confirmar o cadastro.", Toast.LENGTH_LONG).show();
                            finish();
                        });
                        return;
                    }
                    throw new Exception("Falha ao obter resposta do servidor. Tente novamente.");
                }

                String accessToken = authResult.get("access_token").getAsString();
                String refreshToken = authResult.get("refresh_token").getAsString();

                // 2. Salvar tokens na sessão
                SessionPrefs prefs = FluxusPdvApp.getInstance().getSessionPrefs();
                prefs.saveTokens(accessToken, refreshToken);

                // 3. Gravar perfil na tabela de perfis do banco de dados
                JsonObject profileData = new JsonObject();
                profileData.addProperty("owner_email", email);
                profileData.addProperty("login", login);
                profileData.addProperty("full_name", fullName);
                profileData.addProperty("recovery_email", recoveryEmail);
                profileData.addProperty("terms_version", "2.0");
                profileData.addProperty("updated_at_ms", System.currentTimeMillis());

                JsonArray array = new JsonArray();
                array.add(profileData);
                SupabaseClient.upsert("pdv_profiles", array, accessToken);

                // 4. Sincronizar perfil localmente
                prefs.saveProfile(email, fullName, login);

                runOnUiThread(() -> {
                    setLoading(false);
                    Toast.makeText(this, getString(R.string.signup_success), Toast.LENGTH_LONG).show();
                    finish();
                });

            } catch (Exception e) {
                Log.e(TAG, "Registration error", e);
                runOnUiThread(() -> {
                    setLoading(false);
                    String msg = e.getMessage();
                    if (msg != null && msg.contains("User already registered")) {
                        showError("Este e-mail já está cadastrado.");
                    } else {
                        showError(msg != null ? msg : getString(R.string.error_generic));
                    }
                });
            }
        }).start();
    }

    private void setLoading(boolean loading) {
        progress.setVisibility(loading ? View.VISIBLE : View.GONE);
        btnSignUp.setEnabled(!loading);
        textError.setVisibility(View.GONE);
    }

    private void showError(String message) {
        textError.setText(message);
        textError.setVisibility(View.VISIBLE);
    }
}
