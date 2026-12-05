package com.example.thecardbank.PokemonDB;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface EnergyDAO {
    @Query("select * from Energy")
    LiveData<List<Energy>> getAll();

    @Query("select * from Energy where name like '%' || :name || '%'")
    List<Energy> getByName(int name);

    @Update
    void update(Energy energy);

    @Delete
    void delete(Energy energy);

    @Insert
    void insert(Energy... energies);
}
