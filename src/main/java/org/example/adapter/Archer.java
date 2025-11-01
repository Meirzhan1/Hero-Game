package org.example.adapter;

public class Archer {
    private String name;
    private int accuracy;

    public Archer(String name, int accuracy) {
        this.name = name;
        this.accuracy = accuracy;
    }
    public int shoot(int dmg) {
        if (Math.random() < 0.8) {
            return dmg + accuracy;
        }
        return 0;
    }
    public String getName() {
        return name;
    }
}

