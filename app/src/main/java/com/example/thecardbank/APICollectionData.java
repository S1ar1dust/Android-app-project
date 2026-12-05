package com.example.thecardbank;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.thecardbank.PokemonDB.APICard;
import com.example.thecardbank.PokemonDB.Energy;
import com.example.thecardbank.PokemonDB.Pokemon;
import com.example.thecardbank.PokemonDB.Trainer;
import com.example.thecardbank.PokemonTCGRecyclerView.APIRecyclerViewAdapter;
import com.example.thecardbank.PokemonTCGRecyclerView.EnergyRecyclerViewAdapter;
import com.example.thecardbank.PokemonTCGRecyclerView.PokemonRecyclerViewAdapter;
import com.example.thecardbank.PokemonTCGRecyclerView.TrainerRecyclerViewAdapter;

import java.util.ArrayList;
import java.util.List;

public class APICollectionData extends Fragment {

    View view;
    private RecyclerView recyclerView;
    private APIRecyclerViewAdapter apiRecyclerViewAdapter;
    private int columnCount = 2;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.pokemon_api_cards_recyclerview, container, false);
        recyclerView = view.findViewById(R.id.pokemonTCG_api_recyclerview);
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        Context context = getContext();
        apiRecyclerViewAdapter = new APIRecyclerViewAdapter(new ArrayList<APICard>());

        if (columnCount <= 1) {
            recyclerView.setLayoutManager(new LinearLayoutManager(context));
        } else {
            recyclerView.setLayoutManager(new GridLayoutManager(context, columnCount));
        }

        recyclerView.setAdapter(apiRecyclerViewAdapter);
        recyclerView.setHasFixedSize(false);

        ViewModelProviders.of(this)
                .get(AllPokemonCardsViewModel.class)
                .getApiCardList(context)
                .observe(this, new Observer<List<APICard>>() {
                    @Override
                    public void onChanged(List<APICard> apiCards) {
                        if (apiCards != null) {
                            apiRecyclerViewAdapter.addItems(apiCards);
                        }
                    }
                });
    }
}
