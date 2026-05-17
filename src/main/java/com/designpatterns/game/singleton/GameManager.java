package com.designpatterns.game.singleton;

import com.designpatterns.game.state.GameContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Singleton Pattern - Game Manager
 * Ensures only one instance manages the entire game
 */
public class GameManager {
    private static final Logger logger = LogManager.getLogger("com.designpatterns.game");
    private static GameManager instance;
    private GameContext gameContext;
    private ResourceManager resourceManager;

    private GameManager() {
        this.gameContext = new GameContext();
        this.resourceManager = ResourceManager.getInstance();
        logger.info("GameManager initialized");
    }

    public static synchronized GameManager getInstance() {
        if (instance == null) {
            instance = new GameManager();
        }
        return instance;
    }

    public GameContext getGameContext() {
        return gameContext;
    }

    public ResourceManager getResourceManager() {
        return resourceManager;
    }

    public void startGame() {
        logger.info("Game started");
    }

    public void stopGame() {
        logger.info("Game stopped");
    }

    public void pauseGame() {
        logger.info("Game paused");
    }

    public void resumeGame() {
        logger.info("Game resumed");
    }
}
