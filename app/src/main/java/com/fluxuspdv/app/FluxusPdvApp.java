package com.fluxuspdv.app;

import android.app.Application;

import androidx.work.Constraints;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;

import com.fluxuspdv.app.data.local.AppDatabase;
import com.fluxuspdv.app.data.prefs.SessionPrefs;
import com.fluxuspdv.app.data.sync.SyncWorker;

import java.util.concurrent.TimeUnit;

/**
 * Application class do Fluxus PDV.
 * Inicializa banco de dados e preferências de sessão.
 */
public class FluxusPdvApp extends Application {

    private static FluxusPdvApp instance;
    private AppDatabase database;
    private SessionPrefs sessionPrefs;

    @Override
    public void onCreate() {
        super.onCreate();
        instance = this;
        database = AppDatabase.getInstance(this);
        sessionPrefs = new SessionPrefs(this);
        
        setupSyncWorker();
    }

    private void setupSyncWorker() {
        Constraints constraints = new Constraints.Builder()
                .setRequiredNetworkType(NetworkType.CONNECTED)
                .build();

        PeriodicWorkRequest syncRequest = new PeriodicWorkRequest.Builder(SyncWorker.class, 15, TimeUnit.MINUTES)
                .setConstraints(constraints)
                .build();

        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
                "FluxusPdvSync",
                ExistingPeriodicWorkPolicy.KEEP,
                syncRequest
        );
    }

    public static FluxusPdvApp getInstance() {
        return instance;
    }

    public AppDatabase getDatabase() {
        return database;
    }

    public SessionPrefs getSessionPrefs() {
        return sessionPrefs;
    }
}
