package com.bis5.fares.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.bis5.fares.data.model.Conge;

import java.util.List;

/**
 * Data Access Object for the Conge table.
 */
@Dao
public interface CongeDao {

    @Insert
    void insert(Conge conge);

    @Update
    void update(Conge conge);

    @Delete
    void delete(Conge conge);

    @Query("SELECT * FROM conges ORDER BY dateDebut DESC")
    LiveData<List<Conge>> getAllConges();

    @Query("SELECT * FROM conges WHERE utilisateurId = :utilisateurId ORDER BY dateDebut DESC")
    LiveData<List<Conge>> getCongesByUtilisateur(int utilisateurId);
}
