package com.designpatterns.game;

import com.designpatterns.game.ui.GameWindow;
import javafx.application.Application;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Main Application Entry Point
 * Launches the JavaFX game application
 */
public class GameApplication extends Application {
    private static final Logger logger = LogManager.getLogger("com.designpatterns.game");

    @Override
    public void start(Stage primaryStage) {
        try {
            logger.info("=== Design Patterns Video Game Started ===");
            GameWindow gameWindow = new GameWindow();
            gameWindow.show(primaryStage);
        } catch (Exception e) {
            logger.error("Error starting application", e);
            System.exit(1);
        }
    }

    @Override
    public void stop() {
        logger.info("=== Application Closed ===");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
