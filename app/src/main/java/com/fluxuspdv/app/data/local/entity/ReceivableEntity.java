package com.fluxuspdv.app.data.local.entity;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "receivables")
public class ReceivableEntity {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "local_id")
    public long localId;

    @NonNull
    @ColumnInfo(name = "owner_email")
    public String ownerEmail = "";

    @ColumnInfo(name = "customer_local_id")
    public long customerLocalId;

    @ColumnInfo(name = "sale_local_id")
    public long saleLocalId;

    @ColumnInfo(name = "original_amount")
    public double originalAmount = 0.0;

    @ColumnInfo(name = "paid_amount")
    public double paidAmount = 0.0;

    @ColumnInfo(name = "remaining_amount")
    public double remainingAmount = 0.0;

    @ColumnInfo(name = "due_date_ms")
    public Long dueDateMs;

    @NonNull
    public String status = "PENDENTE_CREDIARIO";

    @ColumnInfo(name = "created_at_ms")
    public long createdAtMs = 0;

    @ColumnInfo(name = "updated_at_ms")
    public long updatedAtMs = 0;

    @ColumnInfo(name = "synced")
    public boolean synced = false;
}
