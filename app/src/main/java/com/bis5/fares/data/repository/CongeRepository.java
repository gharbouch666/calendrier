package com.bis5.fares.data.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.bis5.fares.data.AppDatabase;
import com.bis5.fares.data.dao.CongeDao;
import com.bis5.fares.data.model.Conge;

import java.util.List;

public class CongeRepository {

    private CongeDao congeDao;
    private LiveData<List<Conge>> allConges;

    public CongeRepository(Application application) {
        AppDatabase db = AppDatabase.getDatabase(application);
        congeDao = db.congeDao();
        allConges = congeDao.getAllConges();
    }

    public LiveData<List<Conge>> getAllConges() {
        return allConges;
    }

    public LiveData<List<Conge>> getCongesByUtilisateur(int utilisateurId) {
        return congeDao.getCongesByUtilisateur(utilisateurId);
    }

    public void insert(Conge conge) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            congeDao.insert(conge);
        });
    }

    public void update(Conge conge) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            congeDao.update(conge);
        });
    }

    public void delete(Conge conge) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            congeDao.delete(conge);
        });
    }
}
