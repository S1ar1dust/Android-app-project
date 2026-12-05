package com.example.thecardbank;

import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.thecardbank.PokemonDB.Energy;
import com.example.thecardbank.PokemonDB.Pokemon;
import com.example.thecardbank.PokemonDB.Trainer;
import com.example.thecardbank.PokemonTCGRecyclerView.EnergyRecyclerViewAdapter;
import com.example.thecardbank.PokemonTCGRecyclerView.PokemonRecyclerViewAdapter;
import com.example.thecardbank.PokemonTCGRecyclerView.TrainerRecyclerViewAdapter;

import java.util.ArrayList;
import java.util.List;

public class PokemonCollectionData extends Fragment {

    View view;
    private RecyclerView recyclerView;
    private PokemonRecyclerViewAdapter pokemonRecyclerViewAdapter;
    private TrainerRecyclerViewAdapter trainerRecyclerViewAdapter;
    private EnergyRecyclerViewAdapter energyRecyclerViewAdapter;
    private int columnCount = 2;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.pokemon_cards_recyclerview, container, false);
        recyclerView = view.findViewById(R.id.pokemonTCG_recyclerview);
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        Context context = getContext();
        pokemonRecyclerViewAdapter = new PokemonRecyclerViewAdapter(new ArrayList<Pokemon>());
        trainerRecyclerViewAdapter = new TrainerRecyclerViewAdapter(new ArrayList<Trainer>());
        energyRecyclerViewAdapter = new EnergyRecyclerViewAdapter(new ArrayList<Energy>());

        if (columnCount <= 1) {
            recyclerView.setLayoutManager(new LinearLayoutManager(context));
        } else {
            recyclerView.setLayoutManager(new GridLayoutManager(context, columnCount));
        }

        recyclerView.setAdapter(new ConcatAdapter(pokemonRecyclerViewAdapter, trainerRecyclerViewAdapter, energyRecyclerViewAdapter));
        //recyclerView.setAdapter(new ConcatAdapter(pokemonRecyclerViewAdapter, energyRecyclerViewAdapter, trainerRecyclerViewAdapter));
        recyclerView.setHasFixedSize(false);

        ViewModelProviders.of(this)
                .get(AllPokemonCardsViewModel.class)
                .getPokemonList(context)
                .observe(this, new Observer<List<Pokemon>>() {
                    @Override
                    public void onChanged(List<Pokemon> pokemons) {
                        if (pokemons != null) {
                            pokemonRecyclerViewAdapter.addItems(pokemons);
                        }
                    }
                });

        ViewModelProviders.of(this)
                .get(AllPokemonCardsViewModel.class)
                .getTrainerList(context)
                .observe(this, new Observer<List<Trainer>>() {
                    @Override
                    public void onChanged(List<Trainer> trainers) {
                        if (trainers != null) {
                            trainerRecyclerViewAdapter.addItems(trainers);
                        }
                    }
                });

        ViewModelProviders.of(this)
                .get(AllPokemonCardsViewModel.class)
                .getEnergyList(context)
                .observe(this, new Observer<List<Energy>>() {
                    @Override
                    public void onChanged(List<Energy> energy) {
                        if (energy != null) {
                            energyRecyclerViewAdapter.addItems(energy);
                        }
                    }
                });
    }
}