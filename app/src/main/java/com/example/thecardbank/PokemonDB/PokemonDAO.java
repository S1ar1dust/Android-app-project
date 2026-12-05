package com.example.thecardbank.PokemonDB;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface PokemonDAO {
    @Query("select * from Pokemon")
    LiveData<List<Pokemon>> getAll();

    @Query("select * from Pokemon where name like '%' || :name || '%'")
    List<Pokemon> getByName(int name);

    @Update
    void update(Pokemon pokemon);

    @Delete
    void delete(Pokemon pokemon);

    @Insert
    void insert(Pokemon... pokemons);
}
