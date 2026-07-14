package com.fluxuspdv.app.data.local.dao;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import com.fluxuspdv.app.data.local.entity.ReceivableEntity;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class ReceivableDao_Impl implements ReceivableDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<ReceivableEntity> __insertAdapterOfReceivableEntity;

  private final EntityDeleteOrUpdateAdapter<ReceivableEntity> __updateAdapterOfReceivableEntity;

  public ReceivableDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfReceivableEntity = new EntityInsertAdapter<ReceivableEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `receivables` (`local_id`,`owner_email`,`customer_local_id`,`sale_local_id`,`original_amount`,`paid_amount`,`remaining_amount`,`due_date_ms`,`status`,`created_at_ms`,`updated_at_ms`,`synced`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, final ReceivableEntity entity) {
        statement.bindLong(1, entity.localId);
        if (entity.ownerEmail == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.ownerEmail);
        }
        statement.bindLong(3, entity.customerLocalId);
        statement.bindLong(4, entity.saleLocalId);
        statement.bindDouble(5, entity.originalAmount);
        statement.bindDouble(6, entity.paidAmount);
        statement.bindDouble(7, entity.remainingAmount);
        if (entity.dueDateMs == null) {
          statement.bindNull(8);
        } else {
          statement.bindLong(8, entity.dueDateMs);
        }
        if (entity.status == null) {
          statement.bindNull(9);
        } else {
          statement.bindText(9, entity.status);
        }
        statement.bindLong(10, entity.createdAtMs);
        statement.bindLong(11, entity.updatedAtMs);
        final int _tmp = entity.synced ? 1 : 0;
        statement.bindLong(12, _tmp);
      }
    };
    this.__updateAdapterOfReceivableEntity = new EntityDeleteOrUpdateAdapter<ReceivableEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `receivables` SET `local_id` = ?,`owner_email` = ?,`customer_local_id` = ?,`sale_local_id` = ?,`original_amount` = ?,`paid_amount` = ?,`remaining_amount` = ?,`due_date_ms` = ?,`status` = ?,`created_at_ms` = ?,`updated_at_ms` = ?,`synced` = ? WHERE `local_id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, final ReceivableEntity entity) {
        statement.bindLong(1, entity.localId);
        if (entity.ownerEmail == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.ownerEmail);
        }
        statement.bindLong(3, entity.customerLocalId);
        statement.bindLong(4, entity.saleLocalId);
        statement.bindDouble(5, entity.originalAmount);
        statement.bindDouble(6, entity.paidAmount);
        statement.bindDouble(7, entity.remainingAmount);
        if (entity.dueDateMs == null) {
          statement.bindNull(8);
        } else {
          statement.bindLong(8, entity.dueDateMs);
        }
        if (entity.status == null) {
          statement.bindNull(9);
        } else {
          statement.bindText(9, entity.status);
        }
        statement.bindLong(10, entity.createdAtMs);
        statement.bindLong(11, entity.updatedAtMs);
        final int _tmp = entity.synced ? 1 : 0;
        statement.bindLong(12, _tmp);
        statement.bindLong(13, entity.localId);
      }
    };
  }

  @Override
  public long insert(final ReceivableEntity receivable) {
    return DBUtil.performBlocking(__db, false, true, (_connection) -> {
      return __insertAdapterOfReceivableEntity.insertAndReturnId(_connection, receivable);
    });
  }

  @Override
  public void update(final ReceivableEntity receivable) {
    DBUtil.performBlocking(__db, false, true, (_connection) -> {
      __updateAdapterOfReceivableEntity.handle(_connection, receivable);
      return null;
    });
  }

  @Override
  public List<ReceivableEntity> getAllByOwner(final String ownerEmail) {
    final String _sql = "SELECT * FROM receivables WHERE owner_email = ? ORDER BY created_at_ms DESC";
    return DBUtil.performBlocking(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (ownerEmail == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, ownerEmail);
        }
        final int _columnIndexOfLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "local_id");
        final int _columnIndexOfOwnerEmail = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "owner_email");
        final int _columnIndexOfCustomerLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "customer_local_id");
        final int _columnIndexOfSaleLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "sale_local_id");
        final int _columnIndexOfOriginalAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "original_amount");
        final int _columnIndexOfPaidAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "paid_amount");
        final int _columnIndexOfRemainingAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "remaining_amount");
        final int _columnIndexOfDueDateMs = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "due_date_ms");
        final int _columnIndexOfStatus = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "status");
        final int _columnIndexOfCreatedAtMs = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "created_at_ms");
        final int _columnIndexOfUpdatedAtMs = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "updated_at_ms");
        final int _columnIndexOfSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "synced");
        final List<ReceivableEntity> _result = new ArrayList<ReceivableEntity>();
        while (_stmt.step()) {
          final ReceivableEntity _item;
          _item = new ReceivableEntity();
          _item.localId = _stmt.getLong(_columnIndexOfLocalId);
          if (_stmt.isNull(_columnIndexOfOwnerEmail)) {
            _item.ownerEmail = null;
          } else {
            _item.ownerEmail = _stmt.getText(_columnIndexOfOwnerEmail);
          }
          _item.customerLocalId = _stmt.getLong(_columnIndexOfCustomerLocalId);
          _item.saleLocalId = _stmt.getLong(_columnIndexOfSaleLocalId);
          _item.originalAmount = _stmt.getDouble(_columnIndexOfOriginalAmount);
          _item.paidAmount = _stmt.getDouble(_columnIndexOfPaidAmount);
          _item.remainingAmount = _stmt.getDouble(_columnIndexOfRemainingAmount);
          if (_stmt.isNull(_columnIndexOfDueDateMs)) {
            _item.dueDateMs = null;
          } else {
            _item.dueDateMs = _stmt.getLong(_columnIndexOfDueDateMs);
          }
          if (_stmt.isNull(_columnIndexOfStatus)) {
            _item.status = null;
          } else {
            _item.status = _stmt.getText(_columnIndexOfStatus);
          }
          _item.createdAtMs = _stmt.getLong(_columnIndexOfCreatedAtMs);
          _item.updatedAtMs = _stmt.getLong(_columnIndexOfUpdatedAtMs);
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfSynced));
          _item.synced = _tmp != 0;
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public List<ReceivableEntity> getPendingByOwner(final String ownerEmail) {
    final String _sql = "SELECT * FROM receivables WHERE owner_email = ? AND status = 'PENDENTE_CREDIARIO' ORDER BY created_at_ms DESC";
    return DBUtil.performBlocking(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (ownerEmail == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, ownerEmail);
        }
        final int _columnIndexOfLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "local_id");
        final int _columnIndexOfOwnerEmail = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "owner_email");
        final int _columnIndexOfCustomerLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "customer_local_id");
        final int _columnIndexOfSaleLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "sale_local_id");
        final int _columnIndexOfOriginalAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "original_amount");
        final int _columnIndexOfPaidAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "paid_amount");
        final int _columnIndexOfRemainingAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "remaining_amount");
        final int _columnIndexOfDueDateMs = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "due_date_ms");
        final int _columnIndexOfStatus = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "status");
        final int _columnIndexOfCreatedAtMs = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "created_at_ms");
        final int _columnIndexOfUpdatedAtMs = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "updated_at_ms");
        final int _columnIndexOfSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "synced");
        final List<ReceivableEntity> _result = new ArrayList<ReceivableEntity>();
        while (_stmt.step()) {
          final ReceivableEntity _item;
          _item = new ReceivableEntity();
          _item.localId = _stmt.getLong(_columnIndexOfLocalId);
          if (_stmt.isNull(_columnIndexOfOwnerEmail)) {
            _item.ownerEmail = null;
          } else {
            _item.ownerEmail = _stmt.getText(_columnIndexOfOwnerEmail);
          }
          _item.customerLocalId = _stmt.getLong(_columnIndexOfCustomerLocalId);
          _item.saleLocalId = _stmt.getLong(_columnIndexOfSaleLocalId);
          _item.originalAmount = _stmt.getDouble(_columnIndexOfOriginalAmount);
          _item.paidAmount = _stmt.getDouble(_columnIndexOfPaidAmount);
          _item.remainingAmount = _stmt.getDouble(_columnIndexOfRemainingAmount);
          if (_stmt.isNull(_columnIndexOfDueDateMs)) {
            _item.dueDateMs = null;
          } else {
            _item.dueDateMs = _stmt.getLong(_columnIndexOfDueDateMs);
          }
          if (_stmt.isNull(_columnIndexOfStatus)) {
            _item.status = null;
          } else {
            _item.status = _stmt.getText(_columnIndexOfStatus);
          }
          _item.createdAtMs = _stmt.getLong(_columnIndexOfCreatedAtMs);
          _item.updatedAtMs = _stmt.getLong(_columnIndexOfUpdatedAtMs);
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfSynced));
          _item.synced = _tmp != 0;
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public ReceivableEntity getById(final long localId) {
    final String _sql = "SELECT * FROM receivables WHERE local_id = ? LIMIT 1";
    return DBUtil.performBlocking(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, localId);
        final int _columnIndexOfLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "local_id");
        final int _columnIndexOfOwnerEmail = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "owner_email");
        final int _columnIndexOfCustomerLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "customer_local_id");
        final int _columnIndexOfSaleLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "sale_local_id");
        final int _columnIndexOfOriginalAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "original_amount");
        final int _columnIndexOfPaidAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "paid_amount");
        final int _columnIndexOfRemainingAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "remaining_amount");
        final int _columnIndexOfDueDateMs = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "due_date_ms");
        final int _columnIndexOfStatus = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "status");
        final int _columnIndexOfCreatedAtMs = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "created_at_ms");
        final int _columnIndexOfUpdatedAtMs = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "updated_at_ms");
        final int _columnIndexOfSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "synced");
        final ReceivableEntity _result;
        if (_stmt.step()) {
          _result = new ReceivableEntity();
          _result.localId = _stmt.getLong(_columnIndexOfLocalId);
          if (_stmt.isNull(_columnIndexOfOwnerEmail)) {
            _result.ownerEmail = null;
          } else {
            _result.ownerEmail = _stmt.getText(_columnIndexOfOwnerEmail);
          }
          _result.customerLocalId = _stmt.getLong(_columnIndexOfCustomerLocalId);
          _result.saleLocalId = _stmt.getLong(_columnIndexOfSaleLocalId);
          _result.originalAmount = _stmt.getDouble(_columnIndexOfOriginalAmount);
          _result.paidAmount = _stmt.getDouble(_columnIndexOfPaidAmount);
          _result.remainingAmount = _stmt.getDouble(_columnIndexOfRemainingAmount);
          if (_stmt.isNull(_columnIndexOfDueDateMs)) {
            _result.dueDateMs = null;
          } else {
            _result.dueDateMs = _stmt.getLong(_columnIndexOfDueDateMs);
          }
          if (_stmt.isNull(_columnIndexOfStatus)) {
            _result.status = null;
          } else {
            _result.status = _stmt.getText(_columnIndexOfStatus);
          }
          _result.createdAtMs = _stmt.getLong(_columnIndexOfCreatedAtMs);
          _result.updatedAtMs = _stmt.getLong(_columnIndexOfUpdatedAtMs);
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfSynced));
          _result.synced = _tmp != 0;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
