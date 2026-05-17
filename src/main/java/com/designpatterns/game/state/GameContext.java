package com.designpatterns.game.state;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Context class for State Pattern
 * Manages state transitions and delegates operations to current state
 */
public class GameContext {
    private static final Logger logger = LogManager.getLogger("com.designpatterns.game.state");
    private GameState currentState;
    private GameState previousState;
    private int score = 0;
    private int lives = 3;
    private int level = 1;

    public GameContext() {
        this.currentState = new MenuState();
    }

    public void setState(GameState newState) {
        if (currentState != null) {
            previousState = currentState;
            currentState.exit(this);
            logger.info("Game: {} -> {}", previousState.getStateName(), newState.getStateName());
        }
        currentState = newState;
        currentState.enter(this);
    }

    public void update() {
        if (currentState != null) {
            currentState.update(this);
        }
    }

    public void render() {
        if (currentState != null) {
            currentState.render(this);
        }
    }

    public GameState getCurrentState() {
        return currentState;
    }

    public GameState getPreviousState() {
        return previousState;
    }

    // Getters and setters
    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void addScore(int points) {
        this.score += points;
    }

    public int getLives() {
        return lives;
    }

    public void setLives(int lives) {
        this.lives = lives;
    }

    public void decrementLives() {
        this.lives--;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public void nextLevel() {
        this.level++;
    }
}
