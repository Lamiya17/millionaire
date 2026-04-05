package com.example.millionaire.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Player {
    @Id
    @GeneratedValue
    private int id;
    private String name;
    private int score;
    private boolean helpfiftyfifty;
    private boolean helpphone;
    private boolean helpaudience;

    // Getters and Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public boolean isHelpfiftyfifty() {
        return helpfiftyfifty;
    }

    public void setHelpfiftyfifty(boolean helpfiftyfifty) {
        this.helpfiftyfifty = helpfiftyfifty;
    }

    public boolean isHelpphone() {
        return helpphone;
    }

    public void setHelpphone(boolean helpphone) {
        this.helpphone = helpphone;
    }

    public boolean isHelpaudience() {
        return helpaudience;
    }

    public void setHelpaudience(boolean helpaudience) {
        this.helpaudience = helpaudience;
    }
}
