package com.bis5.fares.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.bis5.fares.data.model.Groupe;

import java.util.List;

/**
 * Data Access Object for the Groupe table.
 */
@Dao
public interface GroupeDao {

    @Insert
    void insert(Groupe groupe);

    @Update
    void update(Groupe groupe);

    @Delete
    void delete(Groupe groupe);

    @Query("SELECT * FROM groupes ORDER BY nom ASC")
    LiveData<List<Groupe>> getAllGroupes();
}
