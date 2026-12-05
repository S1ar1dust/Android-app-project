package com.example.thecardbank.PokemonDB;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface TrainerDAO {

    @Query("select  * from Trainer")
    LiveData<List<Trainer>> getAll();

    @Query("select * from Trainer where name like '%' || :name || '%'")
    List<Trainer> getByName(String name);

    @Update
    void update(Trainer trainer);

    @Delete
    void delete(Trainer trainer);

    @Insert
    void insert(Trainer... trainers);

}
