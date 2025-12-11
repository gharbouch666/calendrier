package com.bis5.fares.ui.groupes;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.bis5.fares.data.model.Groupe;
import com.bis5.fares.data.repository.GroupeRepository;

import java.util.List;

public class GroupeViewModel extends AndroidViewModel {

    private GroupeRepository repository;
    private final LiveData<List<Groupe>> allGroupes;

    public GroupeViewModel(@NonNull Application application) {
        super(application);
        repository = new GroupeRepository(application);
        allGroupes = repository.getAllGroupes();
    }

    public LiveData<List<Groupe>> getAllGroupes() {
        return allGroupes;
    }

    public void insert(Groupe groupe) {
        repository.insert(groupe);
    }

    public void update(Groupe groupe) {
        repository.update(groupe);
    }

    public void delete(Groupe groupe) {
        repository.delete(groupe);
    }
}
