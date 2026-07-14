package com.fluxuspdv.app.data.local.dao;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import com.fluxuspdv.app.data.local.entity.ProductEntity;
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
public final class ProductDao_Impl implements ProductDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<ProductEntity> __insertAdapterOfProductEntity;

  private final EntityDeleteOrUpdateAdapter<ProductEntity> __updateAdapterOfProductEntity;

  public ProductDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfProductEntity = new EntityInsertAdapter<ProductEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `products` (`local_id`,`owner_email`,`name`,`price`,`category_local_id`,`photo_url`,`is_active`,`created_at_ms`,`updated_at_ms`,`synced`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, final ProductEntity entity) {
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
        statement.bindDouble(4, entity.price);
        statement.bindLong(5, entity.categoryLocalId);
        if (entity.photoUrl == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, entity.photoUrl);
        }
        final int _tmp = entity.isActive ? 1 : 0;
        statement.bindLong(7, _tmp);
        statement.bindLong(8, entity.createdAtMs);
        statement.bindLong(9, entity.updatedAtMs);
        final int _tmp_1 = entity.synced ? 1 : 0;
        statement.bindLong(10, _tmp_1);
      }
    };
    this.__updateAdapterOfProductEntity = new EntityDeleteOrUpdateAdapter<ProductEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `products` SET `local_id` = ?,`owner_email` = ?,`name` = ?,`price` = ?,`category_local_id` = ?,`photo_url` = ?,`is_active` = ?,`created_at_ms` = ?,`updated_at_ms` = ?,`synced` = ? WHERE `local_id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, final ProductEntity entity) {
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
        statement.bindDouble(4, entity.price);
        statement.bindLong(5, entity.categoryLocalId);
        if (entity.photoUrl == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, entity.photoUrl);
        }
        final int _tmp = entity.isActive ? 1 : 0;
        statement.bindLong(7, _tmp);
        statement.bindLong(8, entity.createdAtMs);
        statement.bindLong(9, entity.updatedAtMs);
        final int _tmp_1 = entity.synced ? 1 : 0;
        statement.bindLong(10, _tmp_1);
        statement.bindLong(11, entity.localId);
      }
    };
  }

  @Override
  public long insert(final ProductEntity product) {
    return DBUtil.performBlocking(__db, false, true, (_connection) -> {
      return __insertAdapterOfProductEntity.insertAndReturnId(_connection, product);
    });
  }

  @Override
  public void insertAll(final List<ProductEntity> products) {
    DBUtil.performBlocking(__db, false, true, (_connection) -> {
      __insertAdapterOfProductEntity.insert(_connection, products);
      return null;
    });
  }

  @Override
  public void update(final ProductEntity product) {
    DBUtil.performBlocking(__db, false, true, (_connection) -> {
      __updateAdapterOfProductEntity.handle(_connection, product);
      return null;
    });
  }

  @Override
  public List<ProductEntity> getActiveByOwner(final String ownerEmail) {
    final String _sql = "SELECT * FROM products WHERE owner_email = ? AND is_active = 1 ORDER BY name ASC";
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
        final int _columnIndexOfPrice = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "price");
        final int _columnIndexOfCategoryLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category_local_id");
        final int _columnIndexOfPhotoUrl = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "photo_url");
        final int _columnIndexOfIsActive = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "is_active");
        final int _columnIndexOfCreatedAtMs = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "created_at_ms");
        final int _columnIndexOfUpdatedAtMs = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "updated_at_ms");
        final int _columnIndexOfSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "synced");
        final List<ProductEntity> _result = new ArrayList<ProductEntity>();
        while (_stmt.step()) {
          final ProductEntity _item;
          _item = new ProductEntity();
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
          _item.price = _stmt.getDouble(_columnIndexOfPrice);
          _item.categoryLocalId = _stmt.getLong(_columnIndexOfCategoryLocalId);
          if (_stmt.isNull(_columnIndexOfPhotoUrl)) {
            _item.photoUrl = null;
          } else {
            _item.photoUrl = _stmt.getText(_columnIndexOfPhotoUrl);
          }
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfIsActive));
          _item.isActive = _tmp != 0;
          _item.createdAtMs = _stmt.getLong(_columnIndexOfCreatedAtMs);
          _item.updatedAtMs = _stmt.getLong(_columnIndexOfUpdatedAtMs);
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
  public List<ProductEntity> searchByName(final String ownerEmail, final String query) {
    final String _sql = "SELECT * FROM products WHERE owner_email = ? AND is_active = 1 AND name LIKE '%' || ? || '%' ORDER BY name ASC";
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
        if (query == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, query);
        }
        final int _columnIndexOfLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "local_id");
        final int _columnIndexOfOwnerEmail = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "owner_email");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfPrice = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "price");
        final int _columnIndexOfCategoryLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category_local_id");
        final int _columnIndexOfPhotoUrl = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "photo_url");
        final int _columnIndexOfIsActive = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "is_active");
        final int _columnIndexOfCreatedAtMs = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "created_at_ms");
        final int _columnIndexOfUpdatedAtMs = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "updated_at_ms");
        final int _columnIndexOfSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "synced");
        final List<ProductEntity> _result = new ArrayList<ProductEntity>();
        while (_stmt.step()) {
          final ProductEntity _item;
          _item = new ProductEntity();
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
          _item.price = _stmt.getDouble(_columnIndexOfPrice);
          _item.categoryLocalId = _stmt.getLong(_columnIndexOfCategoryLocalId);
          if (_stmt.isNull(_columnIndexOfPhotoUrl)) {
            _item.photoUrl = null;
          } else {
            _item.photoUrl = _stmt.getText(_columnIndexOfPhotoUrl);
          }
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfIsActive));
          _item.isActive = _tmp != 0;
          _item.createdAtMs = _stmt.getLong(_columnIndexOfCreatedAtMs);
          _item.updatedAtMs = _stmt.getLong(_columnIndexOfUpdatedAtMs);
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
  public ProductEntity getById(final long localId) {
    final String _sql = "SELECT * FROM products WHERE local_id = ?";
    return DBUtil.performBlocking(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, localId);
        final int _columnIndexOfLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "local_id");
        final int _columnIndexOfOwnerEmail = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "owner_email");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfPrice = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "price");
        final int _columnIndexOfCategoryLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category_local_id");
        final int _columnIndexOfPhotoUrl = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "photo_url");
        final int _columnIndexOfIsActive = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "is_active");
        final int _columnIndexOfCreatedAtMs = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "created_at_ms");
        final int _columnIndexOfUpdatedAtMs = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "updated_at_ms");
        final int _columnIndexOfSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "synced");
        final ProductEntity _result;
        if (_stmt.step()) {
          _result = new ProductEntity();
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
          _result.price = _stmt.getDouble(_columnIndexOfPrice);
          _result.categoryLocalId = _stmt.getLong(_columnIndexOfCategoryLocalId);
          if (_stmt.isNull(_columnIndexOfPhotoUrl)) {
            _result.photoUrl = null;
          } else {
            _result.photoUrl = _stmt.getText(_columnIndexOfPhotoUrl);
          }
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfIsActive));
          _result.isActive = _tmp != 0;
          _result.createdAtMs = _stmt.getLong(_columnIndexOfCreatedAtMs);
          _result.updatedAtMs = _stmt.getLong(_columnIndexOfUpdatedAtMs);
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
  public List<ProductEntity> getUnsynced(final String ownerEmail) {
    final String _sql = "SELECT * FROM products WHERE owner_email = ? AND synced = 0";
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
        final int _columnIndexOfPrice = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "price");
        final int _columnIndexOfCategoryLocalId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category_local_id");
        final int _columnIndexOfPhotoUrl = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "photo_url");
        final int _columnIndexOfIsActive = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "is_active");
        final int _columnIndexOfCreatedAtMs = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "created_at_ms");
        final int _columnIndexOfUpdatedAtMs = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "updated_at_ms");
        final int _columnIndexOfSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "synced");
        final List<ProductEntity> _result = new ArrayList<ProductEntity>();
        while (_stmt.step()) {
          final ProductEntity _item;
          _item = new ProductEntity();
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
          _item.price = _stmt.getDouble(_columnIndexOfPrice);
          _item.categoryLocalId = _stmt.getLong(_columnIndexOfCategoryLocalId);
          if (_stmt.isNull(_columnIndexOfPhotoUrl)) {
            _item.photoUrl = null;
          } else {
            _item.photoUrl = _stmt.getText(_columnIndexOfPhotoUrl);
          }
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfIsActive));
          _item.isActive = _tmp != 0;
          _item.createdAtMs = _stmt.getLong(_columnIndexOfCreatedAtMs);
          _item.updatedAtMs = _stmt.getLong(_columnIndexOfUpdatedAtMs);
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
  public int countActive(final String ownerEmail) {
    final String _sql = "SELECT COUNT(*) FROM products WHERE owner_email = ? AND is_active = 1";
    return DBUtil.performBlocking(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (ownerEmail == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, ownerEmail);
        }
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
  public void softDelete(final long localId, final long now) {
    final String _sql = "UPDATE products SET is_active = 0, updated_at_ms = ? WHERE local_id = ?";
    DBUtil.performBlocking(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, now);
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
    final String _sql = "UPDATE products SET synced = 1 WHERE local_id = ?";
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
