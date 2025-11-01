package org.example.observer;
import org.example.model.*;

public class GameAnnouncer implements GameObserver {
    public GameAnnouncer(String name) {
    }
    @Override
    public void update(GameEvent event) {
        if (event.getType() == GameEvent.EventType.attack) {
            System.out.println(event.getHeroName() + " атакует");
        }
        if (event.getType() == GameEvent.EventType.damage) {
            System.out.println(event.getHeroName() + " получает урон");
        }
        if (event.getType() == GameEvent.EventType.died) {
            System.out.println(event.getHeroName() + " умер");
        }
    }
}
