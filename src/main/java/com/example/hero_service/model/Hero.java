package com.example.hero_service.model;

public class Hero {
    public int id;
    public String name;

    public Hero(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getName() {   // ✅ Needed for hero.getName()
        return name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }
}
