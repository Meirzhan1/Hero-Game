package org.example.factory;

import org.example.model.Hero;
import org.example.model.HeroType;
import org.example.strategy.RangedStrategy;
import org.example.adapter.*;

public class ArcherFactory implements HeroFactoryInterface {
    @Override
    public Hero createHero(String name) {
        Hero hero = new Hero(name, HeroType.archer, 100, 20, 10, 15, new RangedStrategy());
        hero.setWeapon(new ArcherAdapter(new Archer("Лук", 15)));
        return hero;
    }
}

