package com.example.thecardbank.PokemonTCGRecyclerView;

import static androidx.appcompat.content.res.AppCompatResources.getDrawable;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.thecardbank.PokemonDB.AppDatabase;
import com.example.thecardbank.PokemonDB.Pokemon;
import com.example.thecardbank.R;

import java.util.List;

public class PokemonRecyclerViewAdapter extends RecyclerView.Adapter<PokemonRecyclerViewAdapter.ViewHolder> {

    public final List<Pokemon> pokemonsList;

    public PokemonRecyclerViewAdapter(List<Pokemon> pokemons) {
        this.pokemonsList = pokemons;
    }

    public void addItems(List<Pokemon> pokemons) {
        this.pokemonsList.clear();
        this.pokemonsList.addAll(pokemons);
        notifyDataSetChanged();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public View view;
        public Pokemon pokemon;
        public TextView txtPokemonName, txtPokemonHP;
        public ImageView imgPokemonImage;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            view = itemView;
            txtPokemonName = view.findViewById(R.id.recyclerPokemonCardName);
            txtPokemonHP = view.findViewById(R.id.recyclerPokemonCardHP);
            imgPokemonImage = view.findViewById(R.id.recyclerPokemonCardImage);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.pokemon_recycler_item, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        final Pokemon pokemon = pokemonsList.get(position);
        if (pokemon != null) {
            holder.txtPokemonName.setText(pokemon.getName());
            holder.txtPokemonHP.setText("HP: " + String.valueOf(pokemon.getHp()));

            Glide.with(holder.view.getContext())
                    .load(pokemon.getImageURL())
                    .placeholder(R.drawable.pokemon_tcg_logo)
                    .error(R.drawable.pokemon_tcg_logo)
                    .into(holder.imgPokemonImage);

            holder.view.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Dialog dialog = new Dialog(v.getContext());
                    dialog.setContentView(R.layout.custom_dialog_pokemon);
                    dialog.getWindow().setLayout(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                    dialog.getWindow().setBackgroundDrawable(getDrawable(v.getContext(), R.drawable.custom_dialog_bg));

                    ImageView dialogPokemonImage = dialog.findViewById(R.id.customDialogPokemonImg);
                    TextView dialogPokemonName = dialog.findViewById(R.id.customDialogPokemonName);
                    TextView dialogPokemonType = dialog.findViewById(R.id.customDialogPokemonType);
                    TextView dialogPokemonElement = dialog.findViewById(R.id.customDialogPokemonElement);
                    TextView dialogPokemonHP = dialog.findViewById(R.id.customDialogPokemonHP);
                    TextView dialogPokemonWeakness = dialog.findViewById(R.id.customDialogPokemonWeakness);
                    TextView dialogPokemonResistance = dialog.findViewById(R.id.customDialogPokemonResistance);
                    TextView dialogPokemonRetreat = dialog.findViewById(R.id.customDialogPokemonRetreat);
                    TextView dialogPokemonRarity = dialog.findViewById(R.id.customDialogPokemonRarity);
                    TextView dialogPokemonSetSetNum = dialog.findViewById(R.id.customDialogPokemonSetSetNum);
                    TextView dialogPokemonRegMark = dialog.findViewById(R.id.customDialogPokemonRegMark);
                    TextView dialogPokemonText = dialog.findViewById(R.id.customDialogPokemonText);
                    Button dialogBtnDelete = dialog.findViewById(R.id.customDialogPokemonBtnDelete);
                    Button dialogBtnExit = dialog.findViewById(R.id.customDialogPokemonBtnExit);

                    Glide.with(holder.view.getContext())
                            .load(pokemon.getImageURL())
                            .placeholder(R.drawable.pokemon_tcg_logo)
                            .error(R.drawable.pokemon_tcg_logo)
                            .into(dialogPokemonImage);

                    dialogPokemonName.setText("Name: " + pokemon.getName());
                    dialogPokemonType.setText("Card Type: " + pokemon.getType());
                    dialogPokemonElement.setText("Element(s): " + pokemon.getElements());
                    dialogPokemonHP.setText("HP: " + pokemon.getHp());
                    dialogPokemonWeakness.setText("Weakness: " + pokemon.getWeakness());
                    dialogPokemonResistance.setText("Resistance: " + pokemon.getResistance());
                    dialogPokemonRetreat.setText("Retreat Cost: " + pokemon.getRetreat());
                    dialogPokemonRarity.setText("Rarity: " + pokemon.getRarity());
                    dialogPokemonSetSetNum.setText("Set: " + pokemon.getSet() + ", " + pokemon.getSetnum());
                    dialogPokemonRegMark.setText("Regulation Mark: " + pokemon.getRegmark());
                    dialogPokemonText.setText(pokemon.getAttackabilites());

                    dialogBtnDelete.setOnClickListener(v1 -> {
                        new Thread(new Runnable() {
                            @Override
                            public void run() {
                                AppDatabase.getInstance(v.getContext())
                                        .pokemonDAO()
                                        .delete(pokemon);
                            }
                        }).start();

                        dialog.dismiss();
                    });

                    dialogBtnExit.setOnClickListener(v1 -> {
                        dialog.dismiss();
                    });

                    dialog.setCancelable(false);
                    dialog.show();
                }
            });
        }
    }

    @Override
    public int getItemCount() {
        return pokemonsList.size();
    }
}
