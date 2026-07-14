package com.fluxuspdv.app.ui.products;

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
import com.fluxuspdv.app.data.local.entity.ProductEntity;
import com.fluxuspdv.app.util.DateUtil;
import com.fluxuspdv.app.util.MoneyUtil;

public class ProductFormActivity extends AppCompatActivity {

    private EditText editName, editPrice;
    private long productId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        productId = getIntent().getLongExtra("product_id", -1);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(getColor(R.color.dark_bg));
        root.setPadding(48, 64, 48, 48);

        TextView title = new TextView(this);
        title.setText(productId > 0 ? "Editar produto" : getString(R.string.products_add));
        title.setTextColor(getColor(R.color.accent_cyan));
        title.setTextSize(24);
        root.addView(title);

        editName = new EditText(this);
        editName.setHint(R.string.products_field_name);
        editName.setTextColor(getColor(R.color.text_primary));
        editName.setHintTextColor(getColor(R.color.text_hint));
        editName.setBackgroundResource(R.drawable.bg_input_field);
        editName.setPadding(32, 32, 32, 32);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.topMargin = 48;
        editName.setLayoutParams(lp);
        root.addView(editName);

        editPrice = new EditText(this);
        editPrice.setHint(R.string.products_field_price);
        editPrice.setTextColor(getColor(R.color.text_primary));
        editPrice.setHintTextColor(getColor(R.color.text_hint));
        editPrice.setBackgroundResource(R.drawable.bg_input_field);
        editPrice.setPadding(32, 32, 32, 32);
        editPrice.setInputType(android.text.InputType.TYPE_CLASS_NUMBER | android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL);
        lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.topMargin = 32;
        editPrice.setLayoutParams(lp);
        root.addView(editPrice);

        Button btnSave = new Button(this);
        btnSave.setText(R.string.products_save);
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

        // Carregar produto existente
        if (productId > 0) {
            new Thread(() -> {
                ProductEntity p = FluxusPdvApp.getInstance().getDatabase().productDao().getById(productId);
                if (p != null) {
                    runOnUiThread(() -> {
                        editName.setText(p.name);
                        editPrice.setText(String.valueOf(p.price));
                    });
                }
            }).start();
        }
    }

    private void save() {
        String name = editName.getText().toString().trim();
        String priceStr = editPrice.getText().toString().trim();

        if (name.isEmpty() || priceStr.isEmpty()) {
            Toast.makeText(this, getString(R.string.signup_error_empty), Toast.LENGTH_SHORT).show();
            return;
        }

        double price;
        try {
            price = Double.parseDouble(priceStr.replace(",", "."));
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Preço inválido", Toast.LENGTH_SHORT).show();
            return;
        }

        new Thread(() -> {
            AppDatabase db = FluxusPdvApp.getInstance().getDatabase();
            String email = FluxusPdvApp.getInstance().getSessionPrefs().getOwnerEmail();
            long now = DateUtil.nowMs();

            if (productId > 0) {
                ProductEntity p = db.productDao().getById(productId);
                if (p != null) {
                    p.name = name;
                    p.price = price;
                    p.updatedAtMs = now;
                    p.synced = false;
                    db.productDao().update(p);
                }
            } else {
                ProductEntity p = new ProductEntity();
                p.ownerEmail = email;
                p.name = name;
                p.price = price;
                p.createdAtMs = now;
                p.updatedAtMs = now;
                db.productDao().insert(p);
            }

            runOnUiThread(() -> {
                Toast.makeText(this, "Produto salvo!", Toast.LENGTH_SHORT).show();
                finish();
            });
        }).start();
    }
}
