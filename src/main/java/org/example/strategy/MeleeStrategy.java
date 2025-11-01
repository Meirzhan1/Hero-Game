package org.example.strategy;

public class MeleeStrategy implements AttackStrategy {
    @Override
    public int Attack(int baseDmg) {
        if (Math.random() < 0.8) {
            return (int)(baseDmg * 1.3);
        }
        return 0;
    }

    @Override
    public String getStrategy() {
        return "Ближний бой";
    }
}
