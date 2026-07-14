package com.fluxuspdv.app.ui.main;

import android.content.Intent;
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
import com.fluxuspdv.app.ui.customers.CustomerListActivity;
import com.fluxuspdv.app.ui.products.ProductListActivity;
import com.fluxuspdv.app.ui.receivables.ReceivableListActivity;
import com.fluxuspdv.app.util.DateUtil;
import com.fluxuspdv.app.util.MoneyUtil;
import com.google.android.material.bottomnavigation.BottomNavigationView;

/**
 * Fragment Home: dashboard com resumo diário e atalhos rápidos.
 */
public class HomeFragment extends Fragment {

    private TextView textGreeting, textSalesCount, textRevenue, textItemsSold;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        textGreeting = view.findViewById(R.id.textGreeting);
        textSalesCount = view.findViewById(R.id.textSalesCount);
        textRevenue = view.findViewById(R.id.textRevenue);
        textItemsSold = view.findViewById(R.id.textItemsSold);

        // Saudação
        SessionPrefs prefs = FluxusPdvApp.getInstance().getSessionPrefs();
        String name = prefs.getFullName();
        if (!name.isEmpty()) {
            textGreeting.setText(getString(R.string.home_greeting, name.split(" ")[0]));
        }

        // Atalhos rápidos
        view.findViewById(R.id.btnQuickSale).setOnClickListener(v -> {
            // Navegar para aba Vender
            BottomNavigationView nav = requireActivity().findViewById(R.id.bottomNav);
            if (nav != null) nav.setSelectedItemId(R.id.nav_sale);
        });

        view.findViewById(R.id.btnQuickProducts).setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), ProductListActivity.class));
        });

        view.findViewById(R.id.btnQuickCustomers).setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), CustomerListActivity.class));
        });

        view.findViewById(R.id.btnQuickReceivables).setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), ReceivableListActivity.class));
        });

        loadDashboard();
    }

    @Override
    public void onResume() {
        super.onResume();
        loadDashboard();
    }

    private void loadDashboard() {
        new Thread(() -> {
            try {
                AppDatabase db = FluxusPdvApp.getInstance().getDatabase();
                SessionPrefs prefs = FluxusPdvApp.getInstance().getSessionPrefs();
                String email = prefs.getOwnerEmail();
                long todayMs = DateUtil.todayStartMs();

                int salesCount = db.saleDao().countSalesToday(email, todayMs);
                double revenue = db.saleDao().sumTotalToday(email, todayMs);
                int itemsSold = db.saleItemDao().countItemsSoldToday(email, todayMs);

                if (isAdded()) {
                    requireActivity().runOnUiThread(() -> {
                        textSalesCount.setText(String.valueOf(salesCount));
                        textRevenue.setText(MoneyUtil.format(revenue));
                        textItemsSold.setText(String.valueOf(itemsSold));
                    });
                }
            } catch (Exception e) {
                // Silently handle on first load with no data
            }
        }).start();
    }
}
