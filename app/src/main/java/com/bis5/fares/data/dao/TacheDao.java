package com.bis5.fares.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.bis5.fares.data.model.Tache;

import java.util.List;

/**
 * Data Access Object for the Tache table.
 */
@Dao
public interface TacheDao {

    @Insert
    void insert(Tache tache);

    @Update
    void update(Tache tache);

    @Delete
    void delete(Tache tache);

    @Query("SELECT * FROM taches WHERE id = :tacheId")
    LiveData<Tache> getTacheById(int tacheId);

    @Query("SELECT * FROM taches ORDER BY dateEcheance ASC")
    LiveData<List<Tache>> getAllTaches();
}
