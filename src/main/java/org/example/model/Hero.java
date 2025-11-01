package org.example.model;

import org.example.observer.GameObserver;
import org.example.strategy.*;
import org.example.adapter.*;
import java.util.*;

public class Hero {
    private String name;
    private final HeroType heroType;
    private final int maxHealth;
    private final int baseDamage;
    private final int defense;
    private int Health;
    private AttackStrategy Strategy;
    private WeaponAdapter weapon;
    private List<GameObserver> observers;
    private boolean isAlive;
    private int x;
    private int y;

    public Hero(String name, HeroType heroType, int maxHealth, int baseDamage, int defense, int speed, AttackStrategy strategy) {
        this.name = name;
        this.heroType = heroType;
        this.maxHealth = maxHealth;
        this.baseDamage = baseDamage;
        this.defense = defense;
        this.Health = maxHealth;
        this.Strategy = strategy;
        this.observers = new ArrayList<>();
        this.isAlive = true;
        this.x = 0;
        this.y = 0;
    }

    public int attack(Hero target) {
        if (!isAlive || !target.isAlive) return 0;

        int dmg = Strategy.Attack(baseDamage);
        if (weapon != null) dmg = weapon.attack(dmg);

        if (dmg > 0) {
            notifyObservers(new GameEvent(GameEvent.EventType.attack, "", name, dmg));
            target.takeDamage(dmg);
        }
        return dmg;
    }

    public void takeDamage(int damage) {
        if (!isAlive) return;

        int d = damage - defense;
        if (d < 1) d = 1;
        Health -= d;
        if (Health < 0) Health = 0;

        notifyObservers(new GameEvent(GameEvent.EventType.damage, "", name, d));

        if (Health == 0) {
            isAlive = false;
            notifyObservers(new GameEvent(GameEvent.EventType.died, "", name, 0));
        }
    }

    public void changeStrategy(AttackStrategy newStrategy) {
        if (!isAlive) return;
        Strategy = newStrategy;
    }

    public void addObserver(GameObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers(GameEvent event) {
        for (GameObserver observer : observers) {
            observer.update(event);
        }
    }

    public void heal(int amount) {
        if (!isAlive) return;

        Health += amount;
        if (Health > maxHealth) Health = maxHealth;
    }

    public String getName() { return name; }
    public HeroType getHeroType() { return heroType; }
    public int getHealth() { return Health; }
    public int getMaxHealth() { return maxHealth; }
    public boolean isAlive() { return isAlive; }
    public int getX() { return x; }
    public int getY() { return y; }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void setWeapon(WeaponAdapter w) {
        weapon = w;
    }

    public double getDistance(Hero other) {
        int dx = x - other.x;
        int dy = y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public boolean canAttack(Hero target) {
        double dist = getDistance(target);
        if (Strategy instanceof MeleeStrategy) {
            return dist <= 1.5;
        } else if (Strategy instanceof RangedStrategy) {
            return dist <= 5.0;
        }
        return dist <= 10.0;
    }

    @Override
    public String toString() {
        return name + " " + Health + "/" + maxHealth;
    }
}
