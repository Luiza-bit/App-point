package com.fluxuspdv.app.data.local.entity;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "profiles")
public class ProfileEntity {

    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "owner_email")
    public String ownerEmail;

    @NonNull
    public String login;

    @NonNull
    @ColumnInfo(name = "full_name")
    public String fullName;

    @NonNull
    @ColumnInfo(name = "recovery_email")
    public String recoveryEmail;

    @ColumnInfo(name = "terms_version")
    public String termsVersion = "2.0";

    @ColumnInfo(name = "updated_at_ms")
    public long updatedAtMs = 0;

    public ProfileEntity() {
        this.ownerEmail = "";
        this.login = "";
        this.fullName = "";
        this.recoveryEmail = "";
    }
}
