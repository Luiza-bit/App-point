package com.fluxuspdv.app.data.local.dao;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import com.fluxuspdv.app.data.local.entity.CustomerEntity;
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
public final class CustomerDao_Impl implements CustomerDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<CustomerEntity> __insertAdapterOfCustomerEntity;

  private final EntityDeleteOrUpdateAdapter<CustomerEntity> __updateAdapterOfCustomerEntity;

  public CustomerDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfCustomerEntity = new EntityInsertAdapter<CustomerEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `customers` (`local_id`,`owner_email`,`name`,`phone`,`is_active`,`created_at_ms`,`synced`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, final CustomerEntity entity) {
        statement.bindLong(1, entity.localId);
        if (entity.ownerEmail == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.ownerEmail);
        }
        if (entity.name == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.name);
        }
        if (entity.phone == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.phone);
        }
        final int _tmp = entity.isActive ? 1 : 0;
        statement.bindLong(5, _tmp);
        statement.bindLong(6, entity.createdAtMs);
        final int _tmp_1 = entity.synced ? 1 : 0;
        statement.bindLong(7, _tmp_1);
      }
    };
    this.__updateAdapterOfCustomerEntity = new EntityDeleteOrUpdateAdapter<CustomerEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `customers` SET `local_id` = ?,`owner_email` = ?,`name` = ?,`phone` = ?,`is_active` = ?,`created_at_ms` = ?,`synced` = ? WHERE `local_id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, final CustomerEntity entity) {
        statement.bindLong(1, entity.localId);
        if (entity.ownerEmail == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.ownerEmail);
        }
        if (entity.name == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.name);
        }
        if (entity.phone == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.phone);
        }
        final int _tmp = entity.isActive ? 1 : 0;
        statement.bindLong(5, _tmp);
        statement.bindLong(6, entity.createdAtMs);
        final int _tmp_1 = entity.synced ? 1 : 0;
        statement.bindLong(7, _tmp_1);
        statement.bindLong(8, entity.localId);
      }
    };
  }

  @Override
  public long insert(final CustomerEntity customer) {
    return DBUtil.performBlocking(__db, false, true, (_connection) -> {
      return __insertAdapterOfCustomerEntity.insertAndReturnId(_connection, customer);
    });
  }

  @Override
  public void insertAll(final List<CustomerEntity> customers) {
    DBUtil.performBlocking(__db, false, true, (_connection) -> {
      __insertAdapterOfCustomerEntity.insert(_connection, customers);
      return null;
    });
  }

  @Override
  public void update(final CustomerEntity customer) {
    DBUtil.performBlocking(__db, false, true, (_connection) -> {
      __updateAdapterOfCustomerEntity.handle(_connection, customer);
      return null;
    });
  }

  @Override
  public List<CustomerEntity> getActiveByOwner(final String ownerEmail) {
    final String _sql = "SELECT * FROM customers WHERE owner_email = ? AND is_active = 1 ORDER BY name ASC";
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
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfPhone = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "phone");
        final int _columnIndexOfIsActive = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "is_active");
        final int _columnIndexOfCreatedAtMs = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "created_at_ms");
        final int _columnIndexOfSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "synced");
        final List<CustomerEntity> _result = new ArrayList<CustomerEntity>();
        while (_stmt.step()) {
          final CustomerEntity _item;
          _item = new CustomerEntity();
          _item.localId = _stmt.getLong(_columnIndexOfLocalId);
          if (_stmt.isNull(_columnIndexOfOwnerEmail)) {
            _item.ownerEmail = null;
          } else {
            _item.ownerEmail = _stmt.getText(_columnIndexOfOwnerEmail);
          }
          if (_stmt.isNull(_columnIndexOfName)) {
            _item.name = null;
          } else {
            _item.name = _stmt.getText(_columnIndexOfName);
          }
          if (_stmt.isNull(_columnIndexOfPhone)) {
            _item.phone = null;
          } else {
            _item.phone = _stmt.getText(_columnIndexOfPhone);
          }
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfIsActive));
          _item.isActive = _tmp != 0;
          _item.createdAtMs = _stmt.getLong(_columnIndexOfCreatedAtMs);
          final int _tmp_1;
          _tmp_1 = (int) (_stmt.getLong(_columnIndexOfSynced));
          _item.synced = _tmp_1 != 0;
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public CustomerEntity getById(final long localId) {
    final String _sql = "SELECT * FROM customers WHERE local_id = ?";
    return DBUtil.performBlocking(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, localId);
        final int _columnIndexOfLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "local_id");
        final int _columnIndexOfOwnerEmail = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "owner_email");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfPhone = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "phone");
        final int _columnIndexOfIsActive = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "is_active");
        final int _columnIndexOfCreatedAtMs = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "created_at_ms");
        final int _columnIndexOfSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "synced");
        final CustomerEntity _result;
        if (_stmt.step()) {
          _result = new CustomerEntity();
          _result.localId = _stmt.getLong(_columnIndexOfLocalId);
          if (_stmt.isNull(_columnIndexOfOwnerEmail)) {
            _result.ownerEmail = null;
          } else {
            _result.ownerEmail = _stmt.getText(_columnIndexOfOwnerEmail);
          }
          if (_stmt.isNull(_columnIndexOfName)) {
            _result.name = null;
          } else {
            _result.name = _stmt.getText(_columnIndexOfName);
          }
          if (_stmt.isNull(_columnIndexOfPhone)) {
            _result.phone = null;
          } else {
            _result.phone = _stmt.getText(_columnIndexOfPhone);
          }
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfIsActive));
          _result.isActive = _tmp != 0;
          _result.createdAtMs = _stmt.getLong(_columnIndexOfCreatedAtMs);
          final int _tmp_1;
          _tmp_1 = (int) (_stmt.getLong(_columnIndexOfSynced));
          _result.synced = _tmp_1 != 0;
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
  public List<CustomerEntity> getUnsynced(final String ownerEmail) {
    final String _sql = "SELECT * FROM customers WHERE owner_email = ? AND synced = 0";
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
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfPhone = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "phone");
        final int _columnIndexOfIsActive = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "is_active");
        final int _columnIndexOfCreatedAtMs = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "created_at_ms");
        final int _columnIndexOfSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "synced");
        final List<CustomerEntity> _result = new ArrayList<CustomerEntity>();
        while (_stmt.step()) {
          final CustomerEntity _item;
          _item = new CustomerEntity();
          _item.localId = _stmt.getLong(_columnIndexOfLocalId);
          if (_stmt.isNull(_columnIndexOfOwnerEmail)) {
            _item.ownerEmail = null;
          } else {
            _item.ownerEmail = _stmt.getText(_columnIndexOfOwnerEmail);
          }
          if (_stmt.isNull(_columnIndexOfName)) {
            _item.name = null;
          } else {
            _item.name = _stmt.getText(_columnIndexOfName);
          }
          if (_stmt.isNull(_columnIndexOfPhone)) {
            _item.phone = null;
          } else {
            _item.phone = _stmt.getText(_columnIndexOfPhone);
          }
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfIsActive));
          _item.isActive = _tmp != 0;
          _item.createdAtMs = _stmt.getLong(_columnIndexOfCreatedAtMs);
          final int _tmp_1;
          _tmp_1 = (int) (_stmt.getLong(_columnIndexOfSynced));
          _item.synced = _tmp_1 != 0;
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public void markSynced(final long localId) {
    final String _sql = "UPDATE customers SET synced = 1 WHERE local_id = ?";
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
