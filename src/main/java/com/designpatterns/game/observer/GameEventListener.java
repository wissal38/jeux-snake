package com.designpatterns.game.observer;

/**
 * Observer Pattern - Observer interface
 * Defines the contract for game event listeners
 */
public interface GameEventListener {
    void onGameStarted();
    void onGamePaused();
    void onGameResumed();
    void onGameOver();
    void onScoreChanged(int newScore);
    void onLivesChanged(int newLives);
    void onLevelChanged(int newLevel);
}
