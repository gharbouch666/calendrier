package com.bis5.fares.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.bis5.fares.data.model.Utilisateur;

import java.util.List;

/**
 * Data Access Object for the Utilisateur table.
 */
@Dao
public interface UtilisateurDao {

    @Insert
    void insert(Utilisateur utilisateur);

    @Update
    void update(Utilisateur utilisateur);

    @Delete
    void delete(Utilisateur utilisateur);

    @Query("SELECT * FROM utilisateurs WHERE email = :email LIMIT 1")
    Utilisateur getUtilisateurByEmail(String email);

    @Query("SELECT * FROM utilisateurs ORDER BY nomComplet ASC")
    LiveData<List<Utilisateur>> getAllUtilisateurs();
}
