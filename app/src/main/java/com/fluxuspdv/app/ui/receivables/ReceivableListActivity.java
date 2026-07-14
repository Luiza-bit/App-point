package com.fluxuspdv.app.ui.receivables;

import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.fluxuspdv.app.FluxusPdvApp;
import com.fluxuspdv.app.R;
import com.fluxuspdv.app.data.local.AppDatabase;
import com.fluxuspdv.app.data.local.entity.ReceivableEntity;
import com.fluxuspdv.app.util.MoneyUtil;

import java.util.ArrayList;
import java.util.List;

public class ReceivableListActivity extends AppCompatActivity {

    private RecyclerView recycler;
    private TextView textEmpty;
    private final List<ReceivableEntity> receivables = new ArrayList<>();
    private RecyclerView.Adapter<?> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(getColor(R.color.dark_bg));

        // Título
        TextView title = new TextView(this);
        title.setText(R.string.receivables_title);
        title.setTextColor(getColor(R.color.accent_cyan));
        title.setTextSize(22);
        title.setPadding(32, 48, 32, 16);
        root.addView(title);

        recycler = new RecyclerView(this);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setPadding(32, 16, 32, 32);
        recycler.setClipToPadding(false);
        LinearLayout.LayoutParams rlp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1);
        recycler.setLayoutParams(rlp);
        root.addView(recycler);

        textEmpty = new TextView(this);
        textEmpty.setText(R.string.receivables_empty);
        textEmpty.setTextColor(getColor(R.color.text_hint));
        textEmpty.setTextSize(16);
        textEmpty.setGravity(Gravity.CENTER);
        textEmpty.setPadding(0, 100, 0, 0);
        root.addView(textEmpty);

        setContentView(root);

        adapter = new RecyclerView.Adapter<RecyclerView.ViewHolder>() {
            @Override
            public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
                LinearLayout ll = new LinearLayout(parent.getContext());
                ll.setOrientation(LinearLayout.HORIZONTAL);
                ll.setBackgroundResource(R.drawable.bg_card_dark);
                ll.setPadding(32, 24, 32, 24);
                ll.setGravity(Gravity.CENTER_VERTICAL);
                LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                lp.bottomMargin = 16;
                ll.setLayoutParams(lp);

                LinearLayout info = new LinearLayout(parent.getContext());
                info.setOrientation(LinearLayout.VERTICAL);
                LinearLayout.LayoutParams ilp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1);
                info.setLayoutParams(ilp);

                TextView status = new TextView(parent.getContext());
                status.setId(android.R.id.text1);
                status.setTextSize(14);
                info.addView(status);

                TextView details = new TextView(parent.getContext());
                details.setId(android.R.id.text2);
                details.setTextColor(getColor(R.color.text_secondary));
                details.setTextSize(12);
                info.addView(details);

                ll.addView(info);

                TextView amount = new TextView(parent.getContext());
                amount.setId(android.R.id.summary);
                amount.setTextSize(18);
                amount.setTextColor(getColor(R.color.status_warning));
                ll.addView(amount);

                return new RecyclerView.ViewHolder(ll) {};
            }

            @Override
            public void onBindViewHolder(RecyclerView.ViewHolder holder, int pos) {
                ReceivableEntity r = receivables.get(pos);
                TextView status = holder.itemView.findViewById(android.R.id.text1);
                TextView details = holder.itemView.findViewById(android.R.id.text2);
                TextView amount = holder.itemView.findViewById(android.R.id.summary);

                boolean isPending = "PENDENTE_CREDIARIO".equals(r.status);
                status.setText(isPending ? "Pendente" : "Quitado");
                status.setTextColor(getColor(isPending ? R.color.status_warning : R.color.status_success));
                details.setText("Venda #" + r.saleLocalId);
                amount.setText(MoneyUtil.format(r.remainingAmount));

                holder.itemView.setOnClickListener(v -> {
                    if (isPending) {
                        android.content.Intent intent = new android.content.Intent(ReceivableListActivity.this, PaymentActivity.class);
                        intent.putExtra("receivable_id", r.localId);
                        startActivity(intent);
                    }
                });
            }

            @Override
            public int getItemCount() { return receivables.size(); }
        };
        recycler.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadReceivables();
    }

    private void loadReceivables() {
        new Thread(() -> {
            AppDatabase db = FluxusPdvApp.getInstance().getDatabase();
            String email = FluxusPdvApp.getInstance().getSessionPrefs().getOwnerEmail();
            List<ReceivableEntity> list = db.receivableDao().getAllByOwner(email);
            
            runOnUiThread(() -> {
                receivables.clear();
                receivables.addAll(list);
                adapter.notifyDataSetChanged();
                textEmpty.setVisibility(receivables.isEmpty() ? View.VISIBLE : View.GONE);
            });
        }).start();
    }
}
