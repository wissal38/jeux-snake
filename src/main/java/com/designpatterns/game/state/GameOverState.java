package com.designpatterns.game.state;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Game Over State - Concrete state for game over screen
 */
public class GameOverState implements GameState {
    private static final Logger logger = LogManager.getLogger("com.designpatterns.game.state");

    @Override
    public void enter(GameContext context) {
        logger.info("Entered GAME_OVER state - Final score: {}", context.getScore());
    }

    @Override
    public void exit(GameContext context) {
        logger.info("Exited GAME_OVER state");
    }

    @Override
    public void update(GameContext context) {
        // Game over update logic
    }

    @Override
    public void render(GameContext context) {
        // Game over rendering logic
    }

    @Override
    public String getStateName() {
        return "GAME_OVER";
    }
}
