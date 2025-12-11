package com.bis5.fares.data.model;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

import java.io.Serializable;

/**
 * Represents a leave request.
 */
@Entity(tableName = "conges",
        foreignKeys = @ForeignKey(entity = Utilisateur.class,
                parentColumns = "id",
                childColumns = "utilisateurId",
                onDelete = ForeignKey.CASCADE))
public class Conge implements Serializable {

    @PrimaryKey(autoGenerate = true)
    public int id;

    @ColumnInfo(index = true)
    public int utilisateurId; // The employee who requested leave

    public long dateDebut; // Start date of leave

    public long dateFin; // End date of leave

    public String motif; // Reason for leave

    public String statut; // e.g., "En attente", "Approuvé", "Refusé"
}
