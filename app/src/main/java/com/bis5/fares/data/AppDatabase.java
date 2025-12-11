package com.bis5.fares.data;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.bis5.fares.data.dao.CongeDao;
import com.bis5.fares.data.dao.GroupeDao;
import com.bis5.fares.data.dao.TacheDao;
import com.bis5.fares.data.dao.UtilisateurDao;
import com.bis5.fares.data.model.Conge;
import com.bis5.fares.data.model.Groupe;
import com.bis5.fares.data.model.Tache;
import com.bis5.fares.data.model.Utilisateur;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * The main database for the application.
 */
@Database(entities = {Utilisateur.class, Tache.class, Groupe.class, Conge.class}, version = 5, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    public abstract UtilisateurDao utilisateurDao();
    public abstract TacheDao tacheDao();
    public abstract GroupeDao groupeDao();
    public abstract CongeDao congeDao();

    private static volatile AppDatabase INSTANCE;
    private static final int NUMBER_OF_THREADS = 4;
    public static final ExecutorService databaseWriteExecutor = Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    public static AppDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, "fares_database")
                            .fallbackToDestructiveMigration()
                            .addCallback(sRoomDatabaseCallback) // Add this callback
                            .build();
                }
            }
        }
        return INSTANCE;
    }

    /**
     * Override the onCreate method to populate the database.
     */
    private static RoomDatabase.Callback sRoomDatabaseCallback = new RoomDatabase.Callback() {
        @Override
        public void onCreate(@NonNull SupportSQLiteDatabase db) {
            super.onCreate(db);

            databaseWriteExecutor.execute(() -> {
                // Populate the database in the background.
                UtilisateurDao dao = INSTANCE.utilisateurDao();

                // Create the master admin user
                Utilisateur admin = new Utilisateur();
                admin.nomComplet = "Admin";
                admin.email = "admin@rh.com";
                admin.motDePasse = "password"; // In a real app, this MUST be hashed.
                admin.role = "RH";
                dao.insert(admin);
            });
        }
    };
}
