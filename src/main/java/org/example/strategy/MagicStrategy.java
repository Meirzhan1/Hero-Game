package org.example.strategy;

public class MagicStrategy implements AttackStrategy {
    @Override
    public int Attack(int baseDmg) {
        if (Math.random() < 0.75) {
            return (int)(baseDmg * 1.2);
        }
        return 0;
    }

    @Override
    public String getStrategy() {
        return "Магия";
    }
}
