package com.fluxuspdv.app.ui.receivables;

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
import com.fluxuspdv.app.data.local.entity.ReceivableEntity;
import com.fluxuspdv.app.util.DateUtil;
import com.fluxuspdv.app.util.MoneyUtil;

public class PaymentActivity extends AppCompatActivity {

    private TextView textTotal, textRemaining;
    private EditText editAmount;
    private long receivableId = -1;
    private ReceivableEntity receivable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        receivableId = getIntent().getLongExtra("receivable_id", -1);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(getColor(R.color.dark_bg));
        root.setPadding(48, 64, 48, 48);

        TextView title = new TextView(this);
        title.setText(R.string.receivables_pay);
        title.setTextColor(getColor(R.color.accent_cyan));
        title.setTextSize(24);
        root.addView(title);

        textTotal = new TextView(this);
        textTotal.setTextColor(getColor(R.color.text_primary));
        textTotal.setTextSize(16);
        textTotal.setPadding(0, 32, 0, 8);
        root.addView(textTotal);

        textRemaining = new TextView(this);
        textRemaining.setTextColor(getColor(R.color.status_warning));
        textRemaining.setTextSize(18);
        textRemaining.setPadding(0, 0, 0, 32);
        root.addView(textRemaining);

        editAmount = new EditText(this);
        editAmount.setHint("Valor do pagamento");
        editAmount.setTextColor(getColor(R.color.text_primary));
        editAmount.setHintTextColor(getColor(R.color.text_hint));
        editAmount.setBackgroundResource(R.drawable.bg_input_field);
        editAmount.setPadding(32, 32, 32, 32);
        editAmount.setInputType(android.text.InputType.TYPE_CLASS_NUMBER | android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL);
        root.addView(editAmount);

        Button btnPay = new Button(this);
        btnPay.setText("Confirmar Pagamento");
        btnPay.setBackgroundResource(R.drawable.bg_button_primary);
        btnPay.setTextColor(getColor(R.color.text_primary));
        btnPay.setAllCaps(false);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 144);
        lp.topMargin = 48;
        btnPay.setLayoutParams(lp);
        btnPay.setOnClickListener(v -> processPayment());
        root.addView(btnPay);

        setContentView(root);

        loadReceivable();
    }

    private void loadReceivable() {
        if (receivableId == -1) {
            finish();
            return;
        }
        new Thread(() -> {
            receivable = FluxusPdvApp.getInstance().getDatabase().receivableDao().getById(receivableId);
            if (receivable != null) {
                runOnUiThread(() -> {
                    textTotal.setText("Total da Venda: " + MoneyUtil.format(receivable.originalAmount));
                    textRemaining.setText("Restante: " + MoneyUtil.format(receivable.remainingAmount));
                    editAmount.setText(String.valueOf(receivable.remainingAmount));
                });
            }
        }).start();
    }

    private void processPayment() {
        if (receivable == null) return;
        
        String amountStr = editAmount.getText().toString().trim();
        if (amountStr.isEmpty()) return;

        double amount;
        try {
            amount = Double.parseDouble(amountStr.replace(",", "."));
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Valor inválido", Toast.LENGTH_SHORT).show();
            return;
        }

        if (amount <= 0 || amount > receivable.remainingAmount) {
            Toast.makeText(this, "Valor inválido. Deve ser maior que 0 e até " + MoneyUtil.format(receivable.remainingAmount), Toast.LENGTH_SHORT).show();
            return;
        }

        new Thread(() -> {
            AppDatabase db = FluxusPdvApp.getInstance().getDatabase();
            receivable.paidAmount += amount;
            receivable.remainingAmount = receivable.originalAmount - receivable.paidAmount;
            
            if (receivable.remainingAmount <= 0.01) { // margem de erro float
                receivable.remainingAmount = 0;
                receivable.status = "QUITADO";
            }
            receivable.updatedAtMs = DateUtil.nowMs();
            receivable.synced = false;
            
            db.receivableDao().update(receivable);
            
            runOnUiThread(() -> {
                Toast.makeText(this, "Pagamento registrado com sucesso", Toast.LENGTH_SHORT).show();
                finish();
            });
        }).start();
    }
}
