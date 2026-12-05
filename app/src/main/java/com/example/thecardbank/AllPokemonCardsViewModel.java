package com.example.thecardbank;

import android.content.Context;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import com.example.thecardbank.PokemonDB.APICard;
import com.example.thecardbank.PokemonDB.AppDatabase;
import com.example.thecardbank.PokemonDB.Energy;
import com.example.thecardbank.PokemonDB.Pokemon;
import com.example.thecardbank.PokemonDB.Trainer;

import java.util.List;
public class AllPokemonCardsViewModel extends ViewModel{

    private LiveData<List<Pokemon>> pokemonList;
    private LiveData<List<Trainer>> trainerList;
    private LiveData<List<Energy>> energyList;
    private LiveData<List<APICard>> apiCardList;
    public LiveData<List<Pokemon>> getPokemonList(Context c) {
        if (pokemonList != null) {
            return pokemonList;
        } else {
            return pokemonList = AppDatabase.getInstance(c).pokemonDAO().getAll();
        }// End of if else
    }

    public LiveData<List<Trainer>> getTrainerList(Context c) {
        if (trainerList != null) {
            return trainerList;
        } else {
            return trainerList = AppDatabase.getInstance(c).trainerDAO().getAll();
        }// End of if else
    }

    public LiveData<List<Energy>> getEnergyList(Context c) {
        if (energyList != null) {
            return energyList;
        } else {
            return energyList = AppDatabase.getInstance(c).energyDAO().getAll();
        }// End of if else
    }

    public LiveData<List<APICard>> getApiCardList(Context c) {
        if (apiCardList != null) {
            return apiCardList;
        } else {
            return apiCardList = AppDatabase.getInstance(c).apiCardDAO().getAll();
        }// End of if else
    }
}
