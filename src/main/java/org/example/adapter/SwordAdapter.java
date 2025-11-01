package org.example.adapter;

public class SwordAdapter implements WeaponAdapter {
    private Sword sword;
    
    public SwordAdapter(Sword s) {
        this.sword = s;
    }
    
    @Override
    public String getName() {
        return sword.getName();
    }
    
    @Override
    public int attack(int damage) {
        return sword.swing(damage);
    }
}

