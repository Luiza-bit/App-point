package com.fluxuspdv.app.data.local.entity;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "sales")
public class SaleEntity {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "local_id")
    public long localId;

    @NonNull
    @ColumnInfo(name = "owner_email")
    public String ownerEmail = "";

    @ColumnInfo(name = "user_local_id")
    public long userLocalId;

    @ColumnInfo(name = "customer_local_id")
    public Long customerLocalId;

    @NonNull
    @ColumnInfo(name = "payment_method")
    public String paymentMethod = "";

    public double subtotal = 0.0;
    public double discount = 0.0;
    public double total = 0.0;

    @NonNull
    public String status = "CONCLUIDA";

    @ColumnInfo(name = "created_at_ms")
    public long createdAtMs = 0;

    @ColumnInfo(name = "synced")
    public boolean synced = false;
}
