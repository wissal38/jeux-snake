package com.designpatterns.game.state;

/**
 * State Pattern - Interface for game states
 * Defines the contract for all game states
 */
public interface GameState {
    void enter(GameContext context);
    void exit(GameContext context);
    void update(GameContext context);
    void render(GameContext context);
    String getStateName();
}
