package com.fluxuspdv.app.ui.products;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.fluxuspdv.app.FluxusPdvApp;
import com.fluxuspdv.app.R;
import com.fluxuspdv.app.data.local.AppDatabase;
import com.fluxuspdv.app.data.local.entity.ProductEntity;
import com.fluxuspdv.app.ui.adapters.ProductAdapter;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class ProductListActivity extends AppCompatActivity {

    private RecyclerView recycler;
    private TextView textEmpty;
    private final List<ProductEntity> products = new ArrayList<>();
    private ProductAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Layout programático para manter limpo
        androidx.coordinatorlayout.widget.CoordinatorLayout root = new androidx.coordinatorlayout.widget.CoordinatorLayout(this);
        root.setBackgroundColor(getColor(R.color.dark_bg));

        recycler = new RecyclerView(this);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setPadding(32, 32, 32, 200);
        recycler.setClipToPadding(false);
        root.addView(recycler);

        textEmpty = new TextView(this);
        textEmpty.setText(R.string.products_empty);
        textEmpty.setTextColor(getColor(R.color.text_hint));
        textEmpty.setTextSize(16);
        textEmpty.setGravity(android.view.Gravity.CENTER);
        textEmpty.setPadding(0, 200, 0, 0);
        root.addView(textEmpty);

        FloatingActionButton fab = new FloatingActionButton(this);
        fab.setImageResource(android.R.drawable.ic_input_add);
        fab.setBackgroundTintList(android.content.res.ColorStateList.valueOf(getColor(R.color.accent_cyan)));
        androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams fabParams =
                new androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams(
                        android.view.ViewGroup.LayoutParams.WRAP_CONTENT,
                        android.view.ViewGroup.LayoutParams.WRAP_CONTENT);
        fabParams.gravity = android.view.Gravity.BOTTOM | android.view.Gravity.END;
        fabParams.setMargins(0, 0, 48, 48);
        fab.setLayoutParams(fabParams);
        fab.setOnClickListener(v -> startActivity(new Intent(this, ProductFormActivity.class)));
        root.addView(fab);

        setContentView(root);

        adapter = new ProductAdapter(products, product -> {
            Intent intent = new Intent(this, ProductFormActivity.class);
            intent.putExtra("product_id", product.localId);
            startActivity(intent);
        });
        recycler.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadProducts();
    }

    private void loadProducts() {
        new Thread(() -> {
            AppDatabase db = FluxusPdvApp.getInstance().getDatabase();
            String email = FluxusPdvApp.getInstance().getSessionPrefs().getOwnerEmail();
            List<ProductEntity> list = db.productDao().getActiveByOwner(email);
            runOnUiThread(() -> {
                products.clear();
                products.addAll(list);
                adapter.notifyDataSetChanged();
                textEmpty.setVisibility(products.isEmpty() ? android.view.View.VISIBLE : android.view.View.GONE);
            });
        }).start();
    }
}
