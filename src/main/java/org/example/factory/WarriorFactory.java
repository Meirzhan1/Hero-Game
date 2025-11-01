package org.example.factory;

import org.example.model.Hero;
import org.example.model.HeroType;
import org.example.strategy.MeleeStrategy;
import org.example.adapter.*;

public class WarriorFactory implements HeroFactoryInterface {
    @Override
    public Hero createHero(String name) {
        Hero hero = new Hero(name, HeroType.warrior, 120, 25, 15, 8, new MeleeStrategy());
        hero.setWeapon(new SwordAdapter(new Sword("Меч", 10)));
        return hero;
    }
}

