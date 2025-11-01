package org.example.factory;

import org.example.model.Hero;
import org.example.model.HeroType;

public class HeroFactory {
    public static Hero createHero(HeroType type, String name) {
        HeroFactoryInterface factory = null;
        if (type == HeroType.warrior) {
            factory = new WarriorFactory();
        }
        if (type == HeroType.mag) {
            factory = new MageFactory();
        }
        if (type == HeroType.archer) {
            factory = new ArcherFactory();
        }
        
        if (factory != null) {
            return factory.createHero(name);
        }
        return null;
    }
}
