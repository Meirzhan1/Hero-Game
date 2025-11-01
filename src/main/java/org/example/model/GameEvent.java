package org.example.model;

public class GameEvent {
    private final EventType type;
    private final String message;
    private final String heroName;
    private final int value;
    private final long timestamp;
    
    public GameEvent(EventType type, String message, String heroName, int value) {
        this.type = type;
        this.message = message;
        this.heroName = heroName;
        this.value = value;
        this.timestamp = System.currentTimeMillis();
    }
    
    public EventType getType() {
        return type;
    }
    
    public String getHeroName() {
        return heroName;
    }
    
    @Override
    public String toString() {
        return heroName;
    }
    
    public enum EventType {
        attack, damage, died
    }
}
