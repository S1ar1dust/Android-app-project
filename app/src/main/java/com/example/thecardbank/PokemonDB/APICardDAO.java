package com.example.thecardbank.PokemonDB;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface APICardDAO {
    @Query("select * from APICard")
    LiveData<List<APICard>> getAll();

    @Query("select * from APICard where name like '%' || :name || '%'")
    List<APICard> getByName(int name);

    @Delete
    void delete(APICard apiCard);

    @Insert
    void insert(APICard... apiCards);

    @Query("delete from APICard")
    void deleteAll();
}
