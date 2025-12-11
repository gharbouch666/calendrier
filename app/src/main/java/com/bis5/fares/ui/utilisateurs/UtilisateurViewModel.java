package com.bis5.fares.ui.utilisateurs;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.bis5.fares.data.model.Utilisateur;
import com.bis5.fares.data.repository.UtilisateurRepository;

import java.util.List;

public class UtilisateurViewModel extends AndroidViewModel {

    private UtilisateurRepository repository;
    private final LiveData<List<Utilisateur>> allUtilisateurs;

    public UtilisateurViewModel(@NonNull Application application) {
        super(application);
        repository = new UtilisateurRepository(application);
        allUtilisateurs = repository.getAllUtilisateurs();
    }

    public LiveData<List<Utilisateur>> getAllUtilisateurs() {
        return allUtilisateurs;
    }

    public void insert(Utilisateur utilisateur) {
        repository.insert(utilisateur);
    }

    public void update(Utilisateur utilisateur) {
        repository.update(utilisateur);
    }

    public void delete(Utilisateur utilisateur) {
        repository.delete(utilisateur);
    }
}
