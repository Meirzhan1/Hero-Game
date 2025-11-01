package org.example.adapter;

public class Sword {
    private final String name;
    private final int sharpness;
    
    public Sword(String name, int sharpness) {
        this.name = name;
        this.sharpness = sharpness;
    }
    public int swing(int dmg) {
        return dmg + sharpness;
    }
    public String getName() {
        return name;
    }
}

