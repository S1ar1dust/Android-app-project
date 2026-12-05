package com.example.thecardbank.PokemonTCGRecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.thecardbank.PokemonCollectionFragment;
import com.example.thecardbank.PokemonDB.APICard;
import com.example.thecardbank.PokemonDB.AppDatabase;
import com.example.thecardbank.PokemonDB.Energy;
import com.example.thecardbank.PokemonDB.Pokemon;
import com.example.thecardbank.PokemonDB.Trainer;
import com.example.thecardbank.R;

import net.tcgdex.sdk.TCGdex;
import net.tcgdex.sdk.models.CardResume;

import java.util.List;

public class APIRecyclerViewAdapter extends RecyclerView.Adapter<APIRecyclerViewAdapter.ViewHolder> {
    public final List<APICard> apiCards;

    public String cardID;

    public APIRecyclerViewAdapter(List<APICard> apiCards) {
        this.apiCards = apiCards;
    }

    public void addItems(List<APICard> apiCards) {
        this.apiCards.clear();
        this.apiCards.addAll(apiCards);
        notifyDataSetChanged();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public View view;
        public APICard apiCard;
        public TextView txtAPICardName, txtAPICardSetNum;
        public ImageView imgAPICardImage;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            view = itemView;
            txtAPICardName = view.findViewById(R.id.recyclerAPICardName);
            txtAPICardSetNum = view.findViewById(R.id.recyclerAPICardSetNum);
            imgAPICardImage = view.findViewById(R.id.recyclerAPICardImage);
        }
    }

    @Override
    public APIRecyclerViewAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.api_cards_recycler_item, parent, false);
        return new APIRecyclerViewAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull APIRecyclerViewAdapter.ViewHolder holder, int position) {
        final APICard apiCard = apiCards.get(position);
        if (apiCard != null) {
            holder.txtAPICardName.setText(apiCard.getName());
            holder.txtAPICardSetNum.setText("Set Num: " + String.valueOf(apiCard.getSetnum()));

            Glide.with(holder.view.getContext())
                    .load(apiCard.getImageURL())
                    .placeholder(R.drawable.pokemon_tcg_logo)
                    .error(R.drawable.pokemon_tcg_logo)
                    .into(holder.imgAPICardImage);

            holder.view.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    //Toast.makeText(v.getContext(), apiCard.getAid(), Toast.LENGTH_SHORT).show();
                    new Thread(new Runnable() {
                        @Override
                        public void run() {
                            var api = new TCGdex("en");
                            try {
                                var selectCard = api.fetchCard(apiCard.getAid());
                                String[] setInfo = selectCard.getId().split("-");
                                Log.d("test", selectCard.getCategory());

                                if (selectCard.getCategory().equals("Pokemon")) {
                                    AppDatabase.getInstance(v.getContext())
                                            .pokemonDAO()
                                            .insert(new Pokemon(selectCard.getName(), selectCard.getHp(),
                                                    getElements(selectCard.getTypes()), getAtkAbility(selectCard.getAttacks(), selectCard.getAbilities()),
                                                    getWeaknessResistance(selectCard.getWeaknesses()), getWeaknessResistance(selectCard.getResistances()),
                                                    selectCard.getStage(), selectCard.getRetreat(), setInfo[0],
                                                    Integer.parseInt(setInfo[1]), "",
                                                    selectCard.getIllustrator(), selectCard.getRegulationMark(),
                                                    selectCard.getImage() + "/high.png"));

                                } else if (selectCard.getCategory().equals("Trainer")) {
                                    AppDatabase.getInstance(v.getContext())
                                            .trainerDAO()
                                            .insert(new Trainer(selectCard.getName(), selectCard.getTrainerType(),
                                                    selectCard.getEffect(), setInfo[0], Integer.parseInt(setInfo[1]),
                                                    selectCard.getRarity(), selectCard.getRegulationMark(),
                                                    selectCard.getIllustrator(), selectCard.getImage() + "/high.png"));

                                } else if (selectCard.getCategory().equals("Energy")) {
                                    AppDatabase.getInstance(v.getContext())
                                            .energyDAO()
                                            .insert(new Energy(selectCard.getName(), selectCard.getEnergyType(),
                                                    getElements(selectCard.getTypes()), selectCard.getEffect(),
                                                    setInfo[0], Integer.parseInt(setInfo[1]), selectCard.getRarity(),
                                                    selectCard.getRegulationMark(), selectCard.getImage() + "/high.png"));

                                } else {
                                    Log.d("Card Category Error", "Invalid card category selected");
                                }// End of else

                                AppDatabase.getInstance(v.getContext())
                                    .apiCardDAO()
                                    .deleteAll();

                                AppCompatActivity activity = (AppCompatActivity) v.getContext();
                                activity.getSupportFragmentManager()
                                        .beginTransaction()
                                        .replace(R.id.main_Fragment, new PokemonCollectionFragment())
                                        .commit();
                            } catch (Exception e){
                                Log.d("API Fetch Card Error", e.toString());
                            }// End of try catch
                        }// End of public void run()
                    }).start();
                }// End of public void onClick(View v)
            });// End of holder.view.setOnClickListener(new View.OnClickListener()
        }// End of if
    }// End of public void onBindViewHolder(@NonNull APIRecyclerViewAdapter.ViewHolder holder, int position)

    @Override
    public int getItemCount() {
        return apiCards.size();
    }// End of public int getItemCount()

    public String getElements(List<String> elementList) {
        // Turn element to a string
        String selectedElements = "";
        int index = 0;

        if (elementList != null) {
            for (var type:elementList) {
                if (index == elementList.size() - 1) {
                    selectedElements += elementList.get(index);
                } else {
                    selectedElements += elementList.get(index) + ", ";
                }// End of if else

                index++;
            }// End of for
        }// End of if

        return selectedElements;
    }// End of public String getElements(List<String> elementList)

    public String getAtkAbility(List<net.tcgdex.sdk.models.subs.CardAttack> attacks, List<net.tcgdex.sdk.models.subs.CardAbility> abilities) {
        String pkmAttacks = "";
        String pkmAbilities = "";
        int index = 0;

        if (attacks != null || attacks.size() != 0) {
            // Get all pokemon attack(s)
            for (var attack:attacks) {
                if (index == attacks.size() - 1) {
                    // Get attack cost(s)
                    String atkCosts = "";
                    int costIndex = 0;

                    if (attack.getCost() != null) {
                        for (var costs:attack.getCost()) {
                            if (costIndex == attack.getCost().size() - 1) {
                                atkCosts += costs;
                            } else {
                                atkCosts += costs + ", ";
                            }// End of if else

                            costIndex++;
                        }// End of for
                    }// End of if

                    pkmAttacks += atkCosts + " " + attack.getName() + " " + attack.getEffect() + " " + attack.getDamage();
                } else {
                    // Get attack cost(s)
                    String atkCosts = "";
                    int costIndex = 0;

                    if (attack.getCost() != null) {
                        for (var costs:attack.getCost()) {
                            if (costIndex == attack.getCost().size() - 1) {
                                atkCosts += costs;
                            } else {
                                atkCosts += costs + ", ";
                            }// End of if else

                            costIndex++;
                        }// End of for
                    }// End of if

                    pkmAttacks += atkCosts + " " + attack.getName() + " " + attack.getEffect() + " " + attack.getDamage() + ", ";
                }// End of if else

                index++;
            }// End of for
        }// End of if

        if (abilities != null) {
            // Get all pokemon abilities
            index = 0;
            for (var ability:abilities) {
                if (index == abilities.size() - 1) {
                    pkmAbilities += ability.getType() + " " + ability.getName() + " " + ability.getEffect();
                } else {
                    pkmAbilities += ability.getType() + " " + ability.getName() + " " + ability.getEffect() + ", ";
                }// End of if else

                index++;
            }// End of for
        }// End of if

        return pkmAttacks + ", " + pkmAbilities;
    }// End of public String getAtkAbility(List<net.tcgdex.sdk.models.subs.CardAttack> attacks, List<net.tcgdex.sdk.models.subs.CardAbility> abilities)

    public String getWeaknessResistance(List<net.tcgdex.sdk.models.subs.CardWeakRes> weakRes) {
        String weaknessResistance = "";
        int index = 0;

        if (weakRes != null) {
            for(var item:weakRes) {
                if (index == weakRes.size() - 1) {
                    weaknessResistance += item.getType() + " " + item.getValue();
                } else {
                    weaknessResistance += item.getType() + " " + item.getValue() + ", ";
                }// End of if else

                index++;
            }// End of for
        }// End of if

        return weaknessResistance;
    }// End of

}// End of public class APIRecyclerViewAdapter extends RecyclerView.Adapter<APIRecyclerViewAdapter.ViewHolder>
