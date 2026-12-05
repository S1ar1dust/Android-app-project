package com.example.thecardbank;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

public class PokemonCollectionFragment extends Fragment {

    private Button btnAddCard;

    View view;
    
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.pokemon_fragment_collection, container, false);
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();

        btnAddCard = (Button) view.findViewById(R.id.pkmnCollection_btnAddCard);

        btnAddCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentManager fm;
                fm = getActivity().getSupportFragmentManager();

                fm.beginTransaction()
                        .replace(R.id.main_Fragment, new PokemonAddCardFragment())
                        .commit();
            }
        });
    }
}