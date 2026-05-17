package com.designpatterns.game.state;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Pause State - Concrete state for paused gameplay
 */
public class PauseState implements GameState {
    private static final Logger logger = LogManager.getLogger("com.designpatterns.game.state");

    @Override
    public void enter(GameContext context) {
        logger.info("Entered PAUSE state");
    }

    @Override
    public void exit(GameContext context) {
        logger.info("Exited PAUSE state");
    }

    @Override
    public void update(GameContext context) {
        // Pause update logic
    }

    @Override
    public void render(GameContext context) {
        // Pause rendering logic
    }

    @Override
    public String getStateName() {
        return "PAUSE";
    }
}
