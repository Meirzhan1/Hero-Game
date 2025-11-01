package org.example.model;

public enum HeroType {
    warrior("Воин"),
    mag("Маг"),
    archer("Лучник");
    
    private final String Name;
    HeroType(String displayName) {
        this.Name = displayName;
    }
    public String getName() {
        return Name;
    }
}

