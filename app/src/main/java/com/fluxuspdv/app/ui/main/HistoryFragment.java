package com.fluxuspdv.app.ui.main;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.fluxuspdv.app.FluxusPdvApp;
import com.fluxuspdv.app.R;
import com.fluxuspdv.app.data.local.AppDatabase;
import com.fluxuspdv.app.data.local.entity.SaleEntity;
import com.fluxuspdv.app.data.prefs.SessionPrefs;
import com.fluxuspdv.app.ui.adapters.SaleHistoryAdapter;
import com.fluxuspdv.app.util.DateUtil;
import com.google.android.material.chip.Chip;

import java.util.ArrayList;
import java.util.List;

/**
 * Fragment Histórico de vendas com filtros por período.
 */
public class HistoryFragment extends Fragment {

    private RecyclerView recyclerHistory;
    private TextView textEmpty;
    private SaleHistoryAdapter adapter;
    private final List<SaleEntity> salesList = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_history, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerHistory = view.findViewById(R.id.recyclerHistory);
        textEmpty = view.findViewById(R.id.textEmpty);

        recyclerHistory.setLayoutManager(new LinearLayoutManager(requireContext()));
        adapter = new SaleHistoryAdapter(salesList);
        recyclerHistory.setAdapter(adapter);

        Chip chipToday = view.findViewById(R.id.chipToday);
        Chip chipWeek = view.findViewById(R.id.chipWeek);
        Chip chipAll = view.findViewById(R.id.chipAll);

        chipToday.setOnClickListener(v -> loadSales(DateUtil.todayStartMs()));
        chipWeek.setOnClickListener(v -> loadSales(DateUtil.weekStartMs()));
        chipAll.setOnClickListener(v -> loadSales(0));

        chipToday.setChecked(true);
        loadSales(DateUtil.todayStartMs());
    }

    @Override
    public void onResume() {
        super.onResume();
        loadSales(DateUtil.todayStartMs());
    }

    private void loadSales(long sinceMs) {
        new Thread(() -> {
            AppDatabase db = FluxusPdvApp.getInstance().getDatabase();
            SessionPrefs prefs = FluxusPdvApp.getInstance().getSessionPrefs();
            String email = prefs.getOwnerEmail();

            List<SaleEntity> sales;
            if (sinceMs > 0) {
                sales = db.saleDao().getByOwnerSince(email, sinceMs);
            } else {
                sales = db.saleDao().getAllByOwner(email);
            }

            if (isAdded()) {
                requireActivity().runOnUiThread(() -> {
                    salesList.clear();
                    salesList.addAll(sales);
                    adapter.notifyDataSetChanged();
                    textEmpty.setVisibility(salesList.isEmpty() ? View.VISIBLE : View.GONE);
                    recyclerHistory.setVisibility(salesList.isEmpty() ? View.GONE : View.VISIBLE);
                });
            }
        }).start();
    }
}
