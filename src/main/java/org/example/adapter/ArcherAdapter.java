package org.example.adapter;

public class ArcherAdapter implements WeaponAdapter {
    private Archer archer;
    
    public ArcherAdapter(Archer a) {
        this.archer = a;
    }
    @Override
    public int attack(int dmg) {
        return archer.shoot(dmg);
    }
    @Override
    public String getName() {
        return archer.getName();
    }
}

