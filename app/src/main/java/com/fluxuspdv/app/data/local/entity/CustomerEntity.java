package com.fluxuspdv.app.data.local.entity;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "customers")
public class CustomerEntity {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "local_id")
    public long localId;

    @NonNull
    @ColumnInfo(name = "owner_email")
    public String ownerEmail = "";

    @NonNull
    public String name = "";

    @NonNull
    public String phone = "";

    @ColumnInfo(name = "is_active")
    public boolean isActive = true;

    @ColumnInfo(name = "created_at_ms")
    public long createdAtMs = 0;

    @ColumnInfo(name = "synced")
    public boolean synced = false;
}
