package com.fluxuspdv.app.data.local.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.fluxuspdv.app.data.local.entity.CustomerEntity;

import java.util.List;

@Dao
public interface CustomerDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(CustomerEntity customer);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<CustomerEntity> customers);

    @Update
    void update(CustomerEntity customer);

    @Query("SELECT * FROM customers WHERE owner_email = :ownerEmail AND is_active = 1 ORDER BY name ASC")
    List<CustomerEntity> getActiveByOwner(String ownerEmail);

    @Query("SELECT * FROM customers WHERE local_id = :localId")
    CustomerEntity getById(long localId);

    @Query("SELECT * FROM customers WHERE owner_email = :ownerEmail AND synced = 0")
    List<CustomerEntity> getUnsynced(String ownerEmail);

    @Query("UPDATE customers SET synced = 1 WHERE local_id = :localId")
    void markSynced(long localId);
}
