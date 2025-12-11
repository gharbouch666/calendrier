package com.bis5.fares.data.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.bis5.fares.data.AppDatabase;
import com.bis5.fares.data.dao.GroupeDao;
import com.bis5.fares.data.model.Groupe;

import java.util.List;

public class GroupeRepository {

    private GroupeDao groupeDao;
    private LiveData<List<Groupe>> allGroupes;

    public GroupeRepository(Application application) {
        AppDatabase db = AppDatabase.getDatabase(application);
        groupeDao = db.groupeDao();
        allGroupes = groupeDao.getAllGroupes();
    }

    public LiveData<List<Groupe>> getAllGroupes() {
        return allGroupes;
    }

    public void insert(Groupe groupe) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            groupeDao.insert(groupe);
        });
    }

    public void update(Groupe groupe) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            groupeDao.update(groupe);
        });
    }

    public void delete(Groupe groupe) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            groupeDao.delete(groupe);
        });
    }
}
