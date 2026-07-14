package com.fluxuspdv.app.data.local.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.fluxuspdv.app.data.local.entity.OperatorEntity;

import java.util.List;

@Dao
public interface OperatorDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(OperatorEntity operator);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<OperatorEntity> operators);

    @Update
    void update(OperatorEntity operator);

    @Query("SELECT * FROM operator_users WHERE owner_email = :ownerEmail AND is_active = 1 ORDER BY full_name ASC")
    List<OperatorEntity> getActiveByOwner(String ownerEmail);

    @Query("SELECT * FROM operator_users WHERE local_id = :localId")
    OperatorEntity getById(long localId);

    @Query("SELECT * FROM operator_users WHERE owner_email = :ownerEmail AND username = :username AND is_active = 1 LIMIT 1")
    OperatorEntity getByUsername(String ownerEmail, String username);

    @Query("SELECT * FROM operator_users WHERE owner_email = :ownerEmail AND synced = 0")
    List<OperatorEntity> getUnsynced(String ownerEmail);

    @Query("UPDATE operator_users SET synced = 1 WHERE local_id = :localId")
    void markSynced(long localId);
}
