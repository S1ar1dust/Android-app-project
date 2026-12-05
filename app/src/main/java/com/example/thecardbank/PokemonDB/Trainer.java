package com.example.thecardbank.PokemonDB;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity
public class Trainer{
    @PrimaryKey(autoGenerate = true)
    private int tid;
    private String name;
    private String type;
    private String text;
    private String set;
    private int setnum;
    private String rarity;
    private String regmark;
    private String artist;
    private String imageURL;

    public Trainer(String name, String type, String text, String set, int setnum, String rarity, String regmark, String artist, String imageURL) {
        this.name = name;
        this.type = type;
        this.text = text;
        this.set = set;
        this.setnum = setnum;
        this.rarity = rarity;
        this.regmark = regmark;
        this.artist = artist;
        this.imageURL = imageURL;
    }

    @Override
    public String toString() {
        return "Trainer{" +
                "tid=" + tid +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", text='" + text + '\'' +
                ", set='" + set + '\'' +
                ", setnum=" + setnum +
                ", rarity='" + rarity + '\'' +
                ", regmark='" + regmark + '\'' +
                ", artist='" + artist + '\'' +
                ", imageURL='" + imageURL + '\'' +
                '}';
    }

    public int getTid() {
        return tid;
    }

    public void setTid(int tid) {
        this.tid = tid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getSet() {
        return set;
    }

    public void setSet(String set) {
        this.set = set;
    }

    public int getSetnum() {
        return setnum;
    }

    public void setSetnum(int setnum) {
        this.setnum = setnum;
    }

    public String getRarity() {
        return rarity;
    }

    public void setRarity(String rarity) {
        this.rarity = rarity;
    }

    public String getRegmark() {
        return regmark;
    }

    public void setRegmark(String regmark) {
        this.regmark = regmark;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getImageURL() {
        return imageURL;
    }

    public void setImageURL(String imageURL) {
        this.imageURL = imageURL;
    }
}
