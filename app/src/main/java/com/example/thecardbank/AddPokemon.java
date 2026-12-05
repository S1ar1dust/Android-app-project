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
import android.widget.CheckBox;
import android.widget.Spinner;

import com.example.thecardbank.PokemonDB.AppDatabase;
import com.example.thecardbank.PokemonDB.Pokemon;
import com.example.thecardbank.PokemonDB.Trainer;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AddPokemon extends Fragment {

    private TextInputEditText txtName, txtHP, txtAtkAbility, txtSet, txtSetNum, txtArtist, txtImage;
    private CheckBox chkbxGrass, chkbxFire, chkbxWater, chkbxLightning, chkbxFighting, chkbxPsychic, chkbxDarkness,
    chkbxMetal, chkbxDragon, chkbxFairy, chkbxColorless;
    private Spinner spnType, spnWeakness, spnResistance, spnRetreat, spnRarity, spnRegMark;
    private Button btnCancel, btnSave;

    View view;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_add_pokemon, container, false);

        // All Spinner data
        ArrayList<String> spnTypeData = new ArrayList<String>(Arrays.asList(
                "Select a card type", "Basic", "Stage 1", "Stage 2", "ex", "EX", "GX", "Mega", "TAG TEAM",
                "V", "VMAX", "V-UNION", "VSTAR", "Tera", "LV.X", "SP", "Legend", "BREAK", "Restored"));
        ArrayList<String> spnWeaknessData = new ArrayList<String>(Arrays.asList(
                "Select an element weakness", "Grass", "Fire", "Water", "Lightning", "Fighting",
                "Psychic", "Darkness", "Metal", "Dragon", "Fairy", "Colorless", "None"));
        ArrayList<String> spnResistanceData = new ArrayList<String>(Arrays.asList(
                "Select an element resistance", "Grass", "Fire", "Water", "Lightning", "Fighting",
                "Psychic", "Darkness", "Metal", "Dragon", "Fairy", "Colorless", "None"));
        ArrayList<String> spnRetreatData = new ArrayList<String>(Arrays.asList(
                "Select a retreat cost", "1", "2", "3", "4", "5", "None"));
        ArrayList<String> spnRarityData = new ArrayList<String>(Arrays.asList(
                "Select a rarity", "Common", "Uncommon", "Rare", "Holofoil Rare",
                "Holofoil Rare EX", "Holofoil Rare GX", "Holofoil Rare Lv.X", "Prime Rare", "LEGEND Rare",
                "Ultra Rare", "Double Rare", "ACE SPEC Rare", "BREAK Rare", "Amazing Rare", "Radiant Rare",
                "Illustration Rare", "Special Illustration Rare", "Shiny Rare", "Shiny Ultra Rare", "Hyper Rare",
                "Secret Rare", "Promo"));
        ArrayList<String> spnRegMarkData = new ArrayList<String>(Arrays.asList(
                "Select a regulation mark", "D", "E", "F", "G", "H", "I", "None"));

        spnType = (Spinner) view.findViewById(R.id.AddPokemonType);
        spnWeakness = (Spinner) view.findViewById(R.id.AddPokemonWeakness);
        spnResistance = (Spinner) view.findViewById(R.id.AddPokemonResistance);
        spnRetreat = (Spinner) view.findViewById(R.id.AddPokemonRetreat);
        spnRarity = (Spinner) view.findViewById(R.id.AddPokemonRarity);
        spnRegMark = (Spinner) view.findViewById(R.id.AddPokemonRegMark);

        // Adding spinner data to spinners
        ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(getContext(), android.R.layout.simple_spinner_item, spnTypeData);
        spnType.setAdapter(arrayAdapter);
        arrayAdapter = new ArrayAdapter<String>(getContext(), android.R.layout.simple_spinner_item, spnWeaknessData);
        spnWeakness.setAdapter(arrayAdapter);
        arrayAdapter = new ArrayAdapter<String>(getContext(), android.R.layout.simple_spinner_item, spnResistanceData);
        spnResistance.setAdapter(arrayAdapter);
        arrayAdapter = new ArrayAdapter<String>(getContext(), android.R.layout.simple_spinner_item, spnRetreatData);
        spnRetreat.setAdapter(arrayAdapter);
        arrayAdapter = new ArrayAdapter<String>(getContext(), android.R.layout.simple_spinner_item, spnRarityData);
        spnRarity.setAdapter(arrayAdapter);
        arrayAdapter = new ArrayAdapter<String>(getContext(), android.R.layout.simple_spinner_item, spnRegMarkData);
        spnRegMark.setAdapter(arrayAdapter);

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();

        txtName = (TextInputEditText) view.findViewById(R.id.AddPokemonName);
        txtHP = (TextInputEditText) view.findViewById(R.id.AddPokemonHP);
        txtAtkAbility = (TextInputEditText) view.findViewById(R.id.AddPokemonAttackAbility);
        txtSet = (TextInputEditText) view.findViewById(R.id.AddPokemonSet);
        txtSetNum = (TextInputEditText) view.findViewById(R.id.AddPokemonSetNum);
        txtArtist = (TextInputEditText) view.findViewById(R.id.AddPokemonArtist);
        txtImage = (TextInputEditText) view.findViewById(R.id.AddPokemonImage);

        chkbxGrass = (CheckBox) view.findViewById(R.id.AddPokemonchkbxGrass);
        chkbxFire = (CheckBox) view.findViewById(R.id.AddPokemonchkbxFire);
        chkbxWater = (CheckBox) view.findViewById(R.id.AddPokemonchkbxWater);
        chkbxLightning = (CheckBox) view.findViewById(R.id.AddPokemonchkbxLightning);
        chkbxFighting = (CheckBox) view.findViewById(R.id.AddPokemonchkbxFighting);
        chkbxPsychic = (CheckBox) view.findViewById(R.id.AddPokemonchkbxPsychic);
        chkbxDarkness = (CheckBox) view.findViewById(R.id.AddPokemonchkbxDarkness);
        chkbxMetal = (CheckBox) view.findViewById(R.id.AddPokemonchkbxMetal);
        chkbxDragon = (CheckBox) view.findViewById(R.id.AddPokemonchkbxDragon);
        chkbxFairy = (CheckBox) view.findViewById(R.id.AddPokemonchkbxFairy);
        chkbxColorless = (CheckBox) view.findViewById(R.id.AddPokemonchkbxColorless);

        spnType = (Spinner) view.findViewById(R.id.AddPokemonType);
        spnWeakness = (Spinner) view.findViewById(R.id.AddPokemonWeakness);
        spnResistance = (Spinner) view.findViewById(R.id.AddPokemonResistance);
        spnRetreat = (Spinner) view.findViewById(R.id.AddPokemonRetreat);
        spnRarity = (Spinner) view.findViewById(R.id.AddPokemonRarity);
        spnRegMark = (Spinner) view.findViewById(R.id.AddPokemonRegMark);

        btnCancel = (Button) view.findViewById(R.id.AddPokemonBtnCancel);
        btnSave = (Button) view.findViewById(R.id.AddPokemonBtnAdd);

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

                final String pName = txtName.getText().toString();
                final String pType = spnType.getSelectedItem().toString();
                final String pElements = getPkmElements();
                final int pHP = Integer.valueOf(txtHP.getText().toString());
                final String pAtkAbility = txtAtkAbility.getText().toString();
                final String pWeakness = spnWeakness.getSelectedItem().toString();
                final String pResistance = spnResistance.getSelectedItem().toString();
                final String pSet = txtSet.getText().toString();
                final int pSetNum = Integer.valueOf(txtSetNum.getText().toString());

                int tempRetreat = 0;
                if (spnRetreat.getSelectedItem().toString() != "None") {
                    tempRetreat = Integer.valueOf(spnRetreat.getSelectedItem().toString());
                }// End of if
                final int pRetreat = tempRetreat;

                String tempRarity = "";
                if (spnRarity.getSelectedItem() != "Select a rarity") {
                    tempRarity = spnRarity.getSelectedItem().toString();
                }// End of if
                final String pRarity = tempRarity;

                String tempRegMark = "";
                if (spnRegMark.getSelectedItem() != "Select a regulation mark") {
                    tempRegMark = spnRegMark.getSelectedItem().toString();
                }// End of if
                final String pRegMark = tempRegMark;

                String tempArtist = "";
                if (!txtArtist.getText().toString().isEmpty() || txtArtist.getText() != null) {
                    tempArtist = txtArtist.getText().toString();
                }// End of if
                final String pArtist = tempArtist;

                final String pImage = txtImage.getText().toString();

                txtName.setText("");
                txtHP.setText("");
                txtAtkAbility.setText("");
                txtSet.setText("");
                txtSetNum.setText("");
                txtArtist.setText("");
                txtImage.setText("");
                spnType.setSelection(0);
                spnWeakness.setSelection(0);
                spnResistance.setSelection(0);
                spnRetreat.setSelection(0);
                spnRarity.setSelection(0);
                spnRegMark.setSelection(0);

                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        AppDatabase.getInstance(getContext())
                                .pokemonDAO()
                                .insert(new Pokemon(pName, pHP, pElements, pAtkAbility, pWeakness,
                                        pResistance, pType, pRetreat, pSet, pSetNum, pRarity, pArtist,
                                        pRegMark, pImage));
                        /*
                        List<Pokemon> pokemons = AppDatabase.getInstance(getContext())
                                .pokemonDAO()
                                .getAll();

                        Log.d("Start", "---------------------------------------");
                        for (Pokemon p:pokemons) {
                            Log.d("Pokemon ", p.toString());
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

    public String getPkmElements() {
        String selectedElements = "";
        ArrayList<String> elementsList = new ArrayList<String>();
        int index = 0;

        if (chkbxGrass.isChecked()) {
            elementsList.add("Grass");
        }// End of if

        if (chkbxFire.isChecked()) {
            elementsList.add("Fire");
        }// End of if

        if (chkbxWater.isChecked()) {
            elementsList.add("Water");
        }// End of if

        if (chkbxLightning.isChecked()) {
            elementsList.add("Lightning");
        }// End of if

        if (chkbxFighting.isChecked()) {
            elementsList.add("Fighting");
        }// End of if

        if (chkbxPsychic.isChecked()) {
            elementsList.add("Psychic");
        }// End of if

        if (chkbxDarkness.isChecked()) {
            elementsList.add("Darkness");
        }// End of if

        if (chkbxMetal.isChecked()) {
            elementsList.add("Metal");
        }// End of if

        if (chkbxDragon.isChecked()) {
            elementsList.add("Dragon");
        }// End of if

        if (chkbxFairy.isChecked()) {
            elementsList.add("Fairy");
        }// End of if

        if (chkbxColorless.isChecked()) {
            elementsList.add("Colorless");
        }// End of if

        for (String element:elementsList) {
            if (index == elementsList.size() - 1) {
                selectedElements += elementsList.get(index);
            } else {
                selectedElements += elementsList.get(index) + ", ";
            }// End of if else

            index++;
        }// End of for

        return selectedElements;
    }// End of public String getPkmElements()

    private boolean validateForm() {
        String errorMessage = "";

        if (txtName.getText().toString().isEmpty() || txtName.getText() == null) {
            errorMessage += "Name must not be null or empty\n";
        }// End of if

        if (spnType.getSelectedItem() == "Select a card type") {
            errorMessage += "Must select a pokemon card type\n";
        }// End of if

        if (getPkmElements() == "") {
            errorMessage += "Must select a pokemon element(s)\n";
        }// End of if

        if (txtHP.getText().toString().isEmpty() || txtHP.getText() == null) {
            errorMessage += "Set pokemon HP must not be null or empty\n";
        }// End of if
        if (isNumeric(txtHP.getText().toString())) {
            errorMessage += "Set pokemon HP must be numeric\n";
        }// End of if

        if (txtAtkAbility.getText().toString().isEmpty() || txtAtkAbility.getText() == null) {
            errorMessage += "Pokemon attack(s) or ability must not be null or empty\n";
        }// End of if

        if (spnWeakness.getSelectedItem() == "Select an element weakness") {
            errorMessage += "Must select a pokemon element weakness\n";
        }// End of if

        if (spnResistance.getSelectedItem() == "Select an element resistance") {
            errorMessage += "Must select a pokemon element resistance\n";
        }// End of if

        if (spnRetreat.getSelectedItem() == "Select a retreat cost") {
            errorMessage += "Must select a pokemon card retreat cost\n";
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
    }// End of AlertDialog errorDialog(String message)
}