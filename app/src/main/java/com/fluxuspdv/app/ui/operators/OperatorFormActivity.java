package com.fluxuspdv.app.ui.operators;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.fluxuspdv.app.FluxusPdvApp;
import com.fluxuspdv.app.R;
import com.fluxuspdv.app.data.local.AppDatabase;
import com.fluxuspdv.app.data.local.entity.OperatorEntity;
import com.fluxuspdv.app.util.HashUtil;

public class OperatorFormActivity extends AppCompatActivity {

    private EditText editName, editUsername, editPassword;
    private CheckBox cbSell, cbProducts, cbPayments, cbReports, cbCancel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(getColor(R.color.dark_bg));
        root.setPadding(48, 64, 48, 48);

        TextView title = new TextView(this);
        title.setText(R.string.operators_add);
        title.setTextColor(getColor(R.color.accent_cyan));
        title.setTextSize(24);
        root.addView(title);

        editName = createInput(root, getString(R.string.operators_field_name), android.text.InputType.TYPE_CLASS_TEXT);
        editUsername = createInput(root, getString(R.string.operators_field_username), android.text.InputType.TYPE_CLASS_TEXT);
        editPassword = createInput(root, getString(R.string.operators_field_password), android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);

        // Permissões
        TextView permLabel = new TextView(this);
        permLabel.setText("Permissões");
        permLabel.setTextColor(getColor(R.color.accent_cyan));
        permLabel.setTextSize(16);
        permLabel.setPadding(0, 48, 0, 16);
        root.addView(permLabel);

        cbSell = createCheckbox(root, getString(R.string.operators_perm_sell), true);
        cbProducts = createCheckbox(root, getString(R.string.operators_perm_products), false);
        cbPayments = createCheckbox(root, getString(R.string.operators_perm_payments), true);
        cbReports = createCheckbox(root, getString(R.string.operators_perm_reports), false);
        cbCancel = createCheckbox(root, getString(R.string.operators_perm_cancel), false);

        Button btnSave = new Button(this);
        btnSave.setText(R.string.save);
        btnSave.setBackgroundResource(R.drawable.bg_button_primary);
        btnSave.setTextColor(getColor(R.color.text_primary));
        btnSave.setAllCaps(false);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 144);
        lp.topMargin = 48;
        btnSave.setLayoutParams(lp);
        btnSave.setOnClickListener(v -> save());
        root.addView(btnSave);

        android.widget.ScrollView scroll = new android.widget.ScrollView(this);
        scroll.addView(root);
        setContentView(scroll);
    }

    private EditText createInput(LinearLayout parent, String hint, int inputType) {
        EditText et = new EditText(this);
        et.setHint(hint);
        et.setTextColor(getColor(R.color.text_primary));
        et.setHintTextColor(getColor(R.color.text_hint));
        et.setBackgroundResource(R.drawable.bg_input_field);
        et.setPadding(32, 32, 32, 32);
        et.setInputType(inputType);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.topMargin = 24;
        et.setLayoutParams(lp);
        parent.addView(et);
        return et;
    }

    private CheckBox createCheckbox(LinearLayout parent, String text, boolean checked) {
        CheckBox cb = new CheckBox(this);
        cb.setText(text);
        cb.setTextColor(getColor(R.color.text_primary));
        cb.setChecked(checked);
        cb.setPadding(16, 8, 16, 8);
        parent.addView(cb);
        return cb;
    }

    private void save() {
        String name = editName.getText().toString().trim();
        String username = editUsername.getText().toString().trim().toLowerCase();
        String password = editPassword.getText().toString();

        if (name.isEmpty() || username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, getString(R.string.signup_error_empty), Toast.LENGTH_SHORT).show();
            return;
        }

        new Thread(() -> {
            AppDatabase db = FluxusPdvApp.getInstance().getDatabase();
            String email = FluxusPdvApp.getInstance().getSessionPrefs().getOwnerEmail();

            OperatorEntity op = new OperatorEntity();
            op.ownerEmail = email;
            op.fullName = name;
            op.username = username;
            op.role = "OPERADOR";
            op.passwordHash = HashUtil.sha256(password);
            op.canSell = cbSell.isChecked();
            op.canManageProducts = cbProducts.isChecked();
            op.canReceivePayments = cbPayments.isChecked();
            op.canViewReports = cbReports.isChecked();
            op.canCancelSales = cbCancel.isChecked();
            op.updatedAtMs = System.currentTimeMillis();
            db.operatorDao().insert(op);

            runOnUiThread(() -> {
                Toast.makeText(this, "Operador salvo!", Toast.LENGTH_SHORT).show();
                finish();
            });
        }).start();
    }
}
