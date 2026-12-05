package com.example.thecardbank.PokemonDB;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Trainer.class, Energy.class, Pokemon.class, APICard.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    private static AppDatabase instance;

    public static AppDatabase getInstance(Context context) {
        if (instance != null) {
            return instance;
        } else {
            instance = Room.databaseBuilder(context, AppDatabase.class, "pokemon-database")
                    .build();
            return instance;
        }
    }

    public abstract TrainerDAO trainerDAO();
    public abstract EnergyDAO energyDAO();
    public abstract PokemonDAO pokemonDAO();
    public abstract APICardDAO apiCardDAO();

}
