package com.bis5.fares.ui.conges;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.bis5.fares.data.model.Conge;
import com.bis5.fares.data.repository.CongeRepository;

import java.util.List;

public class CongeViewModel extends AndroidViewModel {

    private CongeRepository repository;
    private final LiveData<List<Conge>> allConges;

    public CongeViewModel(@NonNull Application application) {
        super(application);
        repository = new CongeRepository(application);
        allConges = repository.getAllConges();
    }

    public LiveData<List<Conge>> getAllConges() {
        return allConges;
    }

    public LiveData<List<Conge>> getCongesByUtilisateur(int utilisateurId) {
        return repository.getCongesByUtilisateur(utilisateurId);
    }

    public void insert(Conge conge) {
        repository.insert(conge);
    }

    public void update(Conge conge) {
        repository.update(conge);
    }

    public void delete(Conge conge) {
        repository.delete(conge);
    }
}
