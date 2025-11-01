package org.example.strategy;

public class RangedStrategy implements AttackStrategy {
    @Override
    public int Attack(int baseDmg) {
        if (Math.random() < 0.9) {
            return (int)(baseDmg * 1.1);
        }
        return 0;
    }

    @Override
    public String getStrategy() {
        return "Дальний бой";
    }
}
