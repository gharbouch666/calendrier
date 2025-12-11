package com.bis5.fares.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;

/**
 * Represents a single user in the application.
 * The table name will be "utilisateurs".
 */
@Entity(tableName = "utilisateurs")
public class Utilisateur implements Serializable {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String nomComplet;

    public String email;

    public String motDePasse; // Note: This should be hashed in a real app.

    public String role; // e.g., "RH", "Chef", "Employé"
}
