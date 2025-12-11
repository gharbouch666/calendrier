package com.bis5.fares.data.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.bis5.fares.data.AppDatabase;
import com.bis5.fares.data.dao.TacheDao;
import com.bis5.fares.data.model.Tache;

import java.util.List;

public class TacheRepository {

    private TacheDao tacheDao;
    private LiveData<List<Tache>> allTaches;

    public TacheRepository(Application application) {
        AppDatabase db = AppDatabase.getDatabase(application);
        tacheDao = db.tacheDao();
        allTaches = tacheDao.getAllTaches();
    }

    public LiveData<List<Tache>> getAllTaches() {
        return allTaches;
    }

    public void insert(Tache tache) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            tacheDao.insert(tache);
        });
    }

    public void update(Tache tache) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            tacheDao.update(tache);
        });
    }

    public void delete(Tache tache) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            tacheDao.delete(tache);
        });
    }
}
