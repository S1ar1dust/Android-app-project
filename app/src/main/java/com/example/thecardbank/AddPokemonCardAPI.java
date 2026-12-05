package com.example.thecardbank;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;

import com.bumptech.glide.Glide;
import com.example.thecardbank.PokemonDB.APICard;
import com.example.thecardbank.PokemonDB.AppDatabase;
import com.example.thecardbank.PokemonDB.Energy;
import com.example.thecardbank.PokemonDB.Trainer;
import com.google.android.material.textfield.TextInputEditText;

import net.tcgdex.sdk.models.Card;
import net.tcgdex.sdk.TCGdex;
import net.tcgdex.sdk.models.CardResume;

import org.json.JSONArray;
import java.util.Arrays;
import java.util.List;

public class AddPokemonCardAPI extends Fragment {

    View view;
    TextInputEditText txtInputCardName;
    Button btnSearch;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_add_pokemon_card_a_p_i, container, false);
        return view;
    }// End of public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState)

    @Override
    public void onResume() {
        super.onResume();

        txtInputCardName = view.findViewById(R.id.addAPICardSearchbar);
        btnSearch = view.findViewById(R.id.btnAPISearchcard);
        final Card[] tmpCard = new Card[1];

        btnSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        var api = new TCGdex("en");
                        try {
                            var allPKMCards = api.fetchCards();
                            net.tcgdex.sdk.models.CardResume[] searchedCards = new CardResume[300];
                            int index = 0;

                            for (var cards:allPKMCards) {
                                if (cards.getName().toLowerCase().contains(txtInputCardName.getText().toString().toLowerCase())) {
                                    Log.d("Found Card", cards.getId() + " " + cards.getName() + " Set Num: ");
                                    String[] parseID = cards.getId().split("-");
                                    searchedCards[index] = cards;

                                    AppDatabase.getInstance(getContext())
                                            .apiCardDAO()
                                            .insert(new APICard(cards.getId(), cards.getName(), Integer.parseInt(parseID[1]), cards.getImage() + "/high.png"));

                                    index++;
                                }// End of if
                            }// End of for
                        } catch (Exception e){
                            Log.d("API Fetch Card Error", e.toString());
                        }// End of try catch
                    }// End of public void run()
                }).start();
            }// End of public void onClick(View v)
        });// End of btnSearch.setOnClickListener(new View.OnClickListener()

    }// End of public void onResume()
}// End of public class AddPokemonCardAPI extends Fragment