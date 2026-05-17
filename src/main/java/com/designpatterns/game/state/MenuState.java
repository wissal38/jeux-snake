package com.designpatterns.game.state;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Menu State - Concrete state for main menu
 */
public class MenuState implements GameState {
    private static final Logger logger = LogManager.getLogger("com.designpatterns.game.state");

    @Override
    public void enter(GameContext context) {
        logger.info("Entered MENU state");
    }

    @Override
    public void exit(GameContext context) {
        logger.info("Exited MENU state");
    }

    @Override
    public void update(GameContext context) {
        // Menu update logic
    }

    @Override
    public void render(GameContext context) {
        // Menu rendering logic
    }

    @Override
    public String getStateName() {
        return "MENU";
    }
}
