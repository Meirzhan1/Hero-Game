package org.example.observer;
import org.example.model.*;

public class GameLogger implements GameObserver {
    public GameLogger(String name) {
    }
    @Override
    public void update(GameEvent event) {
        if (event.getType() == GameEvent.EventType.attack) {
            System.out.println("[LOG] " + event.getHeroName() + " произвел атаку");
        }
        if (event.getType() == GameEvent.EventType.damage) {
            System.out.println("[LOG] " + event.getHeroName() + " получил урон");
        }
        if (event.getType() == GameEvent.EventType.died) {
            System.out.println("[LOG] " + event.getHeroName() + " погиб");
        }
    }
}
