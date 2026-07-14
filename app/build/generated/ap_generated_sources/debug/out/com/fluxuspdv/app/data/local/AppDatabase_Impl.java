package com.fluxuspdv.app.data.local;

import androidx.annotation.NonNull;
import androidx.room.InvalidationTracker;
import androidx.room.RoomOpenDelegate;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import com.fluxuspdv.app.data.local.dao.CustomerDao;
import com.fluxuspdv.app.data.local.dao.CustomerDao_Impl;
import com.fluxuspdv.app.data.local.dao.OperatorDao;
import com.fluxuspdv.app.data.local.dao.OperatorDao_Impl;
import com.fluxuspdv.app.data.local.dao.ProductDao;
import com.fluxuspdv.app.data.local.dao.ProductDao_Impl;
import com.fluxuspdv.app.data.local.dao.ReceivableDao;
import com.fluxuspdv.app.data.local.dao.ReceivableDao_Impl;
import com.fluxuspdv.app.data.local.dao.SaleDao;
import com.fluxuspdv.app.data.local.dao.SaleDao_Impl;
import com.fluxuspdv.app.data.local.dao.SaleItemDao;
import com.fluxuspdv.app.data.local.dao.SaleItemDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile ProductDao _productDao;

  private volatile SaleDao _saleDao;

  private volatile SaleItemDao _saleItemDao;

  private volatile CustomerDao _customerDao;

  private volatile OperatorDao _operatorDao;

  private volatile ReceivableDao _receivableDao;

  @Override
  @NonNull
  protected RoomOpenDelegate createOpenDelegate() {
    final RoomOpenDelegate _openDelegate = new RoomOpenDelegate(2, "11f8dc7bc539a9126dfe4a4318ac316e", "6aacbf816f94c09ad087d7af4243755b") {
      @Override
      public void createAllTables(@NonNull final SQLiteConnection connection) {
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `profiles` (`owner_email` TEXT NOT NULL, `login` TEXT NOT NULL, `full_name` TEXT NOT NULL, `recovery_email` TEXT NOT NULL, `terms_version` TEXT, `updated_at_ms` INTEGER NOT NULL, PRIMARY KEY(`owner_email`))");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `products` (`local_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `owner_email` TEXT NOT NULL, `name` TEXT NOT NULL, `price` REAL NOT NULL, `category_local_id` INTEGER NOT NULL, `photo_url` TEXT, `is_active` INTEGER NOT NULL, `created_at_ms` INTEGER NOT NULL, `updated_at_ms` INTEGER NOT NULL, `synced` INTEGER NOT NULL)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `categories` (`local_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `owner_email` TEXT NOT NULL, `name` TEXT NOT NULL, `sort_order` INTEGER NOT NULL, `is_active` INTEGER NOT NULL, `updated_at_ms` INTEGER NOT NULL, `synced` INTEGER NOT NULL)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `customers` (`local_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `owner_email` TEXT NOT NULL, `name` TEXT NOT NULL, `phone` TEXT NOT NULL, `is_active` INTEGER NOT NULL, `created_at_ms` INTEGER NOT NULL, `synced` INTEGER NOT NULL)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `sales` (`local_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `owner_email` TEXT NOT NULL, `user_local_id` INTEGER NOT NULL, `customer_local_id` INTEGER, `payment_method` TEXT NOT NULL, `subtotal` REAL NOT NULL, `discount` REAL NOT NULL, `total` REAL NOT NULL, `status` TEXT NOT NULL, `created_at_ms` INTEGER NOT NULL, `synced` INTEGER NOT NULL)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `sale_items` (`local_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `owner_email` TEXT NOT NULL, `sale_local_id` INTEGER NOT NULL, `product_local_id` INTEGER NOT NULL, `product_name_snapshot` TEXT NOT NULL, `unit_price_snapshot` REAL NOT NULL, `quantity` INTEGER NOT NULL, `total_price` REAL NOT NULL, `paid_quantity` INTEGER NOT NULL, `synced` INTEGER NOT NULL)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `receivables` (`local_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `owner_email` TEXT NOT NULL, `customer_local_id` INTEGER NOT NULL, `sale_local_id` INTEGER NOT NULL, `original_amount` REAL NOT NULL, `paid_amount` REAL NOT NULL, `remaining_amount` REAL NOT NULL, `due_date_ms` INTEGER, `status` TEXT NOT NULL, `created_at_ms` INTEGER NOT NULL, `updated_at_ms` INTEGER NOT NULL, `synced` INTEGER NOT NULL)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `operator_users` (`local_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `owner_email` TEXT NOT NULL, `full_name` TEXT NOT NULL, `username` TEXT NOT NULL, `role` TEXT NOT NULL, `recovery_email` TEXT, `password_hash` TEXT NOT NULL, `is_active` INTEGER NOT NULL, `can_sell` INTEGER NOT NULL, `can_manage_products` INTEGER NOT NULL, `can_receive_payments` INTEGER NOT NULL, `can_view_reports` INTEGER NOT NULL, `can_cancel_sales` INTEGER NOT NULL, `updated_at_ms` INTEGER NOT NULL, `synced` INTEGER NOT NULL)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        SQLite.execSQL(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '11f8dc7bc539a9126dfe4a4318ac316e')");
      }

      @Override
      public void dropAllTables(@NonNull final SQLiteConnection connection) {
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `profiles`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `products`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `categories`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `customers`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `sales`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `sale_items`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `receivables`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `operator_users`");
      }

      @Override
      public void onCreate(@NonNull final SQLiteConnection connection) {
      }

      @Override
      public void onOpen(@NonNull final SQLiteConnection connection) {
        internalInitInvalidationTracker(connection);
      }

      @Override
      public void onPreMigrate(@NonNull final SQLiteConnection connection) {
        DBUtil.dropFtsSyncTriggers(connection);
      }

      @Override
      public void onPostMigrate(@NonNull final SQLiteConnection connection) {
      }

      @Override
      @NonNull
      public RoomOpenDelegate.ValidationResult onValidateSchema(
          @NonNull final SQLiteConnection connection) {
        final Map<String, TableInfo.Column> _columnsProfiles = new HashMap<String, TableInfo.Column>(6);
        _columnsProfiles.put("owner_email", new TableInfo.Column("owner_email", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProfiles.put("login", new TableInfo.Column("login", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProfiles.put("full_name", new TableInfo.Column("full_name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProfiles.put("recovery_email", new TableInfo.Column("recovery_email", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProfiles.put("terms_version", new TableInfo.Column("terms_version", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProfiles.put("updated_at_ms", new TableInfo.Column("updated_at_ms", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysProfiles = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesProfiles = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoProfiles = new TableInfo("profiles", _columnsProfiles, _foreignKeysProfiles, _indicesProfiles);
        final TableInfo _existingProfiles = TableInfo.read(connection, "profiles");
        if (!_infoProfiles.equals(_existingProfiles)) {
          return new RoomOpenDelegate.ValidationResult(false, "profiles(com.fluxuspdv.app.data.local.entity.ProfileEntity).\n"
                  + " Expected:\n" + _infoProfiles + "\n"
                  + " Found:\n" + _existingProfiles);
        }
        final Map<String, TableInfo.Column> _columnsProducts = new HashMap<String, TableInfo.Column>(10);
        _columnsProducts.put("local_id", new TableInfo.Column("local_id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProducts.put("owner_email", new TableInfo.Column("owner_email", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProducts.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProducts.put("price", new TableInfo.Column("price", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProducts.put("category_local_id", new TableInfo.Column("category_local_id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProducts.put("photo_url", new TableInfo.Column("photo_url", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProducts.put("is_active", new TableInfo.Column("is_active", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProducts.put("created_at_ms", new TableInfo.Column("created_at_ms", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProducts.put("updated_at_ms", new TableInfo.Column("updated_at_ms", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProducts.put("synced", new TableInfo.Column("synced", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysProducts = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesProducts = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoProducts = new TableInfo("products", _columnsProducts, _foreignKeysProducts, _indicesProducts);
        final TableInfo _existingProducts = TableInfo.read(connection, "products");
        if (!_infoProducts.equals(_existingProducts)) {
          return new RoomOpenDelegate.ValidationResult(false, "products(com.fluxuspdv.app.data.local.entity.ProductEntity).\n"
                  + " Expected:\n" + _infoProducts + "\n"
                  + " Found:\n" + _existingProducts);
        }
        final Map<String, TableInfo.Column> _columnsCategories = new HashMap<String, TableInfo.Column>(7);
        _columnsCategories.put("local_id", new TableInfo.Column("local_id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCategories.put("owner_email", new TableInfo.Column("owner_email", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCategories.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCategories.put("sort_order", new TableInfo.Column("sort_order", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCategories.put("is_active", new TableInfo.Column("is_active", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCategories.put("updated_at_ms", new TableInfo.Column("updated_at_ms", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCategories.put("synced", new TableInfo.Column("synced", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysCategories = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesCategories = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCategories = new TableInfo("categories", _columnsCategories, _foreignKeysCategories, _indicesCategories);
        final TableInfo _existingCategories = TableInfo.read(connection, "categories");
        if (!_infoCategories.equals(_existingCategories)) {
          return new RoomOpenDelegate.ValidationResult(false, "categories(com.fluxuspdv.app.data.local.entity.CategoryEntity).\n"
                  + " Expected:\n" + _infoCategories + "\n"
                  + " Found:\n" + _existingCategories);
        }
        final Map<String, TableInfo.Column> _columnsCustomers = new HashMap<String, TableInfo.Column>(7);
        _columnsCustomers.put("local_id", new TableInfo.Column("local_id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomers.put("owner_email", new TableInfo.Column("owner_email", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomers.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomers.put("phone", new TableInfo.Column("phone", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomers.put("is_active", new TableInfo.Column("is_active", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomers.put("created_at_ms", new TableInfo.Column("created_at_ms", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomers.put("synced", new TableInfo.Column("synced", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysCustomers = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesCustomers = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCustomers = new TableInfo("customers", _columnsCustomers, _foreignKeysCustomers, _indicesCustomers);
        final TableInfo _existingCustomers = TableInfo.read(connection, "customers");
        if (!_infoCustomers.equals(_existingCustomers)) {
          return new RoomOpenDelegate.ValidationResult(false, "customers(com.fluxuspdv.app.data.local.entity.CustomerEntity).\n"
                  + " Expected:\n" + _infoCustomers + "\n"
                  + " Found:\n" + _existingCustomers);
        }
        final Map<String, TableInfo.Column> _columnsSales = new HashMap<String, TableInfo.Column>(11);
        _columnsSales.put("local_id", new TableInfo.Column("local_id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSales.put("owner_email", new TableInfo.Column("owner_email", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSales.put("user_local_id", new TableInfo.Column("user_local_id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSales.put("customer_local_id", new TableInfo.Column("customer_local_id", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSales.put("payment_method", new TableInfo.Column("payment_method", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSales.put("subtotal", new TableInfo.Column("subtotal", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSales.put("discount", new TableInfo.Column("discount", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSales.put("total", new TableInfo.Column("total", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSales.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSales.put("created_at_ms", new TableInfo.Column("created_at_ms", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSales.put("synced", new TableInfo.Column("synced", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysSales = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesSales = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoSales = new TableInfo("sales", _columnsSales, _foreignKeysSales, _indicesSales);
        final TableInfo _existingSales = TableInfo.read(connection, "sales");
        if (!_infoSales.equals(_existingSales)) {
          return new RoomOpenDelegate.ValidationResult(false, "sales(com.fluxuspdv.app.data.local.entity.SaleEntity).\n"
                  + " Expected:\n" + _infoSales + "\n"
                  + " Found:\n" + _existingSales);
        }
        final Map<String, TableInfo.Column> _columnsSaleItems = new HashMap<String, TableInfo.Column>(10);
        _columnsSaleItems.put("local_id", new TableInfo.Column("local_id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSaleItems.put("owner_email", new TableInfo.Column("owner_email", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSaleItems.put("sale_local_id", new TableInfo.Column("sale_local_id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSaleItems.put("product_local_id", new TableInfo.Column("product_local_id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSaleItems.put("product_name_snapshot", new TableInfo.Column("product_name_snapshot", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSaleItems.put("unit_price_snapshot", new TableInfo.Column("unit_price_snapshot", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSaleItems.put("quantity", new TableInfo.Column("quantity", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSaleItems.put("total_price", new TableInfo.Column("total_price", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSaleItems.put("paid_quantity", new TableInfo.Column("paid_quantity", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSaleItems.put("synced", new TableInfo.Column("synced", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysSaleItems = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesSaleItems = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoSaleItems = new TableInfo("sale_items", _columnsSaleItems, _foreignKeysSaleItems, _indicesSaleItems);
        final TableInfo _existingSaleItems = TableInfo.read(connection, "sale_items");
        if (!_infoSaleItems.equals(_existingSaleItems)) {
          return new RoomOpenDelegate.ValidationResult(false, "sale_items(com.fluxuspdv.app.data.local.entity.SaleItemEntity).\n"
                  + " Expected:\n" + _infoSaleItems + "\n"
                  + " Found:\n" + _existingSaleItems);
        }
        final Map<String, TableInfo.Column> _columnsReceivables = new HashMap<String, TableInfo.Column>(12);
        _columnsReceivables.put("local_id", new TableInfo.Column("local_id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReceivables.put("owner_email", new TableInfo.Column("owner_email", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReceivables.put("customer_local_id", new TableInfo.Column("customer_local_id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReceivables.put("sale_local_id", new TableInfo.Column("sale_local_id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReceivables.put("original_amount", new TableInfo.Column("original_amount", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReceivables.put("paid_amount", new TableInfo.Column("paid_amount", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReceivables.put("remaining_amount", new TableInfo.Column("remaining_amount", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReceivables.put("due_date_ms", new TableInfo.Column("due_date_ms", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReceivables.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReceivables.put("created_at_ms", new TableInfo.Column("created_at_ms", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReceivables.put("updated_at_ms", new TableInfo.Column("updated_at_ms", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReceivables.put("synced", new TableInfo.Column("synced", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysReceivables = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesReceivables = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoReceivables = new TableInfo("receivables", _columnsReceivables, _foreignKeysReceivables, _indicesReceivables);
        final TableInfo _existingReceivables = TableInfo.read(connection, "receivables");
        if (!_infoReceivables.equals(_existingReceivables)) {
          return new RoomOpenDelegate.ValidationResult(false, "receivables(com.fluxuspdv.app.data.local.entity.ReceivableEntity).\n"
                  + " Expected:\n" + _infoReceivables + "\n"
                  + " Found:\n" + _existingReceivables);
        }
        final Map<String, TableInfo.Column> _columnsOperatorUsers = new HashMap<String, TableInfo.Column>(15);
        _columnsOperatorUsers.put("local_id", new TableInfo.Column("local_id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsOperatorUsers.put("owner_email", new TableInfo.Column("owner_email", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsOperatorUsers.put("full_name", new TableInfo.Column("full_name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsOperatorUsers.put("username", new TableInfo.Column("username", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsOperatorUsers.put("role", new TableInfo.Column("role", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsOperatorUsers.put("recovery_email", new TableInfo.Column("recovery_email", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsOperatorUsers.put("password_hash", new TableInfo.Column("password_hash", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsOperatorUsers.put("is_active", new TableInfo.Column("is_active", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsOperatorUsers.put("can_sell", new TableInfo.Column("can_sell", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsOperatorUsers.put("can_manage_products", new TableInfo.Column("can_manage_products", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsOperatorUsers.put("can_receive_payments", new TableInfo.Column("can_receive_payments", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsOperatorUsers.put("can_view_reports", new TableInfo.Column("can_view_reports", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsOperatorUsers.put("can_cancel_sales", new TableInfo.Column("can_cancel_sales", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsOperatorUsers.put("updated_at_ms", new TableInfo.Column("updated_at_ms", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsOperatorUsers.put("synced", new TableInfo.Column("synced", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysOperatorUsers = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesOperatorUsers = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoOperatorUsers = new TableInfo("operator_users", _columnsOperatorUsers, _foreignKeysOperatorUsers, _indicesOperatorUsers);
        final TableInfo _existingOperatorUsers = TableInfo.read(connection, "operator_users");
        if (!_infoOperatorUsers.equals(_existingOperatorUsers)) {
          return new RoomOpenDelegate.ValidationResult(false, "operator_users(com.fluxuspdv.app.data.local.entity.OperatorEntity).\n"
                  + " Expected:\n" + _infoOperatorUsers + "\n"
                  + " Found:\n" + _existingOperatorUsers);
        }
        return new RoomOpenDelegate.ValidationResult(true, null);
      }
    };
    return _openDelegate;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final Map<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final Map<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "profiles", "products", "categories", "customers", "sales", "sale_items", "receivables", "operator_users");
  }

  @Override
  public void clearAllTables() {
    super.performClear(false, "profiles", "products", "categories", "customers", "sales", "sale_items", "receivables", "operator_users");
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final Map<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(ProductDao.class, ProductDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(SaleDao.class, SaleDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(SaleItemDao.class, SaleItemDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(CustomerDao.class, CustomerDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(OperatorDao.class, OperatorDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ReceivableDao.class, ReceivableDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final Set<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public ProductDao productDao() {
    if (_productDao != null) {
      return _productDao;
    } else {
      synchronized(this) {
        if(_productDao == null) {
          _productDao = new ProductDao_Impl(this);
        }
        return _productDao;
      }
    }
  }

  @Override
  public SaleDao saleDao() {
    if (_saleDao != null) {
      return _saleDao;
    } else {
      synchronized(this) {
        if(_saleDao == null) {
          _saleDao = new SaleDao_Impl(this);
        }
        return _saleDao;
      }
    }
  }

  @Override
  public SaleItemDao saleItemDao() {
    if (_saleItemDao != null) {
      return _saleItemDao;
    } else {
      synchronized(this) {
        if(_saleItemDao == null) {
          _saleItemDao = new SaleItemDao_Impl(this);
        }
        return _saleItemDao;
      }
    }
  }

  @Override
  public CustomerDao customerDao() {
    if (_customerDao != null) {
      return _customerDao;
    } else {
      synchronized(this) {
        if(_customerDao == null) {
          _customerDao = new CustomerDao_Impl(this);
        }
        return _customerDao;
      }
    }
  }

  @Override
  public OperatorDao operatorDao() {
    if (_operatorDao != null) {
      return _operatorDao;
    } else {
      synchronized(this) {
        if(_operatorDao == null) {
          _operatorDao = new OperatorDao_Impl(this);
        }
        return _operatorDao;
      }
    }
  }

  @Override
  public ReceivableDao receivableDao() {
    if (_receivableDao != null) {
      return _receivableDao;
    } else {
      synchronized(this) {
        if(_receivableDao == null) {
          _receivableDao = new ReceivableDao_Impl(this);
        }
        return _receivableDao;
      }
    }
  }
}
