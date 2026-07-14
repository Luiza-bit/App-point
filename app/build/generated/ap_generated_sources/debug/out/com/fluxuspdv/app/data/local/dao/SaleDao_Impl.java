package com.fluxuspdv.app.data.local.dao;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import com.fluxuspdv.app.data.local.entity.SaleEntity;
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
public final class SaleDao_Impl implements SaleDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<SaleEntity> __insertAdapterOfSaleEntity;

  public SaleDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfSaleEntity = new EntityInsertAdapter<SaleEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `sales` (`local_id`,`owner_email`,`user_local_id`,`customer_local_id`,`payment_method`,`subtotal`,`discount`,`total`,`status`,`created_at_ms`,`synced`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, final SaleEntity entity) {
        statement.bindLong(1, entity.localId);
        if (entity.ownerEmail == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.ownerEmail);
        }
        statement.bindLong(3, entity.userLocalId);
        if (entity.customerLocalId == null) {
          statement.bindNull(4);
        } else {
          statement.bindLong(4, entity.customerLocalId);
        }
        if (entity.paymentMethod == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.paymentMethod);
        }
        statement.bindDouble(6, entity.subtotal);
        statement.bindDouble(7, entity.discount);
        statement.bindDouble(8, entity.total);
        if (entity.status == null) {
          statement.bindNull(9);
        } else {
          statement.bindText(9, entity.status);
        }
        statement.bindLong(10, entity.createdAtMs);
        final int _tmp = entity.synced ? 1 : 0;
        statement.bindLong(11, _tmp);
      }
    };
  }

  @Override
  public long insert(final SaleEntity sale) {
    return DBUtil.performBlocking(__db, false, true, (_connection) -> {
      return __insertAdapterOfSaleEntity.insertAndReturnId(_connection, sale);
    });
  }

  @Override
  public void insertAll(final List<SaleEntity> sales) {
    DBUtil.performBlocking(__db, false, true, (_connection) -> {
      __insertAdapterOfSaleEntity.insert(_connection, sales);
      return null;
    });
  }

  @Override
  public List<SaleEntity> getAllByOwner(final String ownerEmail) {
    final String _sql = "SELECT * FROM sales WHERE owner_email = ? ORDER BY created_at_ms DESC";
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
        final int _columnIndexOfUserLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "user_local_id");
        final int _columnIndexOfCustomerLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "customer_local_id");
        final int _columnIndexOfPaymentMethod = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "payment_method");
        final int _columnIndexOfSubtotal = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "subtotal");
        final int _columnIndexOfDiscount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "discount");
        final int _columnIndexOfTotal = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "total");
        final int _columnIndexOfStatus = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "status");
        final int _columnIndexOfCreatedAtMs = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "created_at_ms");
        final int _columnIndexOfSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "synced");
        final List<SaleEntity> _result = new ArrayList<SaleEntity>();
        while (_stmt.step()) {
          final SaleEntity _item;
          _item = new SaleEntity();
          _item.localId = _stmt.getLong(_columnIndexOfLocalId);
          if (_stmt.isNull(_columnIndexOfOwnerEmail)) {
            _item.ownerEmail = null;
          } else {
            _item.ownerEmail = _stmt.getText(_columnIndexOfOwnerEmail);
          }
          _item.userLocalId = _stmt.getLong(_columnIndexOfUserLocalId);
          if (_stmt.isNull(_columnIndexOfCustomerLocalId)) {
            _item.customerLocalId = null;
          } else {
            _item.customerLocalId = _stmt.getLong(_columnIndexOfCustomerLocalId);
          }
          if (_stmt.isNull(_columnIndexOfPaymentMethod)) {
            _item.paymentMethod = null;
          } else {
            _item.paymentMethod = _stmt.getText(_columnIndexOfPaymentMethod);
          }
          _item.subtotal = _stmt.getDouble(_columnIndexOfSubtotal);
          _item.discount = _stmt.getDouble(_columnIndexOfDiscount);
          _item.total = _stmt.getDouble(_columnIndexOfTotal);
          if (_stmt.isNull(_columnIndexOfStatus)) {
            _item.status = null;
          } else {
            _item.status = _stmt.getText(_columnIndexOfStatus);
          }
          _item.createdAtMs = _stmt.getLong(_columnIndexOfCreatedAtMs);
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
  public List<SaleEntity> getByOwnerSince(final String ownerEmail, final long startMs) {
    final String _sql = "SELECT * FROM sales WHERE owner_email = ? AND created_at_ms >= ? ORDER BY created_at_ms DESC";
    return DBUtil.performBlocking(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (ownerEmail == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, ownerEmail);
        }
        _argIndex = 2;
        _stmt.bindLong(_argIndex, startMs);
        final int _columnIndexOfLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "local_id");
        final int _columnIndexOfOwnerEmail = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "owner_email");
        final int _columnIndexOfUserLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "user_local_id");
        final int _columnIndexOfCustomerLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "customer_local_id");
        final int _columnIndexOfPaymentMethod = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "payment_method");
        final int _columnIndexOfSubtotal = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "subtotal");
        final int _columnIndexOfDiscount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "discount");
        final int _columnIndexOfTotal = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "total");
        final int _columnIndexOfStatus = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "status");
        final int _columnIndexOfCreatedAtMs = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "created_at_ms");
        final int _columnIndexOfSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "synced");
        final List<SaleEntity> _result = new ArrayList<SaleEntity>();
        while (_stmt.step()) {
          final SaleEntity _item;
          _item = new SaleEntity();
          _item.localId = _stmt.getLong(_columnIndexOfLocalId);
          if (_stmt.isNull(_columnIndexOfOwnerEmail)) {
            _item.ownerEmail = null;
          } else {
            _item.ownerEmail = _stmt.getText(_columnIndexOfOwnerEmail);
          }
          _item.userLocalId = _stmt.getLong(_columnIndexOfUserLocalId);
          if (_stmt.isNull(_columnIndexOfCustomerLocalId)) {
            _item.customerLocalId = null;
          } else {
            _item.customerLocalId = _stmt.getLong(_columnIndexOfCustomerLocalId);
          }
          if (_stmt.isNull(_columnIndexOfPaymentMethod)) {
            _item.paymentMethod = null;
          } else {
            _item.paymentMethod = _stmt.getText(_columnIndexOfPaymentMethod);
          }
          _item.subtotal = _stmt.getDouble(_columnIndexOfSubtotal);
          _item.discount = _stmt.getDouble(_columnIndexOfDiscount);
          _item.total = _stmt.getDouble(_columnIndexOfTotal);
          if (_stmt.isNull(_columnIndexOfStatus)) {
            _item.status = null;
          } else {
            _item.status = _stmt.getText(_columnIndexOfStatus);
          }
          _item.createdAtMs = _stmt.getLong(_columnIndexOfCreatedAtMs);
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
  public SaleEntity getById(final long localId) {
    final String _sql = "SELECT * FROM sales WHERE local_id = ?";
    return DBUtil.performBlocking(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, localId);
        final int _columnIndexOfLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "local_id");
        final int _columnIndexOfOwnerEmail = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "owner_email");
        final int _columnIndexOfUserLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "user_local_id");
        final int _columnIndexOfCustomerLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "customer_local_id");
        final int _columnIndexOfPaymentMethod = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "payment_method");
        final int _columnIndexOfSubtotal = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "subtotal");
        final int _columnIndexOfDiscount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "discount");
        final int _columnIndexOfTotal = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "total");
        final int _columnIndexOfStatus = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "status");
        final int _columnIndexOfCreatedAtMs = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "created_at_ms");
        final int _columnIndexOfSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "synced");
        final SaleEntity _result;
        if (_stmt.step()) {
          _result = new SaleEntity();
          _result.localId = _stmt.getLong(_columnIndexOfLocalId);
          if (_stmt.isNull(_columnIndexOfOwnerEmail)) {
            _result.ownerEmail = null;
          } else {
            _result.ownerEmail = _stmt.getText(_columnIndexOfOwnerEmail);
          }
          _result.userLocalId = _stmt.getLong(_columnIndexOfUserLocalId);
          if (_stmt.isNull(_columnIndexOfCustomerLocalId)) {
            _result.customerLocalId = null;
          } else {
            _result.customerLocalId = _stmt.getLong(_columnIndexOfCustomerLocalId);
          }
          if (_stmt.isNull(_columnIndexOfPaymentMethod)) {
            _result.paymentMethod = null;
          } else {
            _result.paymentMethod = _stmt.getText(_columnIndexOfPaymentMethod);
          }
          _result.subtotal = _stmt.getDouble(_columnIndexOfSubtotal);
          _result.discount = _stmt.getDouble(_columnIndexOfDiscount);
          _result.total = _stmt.getDouble(_columnIndexOfTotal);
          if (_stmt.isNull(_columnIndexOfStatus)) {
            _result.status = null;
          } else {
            _result.status = _stmt.getText(_columnIndexOfStatus);
          }
          _result.createdAtMs = _stmt.getLong(_columnIndexOfCreatedAtMs);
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

  @Override
  public int countSalesToday(final String ownerEmail, final long startMs) {
    final String _sql = "SELECT COUNT(*) FROM sales WHERE owner_email = ? AND status != 'CANCELADA' AND created_at_ms >= ?";
    return DBUtil.performBlocking(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (ownerEmail == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, ownerEmail);
        }
        _argIndex = 2;
        _stmt.bindLong(_argIndex, startMs);
        final int _result;
        if (_stmt.step()) {
          _result = (int) (_stmt.getLong(0));
        } else {
          _result = 0;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public double sumTotalToday(final String ownerEmail, final long startMs) {
    final String _sql = "SELECT COALESCE(SUM(total), 0) FROM sales WHERE owner_email = ? AND status != 'CANCELADA' AND created_at_ms >= ?";
    return DBUtil.performBlocking(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (ownerEmail == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, ownerEmail);
        }
        _argIndex = 2;
        _stmt.bindLong(_argIndex, startMs);
        final double _result;
        if (_stmt.step()) {
          _result = _stmt.getDouble(0);
        } else {
          _result = 0.0;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public double sumByPaymentMethod(final String ownerEmail, final String method,
      final long startMs) {
    final String _sql = "SELECT COALESCE(SUM(total), 0) FROM sales WHERE owner_email = ? AND status != 'CANCELADA' AND payment_method = ? AND created_at_ms >= ?";
    return DBUtil.performBlocking(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (ownerEmail == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, ownerEmail);
        }
        _argIndex = 2;
        if (method == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, method);
        }
        _argIndex = 3;
        _stmt.bindLong(_argIndex, startMs);
        final double _result;
        if (_stmt.step()) {
          _result = _stmt.getDouble(0);
        } else {
          _result = 0.0;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public List<SaleEntity> getUnsynced(final String ownerEmail) {
    final String _sql = "SELECT * FROM sales WHERE owner_email = ? AND synced = 0";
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
        final int _columnIndexOfUserLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "user_local_id");
        final int _columnIndexOfCustomerLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "customer_local_id");
        final int _columnIndexOfPaymentMethod = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "payment_method");
        final int _columnIndexOfSubtotal = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "subtotal");
        final int _columnIndexOfDiscount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "discount");
        final int _columnIndexOfTotal = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "total");
        final int _columnIndexOfStatus = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "status");
        final int _columnIndexOfCreatedAtMs = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "created_at_ms");
        final int _columnIndexOfSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "synced");
        final List<SaleEntity> _result = new ArrayList<SaleEntity>();
        while (_stmt.step()) {
          final SaleEntity _item;
          _item = new SaleEntity();
          _item.localId = _stmt.getLong(_columnIndexOfLocalId);
          if (_stmt.isNull(_columnIndexOfOwnerEmail)) {
            _item.ownerEmail = null;
          } else {
            _item.ownerEmail = _stmt.getText(_columnIndexOfOwnerEmail);
          }
          _item.userLocalId = _stmt.getLong(_columnIndexOfUserLocalId);
          if (_stmt.isNull(_columnIndexOfCustomerLocalId)) {
            _item.customerLocalId = null;
          } else {
            _item.customerLocalId = _stmt.getLong(_columnIndexOfCustomerLocalId);
          }
          if (_stmt.isNull(_columnIndexOfPaymentMethod)) {
            _item.paymentMethod = null;
          } else {
            _item.paymentMethod = _stmt.getText(_columnIndexOfPaymentMethod);
          }
          _item.subtotal = _stmt.getDouble(_columnIndexOfSubtotal);
          _item.discount = _stmt.getDouble(_columnIndexOfDiscount);
          _item.total = _stmt.getDouble(_columnIndexOfTotal);
          if (_stmt.isNull(_columnIndexOfStatus)) {
            _item.status = null;
          } else {
            _item.status = _stmt.getText(_columnIndexOfStatus);
          }
          _item.createdAtMs = _stmt.getLong(_columnIndexOfCreatedAtMs);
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
  public void cancel(final long localId) {
    final String _sql = "UPDATE sales SET status = 'CANCELADA' WHERE local_id = ?";
    DBUtil.performBlocking(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, localId);
        _stmt.step();
        return null;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public void markSynced(final long localId) {
    final String _sql = "UPDATE sales SET synced = 1 WHERE local_id = ?";
    DBUtil.performBlocking(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, localId);
        _stmt.step();
        return null;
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
