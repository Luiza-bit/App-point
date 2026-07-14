package com.fluxuspdv.app.data.local.entity;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "operator_users")
public class OperatorEntity {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "local_id")
    public long localId;

    @NonNull
    @ColumnInfo(name = "owner_email")
    public String ownerEmail = "";

    @NonNull
    @ColumnInfo(name = "full_name")
    public String fullName = "";

    @NonNull
    public String username = "";

    @NonNull
    public String role = "OPERADOR";

    @ColumnInfo(name = "recovery_email")
    public String recoveryEmail;

    @NonNull
    @ColumnInfo(name = "password_hash")
    public String passwordHash = "";

    @ColumnInfo(name = "is_active")
    public boolean isActive = true;

    // Permissões
    @ColumnInfo(name = "can_sell")
    public boolean canSell = true;

    @ColumnInfo(name = "can_manage_products")
    public boolean canManageProducts = false;

    @ColumnInfo(name = "can_receive_payments")
    public boolean canReceivePayments = true;

    @ColumnInfo(name = "can_view_reports")
    public boolean canViewReports = false;

    @ColumnInfo(name = "can_cancel_sales")
    public boolean canCancelSales = false;

    @ColumnInfo(name = "updated_at_ms")
    public long updatedAtMs = 0;

    @ColumnInfo(name = "synced")
    public boolean synced = false;
}
