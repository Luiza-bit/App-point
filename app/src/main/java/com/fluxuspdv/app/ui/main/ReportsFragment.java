package com.fluxuspdv.app.ui.main;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.fluxuspdv.app.FluxusPdvApp;
import com.fluxuspdv.app.R;
import com.fluxuspdv.app.data.local.AppDatabase;
import com.fluxuspdv.app.data.prefs.SessionPrefs;
import com.fluxuspdv.app.util.DateUtil;
import com.fluxuspdv.app.util.MoneyUtil;

/**
 * Fragment Relatórios com fechamento de caixa do dia.
 */
public class ReportsFragment extends Fragment {

    private TextView textTotalSold, textCash, textPix, textCard, textCrediario;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_reports, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        textTotalSold = view.findViewById(R.id.textTotalSold);
        textCash = view.findViewById(R.id.textCash);
        textPix = view.findViewById(R.id.textPix);
        textCard = view.findViewById(R.id.textCard);
        textCrediario = view.findViewById(R.id.textCrediario);

        loadReport();
    }

    @Override
    public void onResume() {
        super.onResume();
        loadReport();
    }

    private void loadReport() {
        new Thread(() -> {
            try {
                AppDatabase db = FluxusPdvApp.getInstance().getDatabase();
                SessionPrefs prefs = FluxusPdvApp.getInstance().getSessionPrefs();
                String email = prefs.getOwnerEmail();
                long todayMs = DateUtil.todayStartMs();

                double total = db.saleDao().sumTotalToday(email, todayMs);
                double cash = db.saleDao().sumByPaymentMethod(email, "DINHEIRO", todayMs);
                double pix = db.saleDao().sumByPaymentMethod(email, "PIX", todayMs);
                double debit = db.saleDao().sumByPaymentMethod(email, "CARTAO_DEBITO", todayMs);
                double credit = db.saleDao().sumByPaymentMethod(email, "CARTAO_CREDITO", todayMs);
                double crediario = db.saleDao().sumByPaymentMethod(email, "CREDIARIO", todayMs);

                if (isAdded()) {
                    requireActivity().runOnUiThread(() -> {
                        textTotalSold.setText(MoneyUtil.format(total));
                        textCash.setText(MoneyUtil.format(cash));
                        textPix.setText(MoneyUtil.format(pix));
                        textCard.setText(MoneyUtil.format(debit + credit));
                        textCrediario.setText(MoneyUtil.format(crediario));
                    });
                }
            } catch (Exception ignored) {}
        }).start();
    }
}
