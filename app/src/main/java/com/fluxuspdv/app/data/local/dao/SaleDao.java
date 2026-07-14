package com.fluxuspdv.app.data.local.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.fluxuspdv.app.data.local.entity.SaleEntity;

import java.util.List;

@Dao
public interface SaleDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(SaleEntity sale);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<SaleEntity> sales);

    @Query("SELECT * FROM sales WHERE owner_email = :ownerEmail ORDER BY created_at_ms DESC")
    List<SaleEntity> getAllByOwner(String ownerEmail);

    @Query("SELECT * FROM sales WHERE owner_email = :ownerEmail AND created_at_ms >= :startMs ORDER BY created_at_ms DESC")
    List<SaleEntity> getByOwnerSince(String ownerEmail, long startMs);

    @Query("SELECT * FROM sales WHERE local_id = :localId")
    SaleEntity getById(long localId);

    @Query("UPDATE sales SET status = 'CANCELADA' WHERE local_id = :localId")
    void cancel(long localId);

    @Query("SELECT COUNT(*) FROM sales WHERE owner_email = :ownerEmail AND status != 'CANCELADA' AND created_at_ms >= :startMs")
    int countSalesToday(String ownerEmail, long startMs);

    @Query("SELECT COALESCE(SUM(total), 0) FROM sales WHERE owner_email = :ownerEmail AND status != 'CANCELADA' AND created_at_ms >= :startMs")
    double sumTotalToday(String ownerEmail, long startMs);

    @Query("SELECT COALESCE(SUM(total), 0) FROM sales WHERE owner_email = :ownerEmail AND status != 'CANCELADA' AND payment_method = :method AND created_at_ms >= :startMs")
    double sumByPaymentMethod(String ownerEmail, String method, long startMs);

    @Query("SELECT * FROM sales WHERE owner_email = :ownerEmail AND synced = 0")
    List<SaleEntity> getUnsynced(String ownerEmail);

    @Query("UPDATE sales SET synced = 1 WHERE local_id = :localId")
    void markSynced(long localId);
}
