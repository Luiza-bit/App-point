package com.fluxuspdv.app.data.local.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.fluxuspdv.app.data.local.entity.SaleItemEntity;

import java.util.List;

@Dao
public interface SaleItemDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(SaleItemEntity item);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<SaleItemEntity> items);

    @Query("SELECT * FROM sale_items WHERE owner_email = :ownerEmail AND sale_local_id = :saleLocalId")
    List<SaleItemEntity> getBySaleId(String ownerEmail, long saleLocalId);

    @Query("SELECT COALESCE(SUM(quantity), 0) FROM sale_items si INNER JOIN sales s ON si.sale_local_id = s.local_id AND si.owner_email = s.owner_email WHERE s.owner_email = :ownerEmail AND s.status != 'CANCELADA' AND s.created_at_ms >= :startMs")
    int countItemsSoldToday(String ownerEmail, long startMs);

    @Query("UPDATE sale_items SET paid_quantity = :paidQty, synced = 0 WHERE local_id = :localId")
    void updatePaidQuantity(long localId, int paidQty);

    @Query("SELECT * FROM sale_items WHERE owner_email = :ownerEmail AND synced = 0")
    List<SaleItemEntity> getUnsynced(String ownerEmail);

    @Query("UPDATE sale_items SET synced = 1 WHERE local_id = :localId")
    void markSynced(long localId);
}
