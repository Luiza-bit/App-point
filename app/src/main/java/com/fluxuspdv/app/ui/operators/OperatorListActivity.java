package com.fluxuspdv.app.ui.operators;

import android.content.Intent;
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
import com.fluxuspdv.app.data.local.entity.OperatorEntity;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class OperatorListActivity extends AppCompatActivity {

    private RecyclerView recycler;
    private TextView textEmpty;
    private final List<OperatorEntity> operators = new ArrayList<>();
    private RecyclerView.Adapter<?> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        androidx.coordinatorlayout.widget.CoordinatorLayout root = new androidx.coordinatorlayout.widget.CoordinatorLayout(this);
        root.setBackgroundColor(getColor(R.color.dark_bg));

        recycler = new RecyclerView(this);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setPadding(32, 32, 32, 200);
        recycler.setClipToPadding(false);
        root.addView(recycler);

        textEmpty = new TextView(this);
        textEmpty.setText(R.string.operators_empty);
        textEmpty.setTextColor(getColor(R.color.text_hint));
        textEmpty.setTextSize(16);
        textEmpty.setGravity(Gravity.CENTER);
        textEmpty.setPadding(0, 200, 0, 0);
        root.addView(textEmpty);

        FloatingActionButton fab = new FloatingActionButton(this);
        fab.setImageResource(android.R.drawable.ic_input_add);
        fab.setBackgroundTintList(android.content.res.ColorStateList.valueOf(getColor(R.color.accent_cyan)));
        androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams fabParams =
                new androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams(
                        ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        fabParams.gravity = Gravity.BOTTOM | Gravity.END;
        fabParams.setMargins(0, 0, 48, 48);
        fab.setLayoutParams(fabParams);
        fab.setOnClickListener(v -> startActivity(new Intent(this, OperatorFormActivity.class)));
        root.addView(fab);

        setContentView(root);

        adapter = new RecyclerView.Adapter<RecyclerView.ViewHolder>() {
            @Override
            public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
                LinearLayout ll = new LinearLayout(parent.getContext());
                ll.setOrientation(LinearLayout.VERTICAL);
                ll.setBackgroundResource(R.drawable.bg_card_dark);
                ll.setPadding(32, 24, 32, 24);
                LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                lp.bottomMargin = 16;
                ll.setLayoutParams(lp);

                TextView name = new TextView(parent.getContext());
                name.setId(android.R.id.text1);
                name.setTextColor(getColor(R.color.text_primary));
                name.setTextSize(16);
                ll.addView(name);

                TextView info = new TextView(parent.getContext());
                info.setId(android.R.id.text2);
                info.setTextColor(getColor(R.color.text_secondary));
                info.setTextSize(13);
                ll.addView(info);

                return new RecyclerView.ViewHolder(ll) {};
            }

            @Override
            public void onBindViewHolder(RecyclerView.ViewHolder holder, int pos) {
                OperatorEntity op = operators.get(pos);
                ((TextView) holder.itemView.findViewById(android.R.id.text1)).setText(op.fullName);
                ((TextView) holder.itemView.findViewById(android.R.id.text2)).setText("@" + op.username + " · " + op.role);
            }

            @Override
            public int getItemCount() { return operators.size(); }
        };
        recycler.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadOperators();
    }

    private void loadOperators() {
        new Thread(() -> {
            AppDatabase db = FluxusPdvApp.getInstance().getDatabase();
            String email = FluxusPdvApp.getInstance().getSessionPrefs().getOwnerEmail();
            List<OperatorEntity> list = db.operatorDao().getActiveByOwner(email);
            runOnUiThread(() -> {
                operators.clear();
                operators.addAll(list);
                adapter.notifyDataSetChanged();
                textEmpty.setVisibility(operators.isEmpty() ? View.VISIBLE : View.GONE);
            });
        }).start();
    }
}
