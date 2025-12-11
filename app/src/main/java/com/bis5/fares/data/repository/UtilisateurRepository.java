package com.bis5.fares.data.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.bis5.fares.data.AppDatabase;
import com.bis5.fares.data.dao.UtilisateurDao;
import com.bis5.fares.data.model.Utilisateur;

import java.util.List;

public class UtilisateurRepository {

    private UtilisateurDao utilisateurDao;
    private LiveData<List<Utilisateur>> allUtilisateurs;

    public UtilisateurRepository(Application application) {
        AppDatabase db = AppDatabase.getDatabase(application);
        utilisateurDao = db.utilisateurDao();
        allUtilisateurs = utilisateurDao.getAllUtilisateurs();
    }

    public LiveData<List<Utilisateur>> getAllUtilisateurs() {
        return allUtilisateurs;
    }

    public void insert(Utilisateur utilisateur) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            utilisateurDao.insert(utilisateur);
        });
    }

    public void update(Utilisateur utilisateur) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            utilisateurDao.update(utilisateur);
        });
    }

    public void delete(Utilisateur utilisateur) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            utilisateurDao.delete(utilisateur);
        });
    }
}
