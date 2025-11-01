package org.example.observer;

import org.example.model.GameEvent;

public interface GameObserver {
    void update(GameEvent event);
}

