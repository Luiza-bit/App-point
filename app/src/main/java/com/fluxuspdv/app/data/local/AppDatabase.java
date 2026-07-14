package com.fluxuspdv.app.data.local;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.fluxuspdv.app.data.local.dao.CustomerDao;
import com.fluxuspdv.app.data.local.dao.OperatorDao;
import com.fluxuspdv.app.data.local.dao.ProductDao;
import com.fluxuspdv.app.data.local.dao.ReceivableDao;
import com.fluxuspdv.app.data.local.dao.SaleDao;
import com.fluxuspdv.app.data.local.dao.SaleItemDao;
import com.fluxuspdv.app.data.local.entity.CategoryEntity;
import com.fluxuspdv.app.data.local.entity.CustomerEntity;
import com.fluxuspdv.app.data.local.entity.OperatorEntity;
import com.fluxuspdv.app.data.local.entity.ProductEntity;
import com.fluxuspdv.app.data.local.entity.ProfileEntity;
import com.fluxuspdv.app.data.local.entity.ReceivableEntity;
import com.fluxuspdv.app.data.local.entity.SaleEntity;
import com.fluxuspdv.app.data.local.entity.SaleItemEntity;

@Database(
    entities = {
        ProfileEntity.class,
        ProductEntity.class,
        CategoryEntity.class,
        CustomerEntity.class,
        SaleEntity.class,
        SaleItemEntity.class,
        ReceivableEntity.class,
        OperatorEntity.class
    },
    version = 2,
    exportSchema = true
)
public abstract class AppDatabase extends RoomDatabase {

    private static final String DB_NAME = "fluxus_pdv.db";
    private static volatile AppDatabase instance;

    public abstract ProductDao productDao();
    public abstract SaleDao saleDao();
    public abstract SaleItemDao saleItemDao();
    public abstract CustomerDao customerDao();
    public abstract OperatorDao operatorDao();
    public abstract ReceivableDao receivableDao();

    public static AppDatabase getInstance(Context context) {
        if (instance == null) {
            synchronized (AppDatabase.class) {
                if (instance == null) {
                    instance = Room.databaseBuilder(
                        context.getApplicationContext(),
                        AppDatabase.class,
                        DB_NAME
                    )
                    .fallbackToDestructiveMigration()
                    .build();
                }
            }
        }
        return instance;
    }
}
