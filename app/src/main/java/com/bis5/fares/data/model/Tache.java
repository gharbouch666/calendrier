package com.bis5.fares.data.model;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

import java.io.Serializable;

/**
 * Represents a single task.
 */
@Entity(tableName = "taches",
        foreignKeys = {
                @ForeignKey(entity = Utilisateur.class,
                        parentColumns = "id",
                        childColumns = "utilisateurId",
                        onDelete = ForeignKey.SET_NULL),
                @ForeignKey(entity = Groupe.class,
                        parentColumns = "id",
                        childColumns = "groupeId",
                        onDelete = ForeignKey.SET_NULL)
        })
public class Tache implements Serializable {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String titre;

    public String description;

    public long dateEcheance; // Due date as a timestamp

    public String statut; // e.g., "À faire", "En cours", "Terminée"

    @ColumnInfo(index = true)
    public Integer utilisateurId; // The employee this task is assigned to

    @ColumnInfo(index = true)
    public Integer groupeId; // The group this task belongs to
}
