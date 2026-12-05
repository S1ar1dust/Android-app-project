package com.example.thecardbank.PokemonDB;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class APICard {
    @NonNull
    @PrimaryKey
    private String aid;
    private String name;
    private int setnum;
    private String imageURL;

    public APICard(String aid, String name, int setnum, String imageURL) {
        this.aid = aid;
        this.name = name;
        this.setnum = setnum;
        this.imageURL = imageURL;
    }

    @Override
    public String toString() {
        return "APICard{" +
                "aid=" + aid +
                ", name='" + name + '\'' +
                ", setnum=" + setnum +
                ", imageURL='" + imageURL + '\'' +
                '}';
    }

    public String getAid() {
        return aid;
    }

    public void setAid(String aid) {
        this.aid = aid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSetnum() {
        return setnum;
    }

    public void setSetnum(int setnum) {
        this.setnum = setnum;
    }

    public String getImageURL() {
        return imageURL;
    }

    public void setImageURL(String imageURL) {
        this.imageURL = imageURL;
    }
}
