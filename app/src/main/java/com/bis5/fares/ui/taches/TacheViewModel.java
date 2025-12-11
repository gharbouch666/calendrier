package com.bis5.fares.ui.taches;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.bis5.fares.data.model.Groupe;
import com.bis5.fares.data.model.Tache;
import com.bis5.fares.data.model.Utilisateur;
import com.bis5.fares.data.repository.GroupeRepository;
import com.bis5.fares.data.repository.TacheRepository;
import com.bis5.fares.data.repository.UtilisateurRepository;

import java.util.List;

public class TacheViewModel extends AndroidViewModel {

    private TacheRepository tacheRepository;
    private UtilisateurRepository utilisateurRepository;
    private GroupeRepository groupeRepository;

    private final LiveData<List<Tache>> allTaches;
    private final LiveData<List<Utilisateur>> allUtilisateurs;
    private final LiveData<List<Groupe>> allGroupes;

    public TacheViewModel(@NonNull Application application) {
        super(application);
        tacheRepository = new TacheRepository(application);
        utilisateurRepository = new UtilisateurRepository(application);
        groupeRepository = new GroupeRepository(application);

        allTaches = tacheRepository.getAllTaches();
        allUtilisateurs = utilisateurRepository.getAllUtilisateurs();
        allGroupes = groupeRepository.getAllGroupes();
    }

    public LiveData<List<Tache>> getAllTaches() {
        return allTaches;
    }

    public LiveData<List<Utilisateur>> getAllUtilisateurs() {
        return allUtilisateurs;
    }

    public LiveData<List<Groupe>> getAllGroupes() {
        return allGroupes;
    }

    public void insert(Tache tache) {
        tacheRepository.insert(tache);
    }

    public void update(Tache tache) {
        tacheRepository.update(tache);
    }

    public void delete(Tache tache) {
        tacheRepository.delete(tache);
    }
}
