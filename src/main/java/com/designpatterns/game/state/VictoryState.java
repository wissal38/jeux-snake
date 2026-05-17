package com.designpatterns.game.state;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Victory State - Concrete state for victory screen
 */
public class VictoryState implements GameState {
    private static final Logger logger = LogManager.getLogger("com.designpatterns.game.state");

    @Override
    public void enter(GameContext context) {
        logger.info("Entered VICTORY state - Level {} completed with score: {}", 
                   context.getLevel(), context.getScore());
    }

    @Override
    public void exit(GameContext context) {
        logger.info("Exited VICTORY state");
    }

    @Override
    public void update(GameContext context) {
        // Victory update logic
    }

    @Override
    public void render(GameContext context) {
        // Victory rendering logic
    }

    @Override
    public String getStateName() {
        return "VICTORY";
    }
}
