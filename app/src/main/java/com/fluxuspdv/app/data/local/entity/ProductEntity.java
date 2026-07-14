package com.fluxuspdv.app.data.local.entity;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "products")
public class ProductEntity {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "local_id")
    public long localId;

    @NonNull
    @ColumnInfo(name = "owner_email")
    public String ownerEmail = "";

    @NonNull
    public String name = "";

    public double price = 0.0;

    @ColumnInfo(name = "category_local_id")
    public long categoryLocalId = 0;

    @ColumnInfo(name = "photo_url")
    public String photoUrl;

    @ColumnInfo(name = "is_active")
    public boolean isActive = true;

    @ColumnInfo(name = "created_at_ms")
    public long createdAtMs = 0;

    @ColumnInfo(name = "updated_at_ms")
    public long updatedAtMs = 0;

    @ColumnInfo(name = "synced")
    public boolean synced = false;
}
