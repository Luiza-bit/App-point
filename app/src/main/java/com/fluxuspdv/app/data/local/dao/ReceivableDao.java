package com.fluxuspdv.app.data.local.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.fluxuspdv.app.data.local.entity.ReceivableEntity;

import java.util.List;

@Dao
public interface ReceivableDao {

    @Insert
    long insert(ReceivableEntity receivable);

    @Update
    void update(ReceivableEntity receivable);

    @Query("SELECT * FROM receivables WHERE owner_email = :ownerEmail ORDER BY created_at_ms DESC")
    List<ReceivableEntity> getAllByOwner(String ownerEmail);

    @Query("SELECT * FROM receivables WHERE owner_email = :ownerEmail AND status = 'PENDENTE_CREDIARIO' ORDER BY created_at_ms DESC")
    List<ReceivableEntity> getPendingByOwner(String ownerEmail);

    @Query("SELECT * FROM receivables WHERE local_id = :localId LIMIT 1")
    ReceivableEntity getById(long localId);
}
