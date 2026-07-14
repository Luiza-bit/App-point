package com.fluxuspdv.app.data.local.entity;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "sale_items")
public class SaleItemEntity {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "local_id")
    public long localId;

    @NonNull
    @ColumnInfo(name = "owner_email")
    public String ownerEmail = "";

    @ColumnInfo(name = "sale_local_id")
    public long saleLocalId;

    @ColumnInfo(name = "product_local_id")
    public long productLocalId;

    @NonNull
    @ColumnInfo(name = "product_name_snapshot")
    public String productNameSnapshot = "";

    @ColumnInfo(name = "unit_price_snapshot")
    public double unitPriceSnapshot = 0.0;

    public int quantity = 1;

    @ColumnInfo(name = "total_price")
    public double totalPrice = 0.0;

    @ColumnInfo(name = "paid_quantity")
    public int paidQuantity = 0;

    @ColumnInfo(name = "synced")
    public boolean synced = false;
}
