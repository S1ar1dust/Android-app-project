package com.example.thecardbank.PokemonDB;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Energy {
    @PrimaryKey(autoGenerate = true)
    private int eid;
    private String name;
    private String type;
    private String element;
    private String text;
    private String set;
    private int setnum;
    private String rarity;
    private String regmark;
    private String imageURL;

    public Energy(String name, String type, String element, String text, String set, int setnum, String rarity, String regmark, String imageURL) {
        this.name = name;
        this.type = type;
        this.element = element;
        this.text = text;
        this.set = set;
        this.setnum = setnum;
        this.rarity = rarity;
        this.regmark = regmark;
        this.imageURL = imageURL;
    }

    @Override
    public String toString() {
        return "Energy{" +
                "eid=" + eid +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", element='" + element + '\'' +
                ", text='" + text + '\'' +
                ", set='" + set + '\'' +
                ", setnum='" + setnum + '\'' +
                ", rarity='" + rarity + '\'' +
                ", regmark='" + regmark + '\'' +
                ", imageURL='" + imageURL + '\'' +
                '}';
    }

    public int getEid() {
        return eid;
    }

    public void setEid(int eid) {
        this.eid = eid;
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

    public String getElement() {
        return element;
    }

    public void setElement(String element) {
        this.element = element;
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

    public String getImageURL() {
        return imageURL;
    }

    public void setImageURL(String imageURL) {
        this.imageURL = imageURL;
    }
}
