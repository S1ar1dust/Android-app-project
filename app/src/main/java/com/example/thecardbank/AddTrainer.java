package com.example.thecardbank;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import com.example.thecardbank.PokemonDB.AppDatabase;
import com.example.thecardbank.PokemonDB.Trainer;
import com.google.android.material.textfield.TextInputEditText;

import org.w3c.dom.Text;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class AddTrainer extends Fragment {

    private TextInputEditText txtName, txtText, txtSet, txtSetNum, txtArtist, txtImage;
    private Spinner spnType, spnRarity, spnRegMark;
    private Button btnCancel, btnSave;
    View view;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_add_trainer, container, false);

        // All Spinner data
        ArrayList<String> spnTypeData = new ArrayList<String>(Arrays.asList(
                "Select a card type", "Supporter", "Stadium", "Pokemon Tool", "Item"));
        ArrayList<String> spnRarityData = new ArrayList<String>(Arrays.asList(
                "Select a rarity", "Common", "Uncommon", "Rare", "Holofoil Rare", "Shiny Rare",
                "Double Rare", "Ultra Rare", "Secret Rare", "Illustration Rare",
                "Special Illustration Rare", "Hyper Rare", "Promo"));
        ArrayList<String> spnRegMarkData = new ArrayList<String>(Arrays.asList(
                "Select a regulation mark", "D", "E", "F", "G", "H", "I", "None"));

        spnType = (Spinner) view.findViewById(R.id.AddTrainerType);
        spnRarity = (Spinner) view.findViewById(R.id.AddTrainerRarity);
        spnRegMark = (Spinner) view.findViewById(R.id.AddTrainerRegMark);

        // Adding spinner data to spinners
        ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(getContext(), android.R.layout.simple_spinner_item, spnTypeData);
        spnType.setAdapter(arrayAdapter);
        arrayAdapter = new ArrayAdapter<String>(getContext(), android.R.layout.simple_spinner_item, spnRarityData);
        spnRarity.setAdapter(arrayAdapter);
        arrayAdapter = new ArrayAdapter<String>(getContext(), android.R.layout.simple_spinner_item, spnRegMarkData);
        spnRegMark.setAdapter(arrayAdapter);

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();

        txtName = (TextInputEditText) view.findViewById(R.id.AddTrainerName);
        txtText = (TextInputEditText) view.findViewById(R.id.AddTrainerText);
        txtSet = (TextInputEditText) view.findViewById(R.id.AddTrainerSet);
        txtSetNum = (TextInputEditText) view.findViewById(R.id.AddTrainerSetNum);
        txtArtist = (TextInputEditText) view.findViewById(R.id.AddTrainerArtist);
        txtImage = (TextInputEditText) view.findViewById(R.id.AddTrainerImage);

        spnType = (Spinner) view.findViewById(R.id.AddTrainerType);
        spnRarity = (Spinner) view.findViewById(R.id.AddTrainerRarity);
        spnRegMark = (Spinner) view.findViewById(R.id.AddTrainerRegMark);

        btnCancel = (Button) view.findViewById(R.id.AddTrainerBtnCancel);
        btnSave = (Button) view.findViewById(R.id.AddTrainerBtnAdd);

        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentManager fm;
                fm = getActivity().getSupportFragmentManager();

                fm.beginTransaction()
                        .replace(R.id.main_Fragment, new PokemonCollectionFragment())
                        .commit();
            }// End of public void onClick(View v)
        });// End of btnCancel.setOnClickListener(new View.OnClickListener()

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validateForm()) {
                    return;
                }

                final String tName = txtName.getText().toString();
                final String tType = spnType.getSelectedItem().toString();
                final String tText = txtText.getText().toString();
                final String tSet = txtSet.getText().toString();
                final int tSetNum = Integer.valueOf(txtSetNum.getText().toString());

                String tempRarity = "";
                if (spnRarity.getSelectedItem() != "Select a rarity") {
                    tempRarity = spnRarity.getSelectedItem().toString();
                }// End of if
                final String tRarity = tempRarity;

                String tempRegMark = "";
                if (spnRegMark.getSelectedItem() != "Select a regulation mark") {
                    tempRegMark = spnRegMark.getSelectedItem().toString();
                }// End of if
                final String tRegMark = tempRegMark;

                String tempArtist = "";
                if (!txtArtist.getText().toString().isEmpty() || txtArtist.getText() != null) {
                    tempArtist = txtArtist.getText().toString();
                }// End of if
                final String tArtist = tempArtist;

                final String tImage = txtImage.getText().toString();

                txtName.setText("");
                txtText.setText("");
                txtSet.setText("");
                txtSetNum.setText("");
                txtArtist.setText("");
                txtImage.setText("");
                spnType.setSelection(0);
                spnRarity.setSelection(0);
                spnRegMark.setSelection(0);

                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        AppDatabase.getInstance(getContext())
                                .trainerDAO()
                                .insert(new Trainer(tName, tType, tText, tSet, tSetNum, tRarity, tRegMark, tArtist, tImage));
                        /*
                        List<Trainer> trainers = AppDatabase.getInstance(getContext())
                                .trainerDAO()
                                .getAll();

                        Log.d("Start", "---------------------------------------");
                        for (Trainer t:trainers) {
                            Log.d("Trainer ", t.toString());
                        }
                        Log.d("Start", "---------------------------------------");
                        */
                    }// End of public void run()
                }).start();

                FragmentManager fm;
                fm = getActivity().getSupportFragmentManager();

                fm.beginTransaction()
                        .replace(R.id.main_Fragment, new PokemonCollectionFragment())
                        .commit();
            }// End of public void onClick(View v)
        });

    }// End of public void onResume()

    public boolean isNumeric(String isNumString) {
        int tempNum;
        try {
            tempNum = Integer.parseInt(isNumString);
            return false;
        } catch (Exception e) {
            return true;
        }// End of try catch
    }// End of public boolean isNumeric(String isNumString)

    private boolean validateForm() {
        String errorMessage = "";

        if (txtName.getText().toString().isEmpty() || txtName.getText() == null) {
            errorMessage += "Name must not be null or empty\n";
        }// End of if

        if (spnType.getSelectedItem() == "Select a card type") {
            errorMessage += "Must select a trainer card type\n";
        }// End of if

        if (txtText.getText().toString().isEmpty() || txtText.getText() == null) {
            errorMessage += "Card text must not be null or empty\n";
        }// End of if

        if (txtSet.getText().toString().isEmpty() || txtSet.getText() == null) {
            errorMessage += "Set must not be null or empty\n";
        }// End of if

        if (txtSetNum.getText().toString().isEmpty() || txtSetNum.getText() == null) {
            errorMessage += "Set card number must not be null or empty\n";
        }// End of if
        if (isNumeric(txtSetNum.getText().toString())) {
            errorMessage += "Set card number must be numeric\n";
        }// End of if

        if (txtImage.getText().toString().isEmpty() || txtImage.getText() == null) {
            errorMessage += "Image URL must not be null or empty\n";
        }// End of if

        if (errorMessage.isEmpty()) {
            return false;
        } else {
            AlertDialog dialog = errorDialog(errorMessage);
            dialog.show();
            return true;
        }// End of if else
    }// End of private boolean validateForm()

    AlertDialog errorDialog(String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setMessage(message);
        builder.setPositiveButton("Continue", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
            }
        });
        return builder.create();
    }
}