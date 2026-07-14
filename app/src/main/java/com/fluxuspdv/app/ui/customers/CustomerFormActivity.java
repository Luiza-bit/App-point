package com.fluxuspdv.app.ui.customers;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.fluxuspdv.app.FluxusPdvApp;
import com.fluxuspdv.app.R;
import com.fluxuspdv.app.data.local.AppDatabase;
import com.fluxuspdv.app.data.local.entity.CustomerEntity;
import com.fluxuspdv.app.util.DateUtil;

public class CustomerFormActivity extends AppCompatActivity {

    private EditText editName, editPhone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(getColor(R.color.dark_bg));
        root.setPadding(48, 64, 48, 48);

        TextView title = new TextView(this);
        title.setText(R.string.customers_add);
        title.setTextColor(getColor(R.color.accent_cyan));
        title.setTextSize(24);
        root.addView(title);

        editName = new EditText(this);
        editName.setHint(R.string.customers_field_name);
        editName.setTextColor(getColor(R.color.text_primary));
        editName.setHintTextColor(getColor(R.color.text_hint));
        editName.setBackgroundResource(R.drawable.bg_input_field);
        editName.setPadding(32, 32, 32, 32);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.topMargin = 48;
        editName.setLayoutParams(lp);
        root.addView(editName);

        editPhone = new EditText(this);
        editPhone.setHint(R.string.customers_field_phone);
        editPhone.setTextColor(getColor(R.color.text_primary));
        editPhone.setHintTextColor(getColor(R.color.text_hint));
        editPhone.setBackgroundResource(R.drawable.bg_input_field);
        editPhone.setPadding(32, 32, 32, 32);
        editPhone.setInputType(android.text.InputType.TYPE_CLASS_PHONE);
        lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.topMargin = 32;
        editPhone.setLayoutParams(lp);
        root.addView(editPhone);

        Button btnSave = new Button(this);
        btnSave.setText(R.string.customers_save);
        btnSave.setBackgroundResource(R.drawable.bg_button_primary);
        btnSave.setTextColor(getColor(R.color.text_primary));
        btnSave.setAllCaps(false);
        lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 144);
        lp.topMargin = 48;
        btnSave.setLayoutParams(lp);
        btnSave.setOnClickListener(v -> save());
        root.addView(btnSave);

        setContentView(root);
    }

    private void save() {
        String name = editName.getText().toString().trim();
        String phone = editPhone.getText().toString().trim();

        if (name.isEmpty()) {
            Toast.makeText(this, getString(R.string.signup_error_empty), Toast.LENGTH_SHORT).show();
            return;
        }

        new Thread(() -> {
            AppDatabase db = FluxusPdvApp.getInstance().getDatabase();
            String email = FluxusPdvApp.getInstance().getSessionPrefs().getOwnerEmail();

            CustomerEntity c = new CustomerEntity();
            c.ownerEmail = email;
            c.name = name;
            c.phone = phone.isEmpty() ? "" : phone;
            c.createdAtMs = DateUtil.nowMs();
            db.customerDao().insert(c);

            runOnUiThread(() -> {
                Toast.makeText(this, "Cliente salvo!", Toast.LENGTH_SHORT).show();
                finish();
            });
        }).start();
    }
}
