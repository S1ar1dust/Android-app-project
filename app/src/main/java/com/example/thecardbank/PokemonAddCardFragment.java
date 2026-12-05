package com.example.thecardbank;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

public class PokemonAddCardFragment extends Fragment {

    View view;
    private Button btnApiAddCard, btnManualPokemon, btnManualTrainer, btnManualEnergy, btnAddCardReturn;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_pokemon_add_card, container, false);
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();

        btnApiAddCard = (Button) view.findViewById(R.id.btnAddPokeCardAuto);
        btnManualPokemon = (Button) view.findViewById(R.id.btnAddPokemonManual);
        btnManualTrainer = (Button) view.findViewById(R.id.btnAddTrainerManual);
        btnManualEnergy = (Button) view.findViewById(R.id.btnAddEnergyManual);
        btnAddCardReturn = (Button) view.findViewById(R.id.btnAddCardReturn);

        btnApiAddCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentManager fm;
                fm = getActivity().getSupportFragmentManager();

                fm.beginTransaction()
                        .replace(R.id.main_Fragment, new AddPokemonCardAPI())
                        .commit();
            }
        });

        btnManualPokemon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentManager fm;
                fm = getActivity().getSupportFragmentManager();

                fm.beginTransaction()
                        .replace(R.id.main_Fragment, new AddPokemon())
                        .commit();
            }
        });

        btnManualTrainer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentManager fm;
                fm = getActivity().getSupportFragmentManager();

                fm.beginTransaction()
                        .replace(R.id.main_Fragment, new AddTrainer())
                        .commit();
            }
        });

        btnManualEnergy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentManager fm;
                fm = getActivity().getSupportFragmentManager();

                fm.beginTransaction()
                        .replace(R.id.main_Fragment, new AddEnergy())
                        .commit();
            }
        });

        btnAddCardReturn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentManager fm;
                fm = getActivity().getSupportFragmentManager();

                fm.beginTransaction()
                        .replace(R.id.main_Fragment, new PokemonCollectionFragment())
                        .commit();
            }
        });
    }
}