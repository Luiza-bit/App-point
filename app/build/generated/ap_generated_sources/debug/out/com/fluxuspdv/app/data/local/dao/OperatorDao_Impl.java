package com.fluxuspdv.app.data.local.dao;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import com.fluxuspdv.app.data.local.entity.OperatorEntity;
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
public final class OperatorDao_Impl implements OperatorDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<OperatorEntity> __insertAdapterOfOperatorEntity;

  private final EntityDeleteOrUpdateAdapter<OperatorEntity> __updateAdapterOfOperatorEntity;

  public OperatorDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfOperatorEntity = new EntityInsertAdapter<OperatorEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `operator_users` (`local_id`,`owner_email`,`full_name`,`username`,`role`,`recovery_email`,`password_hash`,`is_active`,`can_sell`,`can_manage_products`,`can_receive_payments`,`can_view_reports`,`can_cancel_sales`,`updated_at_ms`,`synced`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, final OperatorEntity entity) {
        statement.bindLong(1, entity.localId);
        if (entity.ownerEmail == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.ownerEmail);
        }
        if (entity.fullName == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.fullName);
        }
        if (entity.username == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.username);
        }
        if (entity.role == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.role);
        }
        if (entity.recoveryEmail == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, entity.recoveryEmail);
        }
        if (entity.passwordHash == null) {
          statement.bindNull(7);
        } else {
          statement.bindText(7, entity.passwordHash);
        }
        final int _tmp = entity.isActive ? 1 : 0;
        statement.bindLong(8, _tmp);
        final int _tmp_1 = entity.canSell ? 1 : 0;
        statement.bindLong(9, _tmp_1);
        final int _tmp_2 = entity.canManageProducts ? 1 : 0;
        statement.bindLong(10, _tmp_2);
        final int _tmp_3 = entity.canReceivePayments ? 1 : 0;
        statement.bindLong(11, _tmp_3);
        final int _tmp_4 = entity.canViewReports ? 1 : 0;
        statement.bindLong(12, _tmp_4);
        final int _tmp_5 = entity.canCancelSales ? 1 : 0;
        statement.bindLong(13, _tmp_5);
        statement.bindLong(14, entity.updatedAtMs);
        final int _tmp_6 = entity.synced ? 1 : 0;
        statement.bindLong(15, _tmp_6);
      }
    };
    this.__updateAdapterOfOperatorEntity = new EntityDeleteOrUpdateAdapter<OperatorEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `operator_users` SET `local_id` = ?,`owner_email` = ?,`full_name` = ?,`username` = ?,`role` = ?,`recovery_email` = ?,`password_hash` = ?,`is_active` = ?,`can_sell` = ?,`can_manage_products` = ?,`can_receive_payments` = ?,`can_view_reports` = ?,`can_cancel_sales` = ?,`updated_at_ms` = ?,`synced` = ? WHERE `local_id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, final OperatorEntity entity) {
        statement.bindLong(1, entity.localId);
        if (entity.ownerEmail == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.ownerEmail);
        }
        if (entity.fullName == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.fullName);
        }
        if (entity.username == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.username);
        }
        if (entity.role == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.role);
        }
        if (entity.recoveryEmail == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, entity.recoveryEmail);
        }
        if (entity.passwordHash == null) {
          statement.bindNull(7);
        } else {
          statement.bindText(7, entity.passwordHash);
        }
        final int _tmp = entity.isActive ? 1 : 0;
        statement.bindLong(8, _tmp);
        final int _tmp_1 = entity.canSell ? 1 : 0;
        statement.bindLong(9, _tmp_1);
        final int _tmp_2 = entity.canManageProducts ? 1 : 0;
        statement.bindLong(10, _tmp_2);
        final int _tmp_3 = entity.canReceivePayments ? 1 : 0;
        statement.bindLong(11, _tmp_3);
        final int _tmp_4 = entity.canViewReports ? 1 : 0;
        statement.bindLong(12, _tmp_4);
        final int _tmp_5 = entity.canCancelSales ? 1 : 0;
        statement.bindLong(13, _tmp_5);
        statement.bindLong(14, entity.updatedAtMs);
        final int _tmp_6 = entity.synced ? 1 : 0;
        statement.bindLong(15, _tmp_6);
        statement.bindLong(16, entity.localId);
      }
    };
  }

  @Override
  public long insert(final OperatorEntity operator) {
    return DBUtil.performBlocking(__db, false, true, (_connection) -> {
      return __insertAdapterOfOperatorEntity.insertAndReturnId(_connection, operator);
    });
  }

  @Override
  public void insertAll(final List<OperatorEntity> operators) {
    DBUtil.performBlocking(__db, false, true, (_connection) -> {
      __insertAdapterOfOperatorEntity.insert(_connection, operators);
      return null;
    });
  }

  @Override
  public void update(final OperatorEntity operator) {
    DBUtil.performBlocking(__db, false, true, (_connection) -> {
      __updateAdapterOfOperatorEntity.handle(_connection, operator);
      return null;
    });
  }

  @Override
  public List<OperatorEntity> getActiveByOwner(final String ownerEmail) {
    final String _sql = "SELECT * FROM operator_users WHERE owner_email = ? AND is_active = 1 ORDER BY full_name ASC";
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
        final int _columnIndexOfFullName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "full_name");
        final int _columnIndexOfUsername = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "username");
        final int _columnIndexOfRole = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "role");
        final int _columnIndexOfRecoveryEmail = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "recovery_email");
        final int _columnIndexOfPasswordHash = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "password_hash");
        final int _columnIndexOfIsActive = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "is_active");
        final int _columnIndexOfCanSell = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "can_sell");
        final int _columnIndexOfCanManageProducts = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "can_manage_products");
        final int _columnIndexOfCanReceivePayments = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "can_receive_payments");
        final int _columnIndexOfCanViewReports = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "can_view_reports");
        final int _columnIndexOfCanCancelSales = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "can_cancel_sales");
        final int _columnIndexOfUpdatedAtMs = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "updated_at_ms");
        final int _columnIndexOfSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "synced");
        final List<OperatorEntity> _result = new ArrayList<OperatorEntity>();
        while (_stmt.step()) {
          final OperatorEntity _item;
          _item = new OperatorEntity();
          _item.localId = _stmt.getLong(_columnIndexOfLocalId);
          if (_stmt.isNull(_columnIndexOfOwnerEmail)) {
            _item.ownerEmail = null;
          } else {
            _item.ownerEmail = _stmt.getText(_columnIndexOfOwnerEmail);
          }
          if (_stmt.isNull(_columnIndexOfFullName)) {
            _item.fullName = null;
          } else {
            _item.fullName = _stmt.getText(_columnIndexOfFullName);
          }
          if (_stmt.isNull(_columnIndexOfUsername)) {
            _item.username = null;
          } else {
            _item.username = _stmt.getText(_columnIndexOfUsername);
          }
          if (_stmt.isNull(_columnIndexOfRole)) {
            _item.role = null;
          } else {
            _item.role = _stmt.getText(_columnIndexOfRole);
          }
          if (_stmt.isNull(_columnIndexOfRecoveryEmail)) {
            _item.recoveryEmail = null;
          } else {
            _item.recoveryEmail = _stmt.getText(_columnIndexOfRecoveryEmail);
          }
          if (_stmt.isNull(_columnIndexOfPasswordHash)) {
            _item.passwordHash = null;
          } else {
            _item.passwordHash = _stmt.getText(_columnIndexOfPasswordHash);
          }
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfIsActive));
          _item.isActive = _tmp != 0;
          final int _tmp_1;
          _tmp_1 = (int) (_stmt.getLong(_columnIndexOfCanSell));
          _item.canSell = _tmp_1 != 0;
          final int _tmp_2;
          _tmp_2 = (int) (_stmt.getLong(_columnIndexOfCanManageProducts));
          _item.canManageProducts = _tmp_2 != 0;
          final int _tmp_3;
          _tmp_3 = (int) (_stmt.getLong(_columnIndexOfCanReceivePayments));
          _item.canReceivePayments = _tmp_3 != 0;
          final int _tmp_4;
          _tmp_4 = (int) (_stmt.getLong(_columnIndexOfCanViewReports));
          _item.canViewReports = _tmp_4 != 0;
          final int _tmp_5;
          _tmp_5 = (int) (_stmt.getLong(_columnIndexOfCanCancelSales));
          _item.canCancelSales = _tmp_5 != 0;
          _item.updatedAtMs = _stmt.getLong(_columnIndexOfUpdatedAtMs);
          final int _tmp_6;
          _tmp_6 = (int) (_stmt.getLong(_columnIndexOfSynced));
          _item.synced = _tmp_6 != 0;
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public OperatorEntity getById(final long localId) {
    final String _sql = "SELECT * FROM operator_users WHERE local_id = ?";
    return DBUtil.performBlocking(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, localId);
        final int _columnIndexOfLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "local_id");
        final int _columnIndexOfOwnerEmail = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "owner_email");
        final int _columnIndexOfFullName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "full_name");
        final int _columnIndexOfUsername = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "username");
        final int _columnIndexOfRole = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "role");
        final int _columnIndexOfRecoveryEmail = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "recovery_email");
        final int _columnIndexOfPasswordHash = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "password_hash");
        final int _columnIndexOfIsActive = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "is_active");
        final int _columnIndexOfCanSell = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "can_sell");
        final int _columnIndexOfCanManageProducts = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "can_manage_products");
        final int _columnIndexOfCanReceivePayments = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "can_receive_payments");
        final int _columnIndexOfCanViewReports = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "can_view_reports");
        final int _columnIndexOfCanCancelSales = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "can_cancel_sales");
        final int _columnIndexOfUpdatedAtMs = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "updated_at_ms");
        final int _columnIndexOfSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "synced");
        final OperatorEntity _result;
        if (_stmt.step()) {
          _result = new OperatorEntity();
          _result.localId = _stmt.getLong(_columnIndexOfLocalId);
          if (_stmt.isNull(_columnIndexOfOwnerEmail)) {
            _result.ownerEmail = null;
          } else {
            _result.ownerEmail = _stmt.getText(_columnIndexOfOwnerEmail);
          }
          if (_stmt.isNull(_columnIndexOfFullName)) {
            _result.fullName = null;
          } else {
            _result.fullName = _stmt.getText(_columnIndexOfFullName);
          }
          if (_stmt.isNull(_columnIndexOfUsername)) {
            _result.username = null;
          } else {
            _result.username = _stmt.getText(_columnIndexOfUsername);
          }
          if (_stmt.isNull(_columnIndexOfRole)) {
            _result.role = null;
          } else {
            _result.role = _stmt.getText(_columnIndexOfRole);
          }
          if (_stmt.isNull(_columnIndexOfRecoveryEmail)) {
            _result.recoveryEmail = null;
          } else {
            _result.recoveryEmail = _stmt.getText(_columnIndexOfRecoveryEmail);
          }
          if (_stmt.isNull(_columnIndexOfPasswordHash)) {
            _result.passwordHash = null;
          } else {
            _result.passwordHash = _stmt.getText(_columnIndexOfPasswordHash);
          }
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfIsActive));
          _result.isActive = _tmp != 0;
          final int _tmp_1;
          _tmp_1 = (int) (_stmt.getLong(_columnIndexOfCanSell));
          _result.canSell = _tmp_1 != 0;
          final int _tmp_2;
          _tmp_2 = (int) (_stmt.getLong(_columnIndexOfCanManageProducts));
          _result.canManageProducts = _tmp_2 != 0;
          final int _tmp_3;
          _tmp_3 = (int) (_stmt.getLong(_columnIndexOfCanReceivePayments));
          _result.canReceivePayments = _tmp_3 != 0;
          final int _tmp_4;
          _tmp_4 = (int) (_stmt.getLong(_columnIndexOfCanViewReports));
          _result.canViewReports = _tmp_4 != 0;
          final int _tmp_5;
          _tmp_5 = (int) (_stmt.getLong(_columnIndexOfCanCancelSales));
          _result.canCancelSales = _tmp_5 != 0;
          _result.updatedAtMs = _stmt.getLong(_columnIndexOfUpdatedAtMs);
          final int _tmp_6;
          _tmp_6 = (int) (_stmt.getLong(_columnIndexOfSynced));
          _result.synced = _tmp_6 != 0;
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
  public OperatorEntity getByUsername(final String ownerEmail, final String username) {
    final String _sql = "SELECT * FROM operator_users WHERE owner_email = ? AND username = ? AND is_active = 1 LIMIT 1";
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
        if (username == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, username);
        }
        final int _columnIndexOfLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "local_id");
        final int _columnIndexOfOwnerEmail = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "owner_email");
        final int _columnIndexOfFullName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "full_name");
        final int _columnIndexOfUsername = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "username");
        final int _columnIndexOfRole = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "role");
        final int _columnIndexOfRecoveryEmail = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "recovery_email");
        final int _columnIndexOfPasswordHash = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "password_hash");
        final int _columnIndexOfIsActive = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "is_active");
        final int _columnIndexOfCanSell = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "can_sell");
        final int _columnIndexOfCanManageProducts = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "can_manage_products");
        final int _columnIndexOfCanReceivePayments = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "can_receive_payments");
        final int _columnIndexOfCanViewReports = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "can_view_reports");
        final int _columnIndexOfCanCancelSales = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "can_cancel_sales");
        final int _columnIndexOfUpdatedAtMs = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "updated_at_ms");
        final int _columnIndexOfSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "synced");
        final OperatorEntity _result;
        if (_stmt.step()) {
          _result = new OperatorEntity();
          _result.localId = _stmt.getLong(_columnIndexOfLocalId);
          if (_stmt.isNull(_columnIndexOfOwnerEmail)) {
            _result.ownerEmail = null;
          } else {
            _result.ownerEmail = _stmt.getText(_columnIndexOfOwnerEmail);
          }
          if (_stmt.isNull(_columnIndexOfFullName)) {
            _result.fullName = null;
          } else {
            _result.fullName = _stmt.getText(_columnIndexOfFullName);
          }
          if (_stmt.isNull(_columnIndexOfUsername)) {
            _result.username = null;
          } else {
            _result.username = _stmt.getText(_columnIndexOfUsername);
          }
          if (_stmt.isNull(_columnIndexOfRole)) {
            _result.role = null;
          } else {
            _result.role = _stmt.getText(_columnIndexOfRole);
          }
          if (_stmt.isNull(_columnIndexOfRecoveryEmail)) {
            _result.recoveryEmail = null;
          } else {
            _result.recoveryEmail = _stmt.getText(_columnIndexOfRecoveryEmail);
          }
          if (_stmt.isNull(_columnIndexOfPasswordHash)) {
            _result.passwordHash = null;
          } else {
            _result.passwordHash = _stmt.getText(_columnIndexOfPasswordHash);
          }
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfIsActive));
          _result.isActive = _tmp != 0;
          final int _tmp_1;
          _tmp_1 = (int) (_stmt.getLong(_columnIndexOfCanSell));
          _result.canSell = _tmp_1 != 0;
          final int _tmp_2;
          _tmp_2 = (int) (_stmt.getLong(_columnIndexOfCanManageProducts));
          _result.canManageProducts = _tmp_2 != 0;
          final int _tmp_3;
          _tmp_3 = (int) (_stmt.getLong(_columnIndexOfCanReceivePayments));
          _result.canReceivePayments = _tmp_3 != 0;
          final int _tmp_4;
          _tmp_4 = (int) (_stmt.getLong(_columnIndexOfCanViewReports));
          _result.canViewReports = _tmp_4 != 0;
          final int _tmp_5;
          _tmp_5 = (int) (_stmt.getLong(_columnIndexOfCanCancelSales));
          _result.canCancelSales = _tmp_5 != 0;
          _result.updatedAtMs = _stmt.getLong(_columnIndexOfUpdatedAtMs);
          final int _tmp_6;
          _tmp_6 = (int) (_stmt.getLong(_columnIndexOfSynced));
          _result.synced = _tmp_6 != 0;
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
  public List<OperatorEntity> getUnsynced(final String ownerEmail) {
    final String _sql = "SELECT * FROM operator_users WHERE owner_email = ? AND synced = 0";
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
        final int _columnIndexOfFullName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "full_name");
        final int _columnIndexOfUsername = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "username");
        final int _columnIndexOfRole = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "role");
        final int _columnIndexOfRecoveryEmail = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "recovery_email");
        final int _columnIndexOfPasswordHash = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "password_hash");
        final int _columnIndexOfIsActive = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "is_active");
        final int _columnIndexOfCanSell = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "can_sell");
        final int _columnIndexOfCanManageProducts = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "can_manage_products");
        final int _columnIndexOfCanReceivePayments = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "can_receive_payments");
        final int _columnIndexOfCanViewReports = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "can_view_reports");
        final int _columnIndexOfCanCancelSales = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "can_cancel_sales");
        final int _columnIndexOfUpdatedAtMs = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "updated_at_ms");
        final int _columnIndexOfSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "synced");
        final List<OperatorEntity> _result = new ArrayList<OperatorEntity>();
        while (_stmt.step()) {
          final OperatorEntity _item;
          _item = new OperatorEntity();
          _item.localId = _stmt.getLong(_columnIndexOfLocalId);
          if (_stmt.isNull(_columnIndexOfOwnerEmail)) {
            _item.ownerEmail = null;
          } else {
            _item.ownerEmail = _stmt.getText(_columnIndexOfOwnerEmail);
          }
          if (_stmt.isNull(_columnIndexOfFullName)) {
            _item.fullName = null;
          } else {
            _item.fullName = _stmt.getText(_columnIndexOfFullName);
          }
          if (_stmt.isNull(_columnIndexOfUsername)) {
            _item.username = null;
          } else {
            _item.username = _stmt.getText(_columnIndexOfUsername);
          }
          if (_stmt.isNull(_columnIndexOfRole)) {
            _item.role = null;
          } else {
            _item.role = _stmt.getText(_columnIndexOfRole);
          }
          if (_stmt.isNull(_columnIndexOfRecoveryEmail)) {
            _item.recoveryEmail = null;
          } else {
            _item.recoveryEmail = _stmt.getText(_columnIndexOfRecoveryEmail);
          }
          if (_stmt.isNull(_columnIndexOfPasswordHash)) {
            _item.passwordHash = null;
          } else {
            _item.passwordHash = _stmt.getText(_columnIndexOfPasswordHash);
          }
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfIsActive));
          _item.isActive = _tmp != 0;
          final int _tmp_1;
          _tmp_1 = (int) (_stmt.getLong(_columnIndexOfCanSell));
          _item.canSell = _tmp_1 != 0;
          final int _tmp_2;
          _tmp_2 = (int) (_stmt.getLong(_columnIndexOfCanManageProducts));
          _item.canManageProducts = _tmp_2 != 0;
          final int _tmp_3;
          _tmp_3 = (int) (_stmt.getLong(_columnIndexOfCanReceivePayments));
          _item.canReceivePayments = _tmp_3 != 0;
          final int _tmp_4;
          _tmp_4 = (int) (_stmt.getLong(_columnIndexOfCanViewReports));
          _item.canViewReports = _tmp_4 != 0;
          final int _tmp_5;
          _tmp_5 = (int) (_stmt.getLong(_columnIndexOfCanCancelSales));
          _item.canCancelSales = _tmp_5 != 0;
          _item.updatedAtMs = _stmt.getLong(_columnIndexOfUpdatedAtMs);
          final int _tmp_6;
          _tmp_6 = (int) (_stmt.getLong(_columnIndexOfSynced));
          _item.synced = _tmp_6 != 0;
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
    final String _sql = "UPDATE operator_users SET synced = 1 WHERE local_id = ?";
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
