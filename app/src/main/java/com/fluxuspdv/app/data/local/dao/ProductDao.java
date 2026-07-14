package com.fluxuspdv.app.data.local.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.fluxuspdv.app.data.local.entity.ProductEntity;

import java.util.List;

@Dao
public interface ProductDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(ProductEntity product);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<ProductEntity> products);

    @Update
    void update(ProductEntity product);

    @Query("SELECT * FROM products WHERE owner_email = :ownerEmail AND is_active = 1 ORDER BY name ASC")
    List<ProductEntity> getActiveByOwner(String ownerEmail);

    @Query("SELECT * FROM products WHERE owner_email = :ownerEmail AND is_active = 1 AND name LIKE '%' || :query || '%' ORDER BY name ASC")
    List<ProductEntity> searchByName(String ownerEmail, String query);

    @Query("SELECT * FROM products WHERE local_id = :localId")
    ProductEntity getById(long localId);

    @Query("UPDATE products SET is_active = 0, updated_at_ms = :now WHERE local_id = :localId")
    void softDelete(long localId, long now);

    @Query("SELECT * FROM products WHERE owner_email = :ownerEmail AND synced = 0")
    List<ProductEntity> getUnsynced(String ownerEmail);

    @Query("UPDATE products SET synced = 1 WHERE local_id = :localId")
    void markSynced(long localId);

    @Query("SELECT COUNT(*) FROM products WHERE owner_email = :ownerEmail AND is_active = 1")
    int countActive(String ownerEmail);
}
