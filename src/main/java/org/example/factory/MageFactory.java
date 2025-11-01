package org.example.factory;

import org.example.model.Hero;
import org.example.model.HeroType;
import org.example.strategy.MagicStrategy;

public class MageFactory implements HeroFactoryInterface {
    @Override
    public Hero createHero(String name) {
        return new Hero(name, HeroType.mag, 80, 30, 5, 12, new MagicStrategy());
    }
}

