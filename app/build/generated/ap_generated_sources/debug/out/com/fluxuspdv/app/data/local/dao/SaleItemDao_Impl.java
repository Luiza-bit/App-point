package com.fluxuspdv.app.data.local.dao;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import com.fluxuspdv.app.data.local.entity.SaleItemEntity;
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
public final class SaleItemDao_Impl implements SaleItemDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<SaleItemEntity> __insertAdapterOfSaleItemEntity;

  public SaleItemDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfSaleItemEntity = new EntityInsertAdapter<SaleItemEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `sale_items` (`local_id`,`owner_email`,`sale_local_id`,`product_local_id`,`product_name_snapshot`,`unit_price_snapshot`,`quantity`,`total_price`,`paid_quantity`,`synced`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, final SaleItemEntity entity) {
        statement.bindLong(1, entity.localId);
        if (entity.ownerEmail == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.ownerEmail);
        }
        statement.bindLong(3, entity.saleLocalId);
        statement.bindLong(4, entity.productLocalId);
        if (entity.productNameSnapshot == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.productNameSnapshot);
        }
        statement.bindDouble(6, entity.unitPriceSnapshot);
        statement.bindLong(7, entity.quantity);
        statement.bindDouble(8, entity.totalPrice);
        statement.bindLong(9, entity.paidQuantity);
        final int _tmp = entity.synced ? 1 : 0;
        statement.bindLong(10, _tmp);
      }
    };
  }

  @Override
  public long insert(final SaleItemEntity item) {
    return DBUtil.performBlocking(__db, false, true, (_connection) -> {
      return __insertAdapterOfSaleItemEntity.insertAndReturnId(_connection, item);
    });
  }

  @Override
  public void insertAll(final List<SaleItemEntity> items) {
    DBUtil.performBlocking(__db, false, true, (_connection) -> {
      __insertAdapterOfSaleItemEntity.insert(_connection, items);
      return null;
    });
  }

  @Override
  public List<SaleItemEntity> getBySaleId(final String ownerEmail, final long saleLocalId) {
    final String _sql = "SELECT * FROM sale_items WHERE owner_email = ? AND sale_local_id = ?";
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
        _stmt.bindLong(_argIndex, saleLocalId);
        final int _columnIndexOfLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "local_id");
        final int _columnIndexOfOwnerEmail = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "owner_email");
        final int _columnIndexOfSaleLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "sale_local_id");
        final int _columnIndexOfProductLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "product_local_id");
        final int _columnIndexOfProductNameSnapshot = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "product_name_snapshot");
        final int _columnIndexOfUnitPriceSnapshot = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "unit_price_snapshot");
        final int _columnIndexOfQuantity = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "quantity");
        final int _columnIndexOfTotalPrice = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "total_price");
        final int _columnIndexOfPaidQuantity = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "paid_quantity");
        final int _columnIndexOfSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "synced");
        final List<SaleItemEntity> _result = new ArrayList<SaleItemEntity>();
        while (_stmt.step()) {
          final SaleItemEntity _item;
          _item = new SaleItemEntity();
          _item.localId = _stmt.getLong(_columnIndexOfLocalId);
          if (_stmt.isNull(_columnIndexOfOwnerEmail)) {
            _item.ownerEmail = null;
          } else {
            _item.ownerEmail = _stmt.getText(_columnIndexOfOwnerEmail);
          }
          _item.saleLocalId = _stmt.getLong(_columnIndexOfSaleLocalId);
          _item.productLocalId = _stmt.getLong(_columnIndexOfProductLocalId);
          if (_stmt.isNull(_columnIndexOfProductNameSnapshot)) {
            _item.productNameSnapshot = null;
          } else {
            _item.productNameSnapshot = _stmt.getText(_columnIndexOfProductNameSnapshot);
          }
          _item.unitPriceSnapshot = _stmt.getDouble(_columnIndexOfUnitPriceSnapshot);
          _item.quantity = (int) (_stmt.getLong(_columnIndexOfQuantity));
          _item.totalPrice = _stmt.getDouble(_columnIndexOfTotalPrice);
          _item.paidQuantity = (int) (_stmt.getLong(_columnIndexOfPaidQuantity));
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
  public int countItemsSoldToday(final String ownerEmail, final long startMs) {
    final String _sql = "SELECT COALESCE(SUM(quantity), 0) FROM sale_items si INNER JOIN sales s ON si.sale_local_id = s.local_id AND si.owner_email = s.owner_email WHERE s.owner_email = ? AND s.status != 'CANCELADA' AND s.created_at_ms >= ?";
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
  public List<SaleItemEntity> getUnsynced(final String ownerEmail) {
    final String _sql = "SELECT * FROM sale_items WHERE owner_email = ? AND synced = 0";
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
        final int _columnIndexOfSaleLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "sale_local_id");
        final int _columnIndexOfProductLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "product_local_id");
        final int _columnIndexOfProductNameSnapshot = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "product_name_snapshot");
        final int _columnIndexOfUnitPriceSnapshot = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "unit_price_snapshot");
        final int _columnIndexOfQuantity = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "quantity");
        final int _columnIndexOfTotalPrice = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "total_price");
        final int _columnIndexOfPaidQuantity = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "paid_quantity");
        final int _columnIndexOfSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "synced");
        final List<SaleItemEntity> _result = new ArrayList<SaleItemEntity>();
        while (_stmt.step()) {
          final SaleItemEntity _item;
          _item = new SaleItemEntity();
          _item.localId = _stmt.getLong(_columnIndexOfLocalId);
          if (_stmt.isNull(_columnIndexOfOwnerEmail)) {
            _item.ownerEmail = null;
          } else {
            _item.ownerEmail = _stmt.getText(_columnIndexOfOwnerEmail);
          }
          _item.saleLocalId = _stmt.getLong(_columnIndexOfSaleLocalId);
          _item.productLocalId = _stmt.getLong(_columnIndexOfProductLocalId);
          if (_stmt.isNull(_columnIndexOfProductNameSnapshot)) {
            _item.productNameSnapshot = null;
          } else {
            _item.productNameSnapshot = _stmt.getText(_columnIndexOfProductNameSnapshot);
          }
          _item.unitPriceSnapshot = _stmt.getDouble(_columnIndexOfUnitPriceSnapshot);
          _item.quantity = (int) (_stmt.getLong(_columnIndexOfQuantity));
          _item.totalPrice = _stmt.getDouble(_columnIndexOfTotalPrice);
          _item.paidQuantity = (int) (_stmt.getLong(_columnIndexOfPaidQuantity));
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
  public void updatePaidQuantity(final long localId, final int paidQty) {
    final String _sql = "UPDATE sale_items SET paid_quantity = ?, synced = 0 WHERE local_id = ?";
    DBUtil.performBlocking(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, paidQty);
        _argIndex = 2;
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
    final String _sql = "UPDATE sale_items SET synced = 1 WHERE local_id = ?";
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
