package com.example.thecardbank.PokemonDB;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Pokemon {
    @PrimaryKey(autoGenerate = true)
    private int pid;
    private String name;
    private int hp;
    private String elements;
    private String attackabilites;
    private String weakness;
    private String resistance;
    private String type;
    private int retreat;
    private String set;
    private int setnum;
    private String rarity;
    private String artist;
    private String regmark;
    private String imageURL;

    public Pokemon(String name, int hp, String elements, String attackabilites, String weakness, String resistance, String type, int retreat, String set, int setnum, String rarity, String artist, String regmark, String imageURL) {
        this.name = name;
        this.hp = hp;
        this.elements = elements;
        this.attackabilites = attackabilites;
        this.weakness = weakness;
        this.resistance = resistance;
        this.type = type;
        this.retreat = retreat;
        this.set = set;
        this.setnum = setnum;
        this.rarity = rarity;
        this.artist = artist;
        this.regmark = regmark;
        this.imageURL = imageURL;
    }

    @Override
    public String toString() {
        return "Pokemon{" +
                "pid=" + pid +
                ", name='" + name + '\'' +
                ", hp=" + hp +
                ", elements='" + elements + '\'' +
                ", attackabilites='" + attackabilites + '\'' +
                ", weakness='" + weakness + '\'' +
                ", resistance='" + resistance + '\'' +
                ", type='" + type + '\'' +
                ", retreat='" + retreat + '\'' +
                ", set='" + set + '\'' +
                ", setnum=" + setnum +
                ", rarity='" + rarity + '\'' +
                ", artist='" + artist + '\'' +
                ", regmark='" + regmark + '\'' +
                ", imageURL='" + imageURL + '\'' +
                '}';
    }

    public int getPid() {
        return pid;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public String getElements() {
        return elements;
    }

    public void setElements(String elements) {
        this.elements = elements;
    }

    public String getAttackabilites() {
        return attackabilites;
    }

    public void setAttackabilites(String attackabilites) {
        this.attackabilites = attackabilites;
    }

    public String getWeakness() {
        return weakness;
    }

    public void setWeakness(String weakness) {
        this.weakness = weakness;
    }

    public String getResistance() {
        return resistance;
    }

    public void setResistance(String resistance) {
        this.resistance = resistance;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getRetreat() {
        return retreat;
    }

    public void setRetreat(int retreat) {
        this.retreat = retreat;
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

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getRegmark() {
        return regmark;
    }

    public void setRegmark(String regmark) {
        this.regmark = regmark;
    }

    public String getImageURL() {
        return imageURL;
    }

    public void setImageURL(String imageURL) {
        this.imageURL = imageURL;
    }
}
