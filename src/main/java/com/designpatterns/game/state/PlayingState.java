package com.designpatterns.game.state;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Playing State - Concrete state for active gameplay
 */
public class PlayingState implements GameState {
    private static final Logger logger = LogManager.getLogger("com.designpatterns.game.state");

    @Override
    public void enter(GameContext context) {
        logger.info("Entered PLAYING state - Level {}", context.getLevel());
    }

    @Override
    public void exit(GameContext context) {
        logger.info("Exited PLAYING state");
    }

    @Override
    public void update(GameContext context) {
        // Game update logic
    }

    @Override
    public void render(GameContext context) {
        // Game rendering logic
    }

    @Override
    public String getStateName() {
        return "PLAYING";
    }
}
