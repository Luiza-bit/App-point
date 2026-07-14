package com.fluxuspdv.app.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.fluxuspdv.app.R;
import com.fluxuspdv.app.data.local.entity.SaleEntity;
import com.fluxuspdv.app.util.DateUtil;
import com.fluxuspdv.app.util.MoneyUtil;

import java.util.List;

public class SaleHistoryAdapter extends RecyclerView.Adapter<SaleHistoryAdapter.ViewHolder> {

    private final List<SaleEntity> sales;

    public SaleHistoryAdapter(List<SaleEntity> sales) {
        this.sales = sales;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_sale_history, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        SaleEntity sale = sales.get(position);
        holder.textSaleId.setText("#" + sale.localId);
        holder.textSaleTotal.setText(MoneyUtil.format(sale.total));
        holder.textSaleDate.setText(DateUtil.formatFull(sale.createdAtMs));
        holder.textSalePayment.setText(formatPaymentMethod(sale.paymentMethod));

        // Status com cor
        boolean cancelled = "CANCELADA".equals(sale.status);
        holder.textSaleStatus.setText(cancelled ? "Cancelada" : "Concluída");
        holder.textSaleStatus.setTextColor(holder.itemView.getContext().getColor(
                cancelled ? R.color.status_error : R.color.status_success));

        if (cancelled) {
            holder.textSaleTotal.setTextColor(holder.itemView.getContext().getColor(R.color.text_hint));
        } else {
            holder.textSaleTotal.setTextColor(holder.itemView.getContext().getColor(R.color.accent_green));
        }
    }

    @Override
    public int getItemCount() {
        return sales.size();
    }

    private String formatPaymentMethod(String method) {
        if (method == null) return "";
        switch (method) {
            case "DINHEIRO": return "Dinheiro";
            case "PIX": return "Pix";
            case "CARTAO_DEBITO": return "Débito";
            case "CARTAO_CREDITO": return "Crédito";
            case "CREDIARIO": return "Crediário";
            default: return method;
        }
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final TextView textSaleId, textSaleTotal, textSaleDate, textSalePayment, textSaleStatus;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            textSaleId = itemView.findViewById(R.id.textSaleId);
            textSaleTotal = itemView.findViewById(R.id.textSaleTotal);
            textSaleDate = itemView.findViewById(R.id.textSaleDate);
            textSalePayment = itemView.findViewById(R.id.textSalePayment);
            textSaleStatus = itemView.findViewById(R.id.textSaleStatus);
        }
    }
}
