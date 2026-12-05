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
import com.example.thecardbank.PokemonDB.Trainer;
import com.example.thecardbank.R;

import java.util.List;

public class TrainerRecyclerViewAdapter extends RecyclerView.Adapter<TrainerRecyclerViewAdapter.ViewHolder> {

    public final List<Trainer> trainersList;

    public TrainerRecyclerViewAdapter(List<Trainer> trainers) {
        this.trainersList = trainers;
    }

    public void addItems(List<Trainer> trainers) {
        this.trainersList.clear();
        this.trainersList.addAll(trainers);
        notifyDataSetChanged();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public View view;
        public Trainer trainer;
        public TextView txtTrainerName, txtTrainerType;
        public ImageView imgTrainerImage;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            view = itemView;
            txtTrainerName = view.findViewById(R.id.recyclerTrainerCardName);
            txtTrainerType = view.findViewById(R.id.recyclerTrainerCardType);
            imgTrainerImage = view.findViewById(R.id.recyclerTrainerCardImage);
        }
    }

    @Override
    public TrainerRecyclerViewAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.trainer_recycler_item, parent, false);
        return new TrainerRecyclerViewAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TrainerRecyclerViewAdapter.ViewHolder holder, int position) {
        final Trainer trainer = trainersList.get(position);
        if (trainer != null) {
            holder.txtTrainerName.setText(trainer.getName());
            holder.txtTrainerType.setText(trainer.getType());

            Glide.with(holder.view.getContext())
                    .load(trainer.getImageURL())
                    .placeholder(R.drawable.pokemon_tcg_logo)
                    .error(R.drawable.pokemon_tcg_logo)
                    .into(holder.imgTrainerImage);

            holder.view.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Dialog dialog = new Dialog(v.getContext());
                    dialog.setContentView(R.layout.custom_dialog_trainer);
                    dialog.getWindow().setLayout(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                    dialog.getWindow().setBackgroundDrawable(getDrawable(v.getContext(), R.drawable.custom_dialog_bg));

                    ImageView dialogTrainerImage = dialog.findViewById(R.id.customDialogTrainerImg);
                    TextView dialogTrainerName = dialog.findViewById(R.id.customDialogTrainerName);
                    TextView dialogTrainerType = dialog.findViewById(R.id.customDialogTrainerType);
                    TextView dialogTrainerSetSetNum = dialog.findViewById(R.id.customDialogTrainerSetSetNum);
                    TextView dialogTrainerRegMark = dialog.findViewById(R.id.customDialogTrainerRegMark);
                    TextView dialogTrainerRarity = dialog.findViewById(R.id.customDialogTrainerRarity);
                    TextView dialogTrainerArtist = dialog.findViewById(R.id.customDialogTrainerArtist);
                    TextView dialogTrainerText = dialog.findViewById(R.id.customDialogTrainerText);
                    Button dialogBtnDelete = dialog.findViewById(R.id.customDialogTrainerBtnDelete);
                    Button dialogBtnExit = dialog.findViewById(R.id.customDialogTrainerBtnExit);

                    Glide.with(holder.view.getContext())
                            .load(trainer.getImageURL())
                            .placeholder(R.drawable.pokemon_tcg_logo)
                            .error(R.drawable.pokemon_tcg_logo)
                            .into(dialogTrainerImage);

                    dialogTrainerName.setText("Name: " + trainer.getName());
                    dialogTrainerType.setText("Card Type: " + trainer.getType());
                    dialogTrainerSetSetNum.setText("Set: " + trainer.getSet() + ", " + trainer.getSetnum());
                    dialogTrainerRegMark.setText("Regulation Mark: " + trainer.getRegmark());
                    dialogTrainerRarity.setText("Rarity: " + trainer.getRarity());
                    dialogTrainerArtist.setText("Artist: " + trainer.getArtist());
                    dialogTrainerText.setText(trainer.getText());

                    dialogBtnDelete.setOnClickListener(v1 -> {
                        new Thread(new Runnable() {
                            @Override
                            public void run() {
                                AppDatabase.getInstance(v.getContext())
                                        .trainerDAO()
                                        .delete(trainer);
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
        return trainersList.size();
    }
}
