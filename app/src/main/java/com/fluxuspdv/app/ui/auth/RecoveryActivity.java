package com.fluxuspdv.app.ui.auth;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.fluxuspdv.app.R;
import com.fluxuspdv.app.data.remote.SupabaseClient;
import com.google.gson.JsonObject;

/**
 * Tela de recuperação de senha.
 * Fluxo: enviar código → verificar → redefinir senha.
 */
public class RecoveryActivity extends AppCompatActivity {

    private EditText editEmail, editCode, editNewPassword;
    private Button btnSendCode, btnVerify, btnReset;
    private ProgressBar progress;
    private TextView textError;
    private LinearLayout layoutCode, layoutNewPassword;

    private int step = 1; // 1=email, 2=código, 3=nova senha
    private String currentEmail = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login); // Reutiliza layout, sobrescreve conteúdo
        // Na prática, aqui criaria um layout dedicado, mas usamos programático:

        setContentView(buildRecoveryLayout());
        showStep(1);
    }

    private LinearLayout buildRecoveryLayout() {
        // Layout programático para manter o tema sem criar XML extra neste primeiro passo
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(48, 96, 48, 48);
        root.setBackgroundResource(R.drawable.bg_gradient_dark);

        TextView title = new TextView(this);
        title.setText(R.string.recovery_title);
        title.setTextColor(getColor(R.color.accent_cyan));
        title.setTextSize(28);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText(R.string.recovery_subtitle);
        subtitle.setTextColor(getColor(R.color.text_secondary));
        subtitle.setPadding(0, 16, 0, 32);
        root.addView(subtitle);

        editEmail = new EditText(this);
        editEmail.setHint(R.string.recovery_field_email);
        editEmail.setTextColor(getColor(R.color.text_primary));
        editEmail.setHintTextColor(getColor(R.color.text_hint));
        editEmail.setBackgroundResource(R.drawable.bg_input_field);
        editEmail.setPadding(32, 32, 32, 32);
        root.addView(editEmail);

        btnSendCode = new Button(this);
        btnSendCode.setText(R.string.recovery_send_code);
        btnSendCode.setBackgroundResource(R.drawable.bg_button_primary);
        btnSendCode.setTextColor(getColor(R.color.text_primary));
        btnSendCode.setAllCaps(false);
        LinearLayout.LayoutParams btnParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 144);
        btnParams.topMargin = 32;
        btnSendCode.setLayoutParams(btnParams);
        btnSendCode.setOnClickListener(v -> sendCode());
        root.addView(btnSendCode);

        editCode = new EditText(this);
        editCode.setHint(R.string.recovery_field_code);
        editCode.setTextColor(getColor(R.color.text_primary));
        editCode.setHintTextColor(getColor(R.color.text_hint));
        editCode.setBackgroundResource(R.drawable.bg_input_field);
        editCode.setPadding(32, 32, 32, 32);
        editCode.setVisibility(View.GONE);
        root.addView(editCode);

        btnVerify = new Button(this);
        btnVerify.setText(R.string.recovery_verify);
        btnVerify.setBackgroundResource(R.drawable.bg_button_primary);
        btnVerify.setTextColor(getColor(R.color.text_primary));
        btnVerify.setAllCaps(false);
        btnVerify.setLayoutParams(btnParams);
        btnVerify.setVisibility(View.GONE);
        btnVerify.setOnClickListener(v -> verifyCode());
        root.addView(btnVerify);

        editNewPassword = new EditText(this);
        editNewPassword.setHint(R.string.recovery_field_new_password);
        editNewPassword.setTextColor(getColor(R.color.text_primary));
        editNewPassword.setHintTextColor(getColor(R.color.text_hint));
        editNewPassword.setBackgroundResource(R.drawable.bg_input_field);
        editNewPassword.setPadding(32, 32, 32, 32);
        editNewPassword.setVisibility(View.GONE);
        root.addView(editNewPassword);

        btnReset = new Button(this);
        btnReset.setText(R.string.recovery_reset);
        btnReset.setBackgroundResource(R.drawable.bg_button_primary);
        btnReset.setTextColor(getColor(R.color.text_primary));
        btnReset.setAllCaps(false);
        btnReset.setLayoutParams(btnParams);
        btnReset.setVisibility(View.GONE);
        btnReset.setOnClickListener(v -> resetPassword());
        root.addView(btnReset);

        textError = new TextView(this);
        textError.setTextColor(getColor(R.color.status_error));
        textError.setPadding(0, 16, 0, 0);
        textError.setVisibility(View.GONE);
        root.addView(textError);

        progress = new ProgressBar(this);
        progress.setVisibility(View.GONE);
        root.addView(progress);

        TextView back = new TextView(this);
        back.setText(R.string.recovery_back);
        back.setTextColor(getColor(R.color.accent_cyan_light));
        back.setPadding(0, 48, 0, 0);
        back.setOnClickListener(v -> finish());
        root.addView(back);

        return root;
    }

    private void showStep(int s) {
        step = s;
        editEmail.setVisibility(s == 1 ? View.VISIBLE : View.GONE);
        btnSendCode.setVisibility(s == 1 ? View.VISIBLE : View.GONE);
        editCode.setVisibility(s == 2 ? View.VISIBLE : View.GONE);
        btnVerify.setVisibility(s == 2 ? View.VISIBLE : View.GONE);
        editNewPassword.setVisibility(s == 3 ? View.VISIBLE : View.GONE);
        btnReset.setVisibility(s == 3 ? View.VISIBLE : View.GONE);
        textError.setVisibility(View.GONE);
    }

    private void sendCode() {
        currentEmail = editEmail.getText().toString().trim().toLowerCase();
        if (currentEmail.isEmpty() || !currentEmail.contains("@")) {
            showError("Informe um e-mail válido.");
            return;
        }
        progress.setVisibility(View.VISIBLE);
        new Thread(() -> {
            try {
                JsonObject body = new JsonObject();
                body.addProperty("email", currentEmail);
                body.addProperty("purpose", "recovery");
                SupabaseClient.callFunction("send-recovery-code", body, null);
                runOnUiThread(() -> {
                    progress.setVisibility(View.GONE);
                    Toast.makeText(this, "Código enviado!", Toast.LENGTH_SHORT).show();
                    showStep(2);
                });
            } catch (Exception e) {
                runOnUiThread(() -> {
                    progress.setVisibility(View.GONE);
                    showError(e.getMessage());
                });
            }
        }).start();
    }

    private void verifyCode() {
        String code = editCode.getText().toString().trim();
        if (code.length() != 6) {
            showError("Informe o código de 6 dígitos.");
            return;
        }
        progress.setVisibility(View.VISIBLE);
        new Thread(() -> {
            try {
                JsonObject body = new JsonObject();
                body.addProperty("email", currentEmail);
                body.addProperty("code", code);
                body.addProperty("purpose", "recovery");
                JsonObject result = SupabaseClient.callFunction("verify-recovery-code", body, null);
                boolean ok = result.has("ok") && result.get("ok").getAsBoolean();
                runOnUiThread(() -> {
                    progress.setVisibility(View.GONE);
                    if (ok) {
                        showStep(3);
                    } else {
                        showError(result.has("message") ? result.get("message").getAsString() : "Código inválido.");
                    }
                });
            } catch (Exception e) {
                runOnUiThread(() -> {
                    progress.setVisibility(View.GONE);
                    showError(e.getMessage());
                });
            }
        }).start();
    }

    private void resetPassword() {
        String newPassword = editNewPassword.getText().toString();
        String code = editCode.getText().toString().trim();
        if (newPassword.length() < 4) {
            showError("Mínimo 4 caracteres.");
            return;
        }
        progress.setVisibility(View.VISIBLE);
        new Thread(() -> {
            try {
                JsonObject body = new JsonObject();
                body.addProperty("email", currentEmail);
                body.addProperty("code", code);
                body.addProperty("new_password", newPassword);
                JsonObject result = SupabaseClient.callFunction("reset-admin-password", body, null);
                boolean ok = result.has("ok") && result.get("ok").getAsBoolean();
                runOnUiThread(() -> {
                    progress.setVisibility(View.GONE);
                    if (ok) {
                        Toast.makeText(this, "Senha redefinida!", Toast.LENGTH_LONG).show();
                        finish();
                    } else {
                        showError(result.has("message") ? result.get("message").getAsString() : "Erro ao redefinir.");
                    }
                });
            } catch (Exception e) {
                runOnUiThread(() -> {
                    progress.setVisibility(View.GONE);
                    showError(e.getMessage());
                });
            }
        }).start();
    }

    private void showError(String message) {
        textError.setText(message);
        textError.setVisibility(View.VISIBLE);
    }
}
