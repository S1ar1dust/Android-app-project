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
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

import com.example.thecardbank.PokemonDB.AppDatabase;
import com.example.thecardbank.PokemonDB.Energy;
import com.example.thecardbank.PokemonDB.Trainer;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AddEnergy extends Fragment {

    private TextInputEditText txtName, txtText, txtSet, txtSetNum, txtImage;
    private Spinner spnType, spnElements, spnRarity, spnRegMark;
    private Button btnCancel, btnSave;
    View view;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_add_energy, container, false);

        // All Spinner data
        ArrayList<String> spnTypeData = new ArrayList<String>(Arrays.asList(
                "Select a card type", "Basic", "Special"));
        ArrayList<String> spnElementsData = new ArrayList<String>(Arrays.asList(
                "Select an element", "Grass", "Fire", "Water", "Lightning", "Psychic" , "Fighting",
                "Darkness", "Metal", "Fairy", "Multi-Element", "Colorless"));
        ArrayList<String> spnRarityData = new ArrayList<String>(Arrays.asList(
                "Select a rarity", "Common", "Uncommon", "Rare", "Holofoil Rare", "Shiny Rare",
                "Double Rare", "Ultra Rare", "Secret Rare", "Illustration Rare",
                "Special Illustration Rare", "Hyper Rare", "Promo", "None"));
        ArrayList<String> spnRegMarkData = new ArrayList<String>(Arrays.asList(
                "Select a regulation mark", "D", "E", "F", "G", "H", "I", "None"));

        spnType = (Spinner) view.findViewById(R.id.AddEnergyType);
        spnElements = (Spinner) view.findViewById(R.id.AddEnergyElement);
        spnRarity = (Spinner) view.findViewById(R.id.AddEnergyRarity);
        spnRegMark = (Spinner) view.findViewById(R.id.AddEnergyRegMark);

        // Adding spinner data to spinners
        ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(getContext(), android.R.layout.simple_spinner_item, spnTypeData);
        spnType.setAdapter(arrayAdapter);
        arrayAdapter = new ArrayAdapter<String>(getContext(), android.R.layout.simple_spinner_item, spnElementsData);
        spnElements.setAdapter(arrayAdapter);
        arrayAdapter = new ArrayAdapter<String>(getContext(), android.R.layout.simple_spinner_item, spnRarityData);
        spnRarity.setAdapter(arrayAdapter);
        arrayAdapter = new ArrayAdapter<String>(getContext(), android.R.layout.simple_spinner_item, spnRegMarkData);
        spnRegMark.setAdapter(arrayAdapter);

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();

        txtName = (TextInputEditText) view.findViewById(R.id.AddEnergyName);
        txtText = (TextInputEditText) view.findViewById(R.id.AddEnergyText);
        txtSet = (TextInputEditText) view.findViewById(R.id.AddEnergySet);
        txtSetNum = (TextInputEditText) view.findViewById(R.id.AddEnergySetNum);
        txtImage = (TextInputEditText) view.findViewById(R.id.AddEnergyImage);

        spnType = (Spinner) view.findViewById(R.id.AddEnergyType);
        spnElements = (Spinner) view.findViewById(R.id.AddEnergyElement);
        spnRarity = (Spinner) view.findViewById(R.id.AddEnergyRarity);
        spnRegMark = (Spinner) view.findViewById(R.id.AddEnergyRegMark);

        btnCancel = (Button) view.findViewById(R.id.AddEnergyBtnCancel);
        btnSave = (Button) view.findViewById(R.id.AddEnergyBtnAdd);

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

                // Initialize all data and insert blank slots if a not required was inputed
                final String eName = txtName.getText().toString();
                final String eElements = spnElements.getSelectedItem().toString();
                final String eType = spnType.getSelectedItem().toString();

                String tempText = "";
                if (!txtText.getText().toString().isEmpty() || txtText.getText() != null) {
                    tempText = txtText.getText().toString();
                }// End of if
                final String eText = tempText;

                String tempSet = "";
                if (!txtSet.getText().toString().isEmpty() || txtSet.getText() != null) {
                    tempSet  = txtSet.getText().toString();
                }// End of if
                final String eSet = tempSet ;

                int tempSetNum = -1;
                if (!txtSetNum.getText().toString().isEmpty() || txtSetNum.getText() != null) {
                    if (!isNumeric(txtSetNum.getText().toString())) {
                        tempSetNum = Integer.valueOf(txtSetNum.getText().toString());
                    }// End of if
                }// End of if
                final int eSetNum = tempSetNum;

                String tempRarity = "";
                if (spnRarity.getSelectedItem() != "Select a rarity") {
                    tempRarity = spnRarity.getSelectedItem().toString();
                }// End of if
                final String eRarity = tempRarity;

                String tempRegMark = "";
                if (spnRegMark.getSelectedItem() != "Select a regulation mark") {
                    tempRegMark = spnRegMark.getSelectedItem().toString();
                }// End of if
                final String eRegMark = tempRegMark;

                final String eImage = txtImage.getText().toString();

                txtName.setText("");
                txtText.setText("");
                txtSet.setText("");
                txtSetNum.setText("");
                txtImage.setText("");
                spnType.setSelection(0);
                spnElements.setSelection(0);
                spnRarity.setSelection(0);
                spnRegMark.setSelection(0);

                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        AppDatabase.getInstance(getContext())
                                .energyDAO()
                                .insert(new Energy(eName, eType, eElements, eText, eSet, eSetNum, eRarity, eRegMark, eImage));
                        /*
                        List<Energy> energies = AppDatabase.getInstance(getContext())
                                .energyDAO()
                                .getAll();

                        Log.d("Start", "---------------------------------------");
                        for (Energy e:energies) {
                            Log.d("Energy ", e.toString());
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
        });// End of btnSave.setOnClickListener(new View.OnClickListener()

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
            errorMessage += "Must select an energy card type\n";
        }// End of if

        if (spnElements.getSelectedItem() == "Select an element") {
            errorMessage += "Must select an element\n";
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