package com.example.thecardbank.PokemonTCGRecyclerView;

import static androidx.appcompat.content.res.AppCompatResources.getDrawable;

import android.app.Dialog;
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
import com.example.thecardbank.PokemonDB.Energy;
import com.example.thecardbank.R;

import java.util.List;

public class EnergyRecyclerViewAdapter extends RecyclerView.Adapter<EnergyRecyclerViewAdapter.ViewHolder> {

    public final List<Energy> energiesList;

    public EnergyRecyclerViewAdapter(List<Energy> energies) {
        this.energiesList = energies;
    }

    public void addItems(List<Energy> energies) {
        this.energiesList.clear();
        this.energiesList.addAll(energies);
        notifyDataSetChanged();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public View view;
        public Energy energy;
        public TextView txtEnergyName;
        public ImageView imgEnergyImage;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            view = itemView;
            txtEnergyName = view.findViewById(R.id.recyclerEnergyCardName);
            imgEnergyImage = view.findViewById(R.id.recyclerEnergyCardImage);
        }
    }

    @Override
    public EnergyRecyclerViewAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.energy_recycler_item, parent, false);
        return new EnergyRecyclerViewAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EnergyRecyclerViewAdapter.ViewHolder holder, int position) {
        final Energy energy = energiesList.get(position);
        if (energy != null) {
            holder.txtEnergyName.setText(energy.getName());

            Glide.with(holder.view.getContext())
                    .load(energy.getImageURL())
                    .placeholder(R.drawable.pokemon_tcg_logo)
                    .error(R.drawable.pokemon_tcg_logo)
                    .into(holder.imgEnergyImage);

            holder.view.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Dialog dialog = new Dialog(v.getContext());
                    dialog.setContentView(R.layout.custom_dialog_energy);
                    dialog.getWindow().setLayout(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                    dialog.getWindow().setBackgroundDrawable(getDrawable(v.getContext(), R.drawable.custom_dialog_bg));

                    ImageView dialogEnergyImage = dialog.findViewById(R.id.customDialogEnergyImg);
                    TextView dialogEnergyName = dialog.findViewById(R.id.customDialogEnergyName);
                    TextView dialogEnergyType = dialog.findViewById(R.id.customDialogEnergyType);
                    TextView dialogEnergyElement = dialog.findViewById(R.id.customDialogEnergyElement);
                    TextView dialogEnergyRarity = dialog.findViewById(R.id.customDialogEnergyRarity);
                    TextView dialogEnergySetSetNum = dialog.findViewById(R.id.customDialogEnergySetSetNum);
                    TextView dialogEnergyRegMark = dialog.findViewById(R.id.customDialogEnergyRegMark);
                    TextView dialogEnergyText = dialog.findViewById(R.id.customDialogEnergyText);
                    Button dialogBtnDelete = dialog.findViewById(R.id.customDialogEnergyBtnDelete);
                    Button dialogBtnExit = dialog.findViewById(R.id.customDialogEnergyBtnExit);

                    Glide.with(holder.view.getContext())
                            .load(energy.getImageURL())
                            .placeholder(R.drawable.pokemon_tcg_logo)
                            .error(R.drawable.pokemon_tcg_logo)
                            .into(dialogEnergyImage);

                    dialogEnergyName.setText("Name: " + energy.getName());
                    dialogEnergyType.setText("Card Type: " + energy.getType());
                    dialogEnergyElement.setText("Element: " + energy.getElement());
                    dialogEnergyRarity.setText("Rarity: " + energy.getRarity());
                    dialogEnergySetSetNum.setText("Set: " + energy.getSet() + ", " + energy.getSetnum());
                    dialogEnergyRegMark.setText("Regulation Mark: " + energy.getRegmark());
                    dialogEnergyText.setText(energy.getText());

                    dialogBtnDelete.setOnClickListener(v1 -> {
                        new Thread(new Runnable() {
                            @Override
                            public void run() {
                                AppDatabase.getInstance(v.getContext())
                                        .energyDAO()
                                        .delete(energy);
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
        return energiesList.size();
    }




}
