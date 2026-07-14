package com.fluxuspdv.app.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.fluxuspdv.app.R;
import com.fluxuspdv.app.data.local.entity.ProductEntity;
import com.fluxuspdv.app.util.MoneyUtil;

import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.ViewHolder> {

    public static class CartItem {
        public ProductEntity product;
        public int quantity;

        public CartItem(ProductEntity product, int quantity) {
            this.product = product;
            this.quantity = quantity;
        }
    }

    public interface OnCartChangedListener {
        void onCartChanged();
    }

    private final List<CartItem> items;
    private final OnCartChangedListener listener;

    public CartAdapter(List<CartItem> items, OnCartChangedListener listener) {
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_cart, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CartItem item = items.get(position);
        holder.textName.setText(item.product.name);
        holder.textPrice.setText(MoneyUtil.format(item.product.price));
        holder.textQty.setText(String.valueOf(item.quantity));
        holder.textTotal.setText(MoneyUtil.format(item.product.price * item.quantity));

        holder.btnIncrease.setOnClickListener(v -> {
            item.quantity++;
            notifyItemChanged(position);
            listener.onCartChanged();
        });

        holder.btnDecrease.setOnClickListener(v -> {
            item.quantity--;
            if (item.quantity <= 0) {
                items.remove(position);
                notifyItemRemoved(position);
                notifyItemRangeChanged(position, items.size());
            } else {
                notifyItemChanged(position);
            }
            listener.onCartChanged();
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final TextView textName, textPrice, textQty, textTotal;
        final ImageButton btnIncrease, btnDecrease;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            textName = itemView.findViewById(R.id.textCartItemName);
            textPrice = itemView.findViewById(R.id.textCartItemPrice);
            textQty = itemView.findViewById(R.id.textCartItemQty);
            textTotal = itemView.findViewById(R.id.textCartItemTotal);
            btnIncrease = itemView.findViewById(R.id.btnIncrease);
            btnDecrease = itemView.findViewById(R.id.btnDecrease);
        }
    }
}
