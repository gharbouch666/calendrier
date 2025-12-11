package com.bis5.fares.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;

/**
 * Represents a group of tasks.
 */
@Entity(tableName = "groupes")
public class Groupe implements Serializable {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String nom;
}
