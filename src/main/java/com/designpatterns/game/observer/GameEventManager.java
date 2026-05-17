package com.designpatterns.game.observer;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.ArrayList;
import java.util.List;

/**
 * Observer Pattern - Subject/Observable
 * Manages game events and notifies all listeners
 */
public class GameEventManager {
    private static final Logger logger = LogManager.getLogger("com.designpatterns.game");
    private List<GameEventListener> listeners;

    public GameEventManager() {
        this.listeners = new ArrayList<>();
    }

    public void subscribe(GameEventListener listener) {
        listeners.add(listener);
        logger.debug("Listener subscribed: {}", listener.getClass().getSimpleName());
    }

    public void unsubscribe(GameEventListener listener) {
        listeners.remove(listener);
        logger.debug("Listener unsubscribed: {}", listener.getClass().getSimpleName());
    }

    public void notifyGameStarted() {
        for (GameEventListener listener : listeners) {
            listener.onGameStarted();
        }
        logger.info("Game started event notified to {} listeners", listeners.size());
    }

    public void notifyGamePaused() {
        for (GameEventListener listener : listeners) {
            listener.onGamePaused();
        }
        logger.info("Game paused event notified to {} listeners", listeners.size());
    }

    public void notifyGameResumed() {
        for (GameEventListener listener : listeners) {
            listener.onGameResumed();
        }
        logger.info("Game resumed event notified to {} listeners", listeners.size());
    }

    public void notifyGameOver() {
        for (GameEventListener listener : listeners) {
            listener.onGameOver();
        }
        logger.info("Game over event notified to {} listeners", listeners.size());
    }

    public void notifyScoreChanged(int newScore) {
        for (GameEventListener listener : listeners) {
            listener.onScoreChanged(newScore);
        }
    }

    public void notifyLivesChanged(int newLives) {
        for (GameEventListener listener : listeners) {
            listener.onLivesChanged(newLives);
        }
    }

    public void notifyLevelChanged(int newLevel) {
        for (GameEventListener listener : listeners) {
            listener.onLevelChanged(newLevel);
        }
        logger.info("Level changed to {} - notified {} listeners", newLevel, listeners.size());
    }

    public int getListenerCount() {
        return listeners.size();
    }
}
