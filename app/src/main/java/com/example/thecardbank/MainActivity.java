package com.example.thecardbank;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;

import androidx.appcompat.widget.Toolbar;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    Toolbar titlebar;
    private String game = "Pokemon";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main_Fragment, new PokemonHomeFragment(), "Current Fragment")
                .commit();

        titlebar = (Toolbar) findViewById(R.id.title_Bar);
        setSupportActionBar(titlebar);

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation_view);

        BottomNavigationView.OnNavigationItemSelectedListener navListener =
                new BottomNavigationView.OnNavigationItemSelectedListener() {
                    @Override
                    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                        Fragment selectedFragment = null;


                        int itemId = item.getItemId();
                        if (itemId == R.id.nav_home) {
                            selectedFragment = new PokemonHomeFragment();
                            titlebar.setTitle("The Card Bank");
                        } else if (itemId == R.id.nav_collection) {
                            selectedFragment = new PokemonCollectionFragment();
                            titlebar.setTitle(game + " Card Collection");
                        } else if (itemId == R.id.nav_decks) {
                            selectedFragment = new PokemonDecksFragment();
                            titlebar.setTitle(game + " Decks");
                        }

                        getSupportFragmentManager().beginTransaction()
                                .replace(R.id.main_Fragment, selectedFragment, "Current Fragment")
                                .addToBackStack(null)
                                .commit();
                        return true;
                    }
                };
        bottomNavigationView.setOnNavigationItemSelectedListener(navListener);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        getMenuInflater().inflate(R.menu.menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        super.onOptionsItemSelected(item);
        Fragment selectedFragment = getSupportFragmentManager().findFragmentByTag("");
        int itemId = item.getItemId();

        if (itemId == R.id.menuActionPokemon) {
            game = "Pokemon";
        } else if (itemId == R.id.menuActionSWU) {
            game = "Star War Unlimited";
        }

        return true;
    }
}