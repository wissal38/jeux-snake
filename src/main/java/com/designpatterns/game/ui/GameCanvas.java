package com.designpatterns.game.ui;

import com.designpatterns.game.state.GameContext;
import com.designpatterns.game.snake.TwoPlayerGameEngine;
import com.designpatterns.game.snake.Player;
import com.designpatterns.game.snake.Food;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Game Canvas - Rendering surface for the game
 */
public class GameCanvas extends Canvas {
    private static final Logger logger = LogManager.getLogger("com.designpatterns.game");
    private TwoPlayerGameEngine gameEngine;

    public GameCanvas(double width, double height) {
        super(width, height);
        this.gameEngine = new TwoPlayerGameEngine((int)width, (int)height);
        logger.info("GameCanvas created: {}x{}", width, height);
    }

    public void render(GameContext context) {
        GraphicsContext gc = getGraphicsContext2D();

        // Clear canvas
        gc.setFill(Color.web("#1a1a1a"));
        gc.fillRect(0, 0, getWidth(), getHeight());

        // Draw game state
        drawGameState(gc, context);

        // Draw grid for reference
        drawGrid(gc);
    }

    private void drawGameState(GraphicsContext gc, GameContext context) {
        String stateName = context.getCurrentState().getStateName();

        gc.setFill(Color.WHITE);
        gc.setFont(javafx.scene.text.Font.font("Arial", 24));
        gc.fillText("Current State: " + stateName, 50, 50);

        // Draw state-specific content
        switch (stateName) {
            case "MENU":
                drawMenuState(gc);
                break;
            case "PLAYING":
                drawPlayingState(gc, context);
                break;
            case "PAUSE":
                drawPauseState(gc);
                break;
            case "GAME_OVER":
                drawGameOverState(gc, context);
                break;
            case "VICTORY":
                drawVictoryState(gc, context);
                break;
        }
    }

    private void drawMenuState(GraphicsContext gc) {
        gc.setFill(Color.WHITE);
        gc.setFont(javafx.scene.text.Font.font("Arial", 16));
        gc.fillText("Click 'Start Game' to begin", getWidth() / 2 - 100, getHeight() / 2 + 50);
    }

    private void drawPlayingState(GraphicsContext gc, GameContext context) {
        // Update game engine
        gameEngine.update();

        // Draw player 1 (blue square)
        Player player1 = gameEngine.getPlayer1();
        gc.setFill(Color.BLUE);
        gc.fillRect(player1.getX(), player1.getY(), player1.getSize(), player1.getSize());
        gc.setStroke(Color.LIGHTBLUE);
        gc.setLineWidth(2);
        gc.strokeRect(player1.getX(), player1.getY(), player1.getSize(), player1.getSize());

        // Draw food
        for (Food food : gameEngine.getFoods()) {
            gc.setFill(Color.web(food.getType().getColor()));
            gc.fillOval(food.getX(), food.getY(), Food.getFoodSize(), Food.getFoodSize());
        }

        // Draw score for player 1
        gc.setFill(Color.BLUE);
        gc.setFont(javafx.scene.text.Font.font("Arial", 16));
        gc.fillText("Score: " + gameEngine.getScore1(), 10, 20);

        // Draw game message if game ended
        if (gameEngine.isGameOver()) {
            gc.setFill(Color.color(0, 0, 0, 0.7));
            gc.fillRect(0, 0, getWidth(), getHeight());

            gc.setFill(Color.GOLD);
            gc.setFont(javafx.scene.text.Font.font("Arial", 40));
            String message = gameEngine.getGameMessage();
            gc.fillText(message, getWidth() / 2 - 200, getHeight() / 2);
        }
    }

    private void drawPauseState(GraphicsContext gc) {
        gc.setFill(Color.color(1, 1, 1, 0.5));
        gc.fillRect(0, 0, getWidth(), getHeight());

        gc.setFill(Color.YELLOW);
        gc.setFont(javafx.scene.text.Font.font("Arial", 40));
        gc.fillText("PAUSED", getWidth() / 2 - 80, getHeight() / 2);
    }

    private void drawGameOverState(GraphicsContext gc, GameContext context) {
        gc.setFill(Color.RED);
        gc.setFont(javafx.scene.text.Font.font("Arial", 40));
        gc.fillText("GAME OVER", getWidth() / 2 - 120, getHeight() / 2 - 50);

        gc.setFill(Color.WHITE);
        gc.setFont(javafx.scene.text.Font.font("Arial", 20));
        gc.fillText("Final Score: " + context.getScore(), getWidth() / 2 - 80, getHeight() / 2 + 50);
    }

    private void drawVictoryState(GraphicsContext gc, GameContext context) {
        gc.setFill(Color.GOLD);
        gc.setFont(javafx.scene.text.Font.font("Arial", 40));
        gc.fillText("VICTORY!", getWidth() / 2 - 100, getHeight() / 2 - 50);

        gc.setFill(Color.WHITE);
        gc.setFont(javafx.scene.text.Font.font("Arial", 20));
        gc.fillText("Level " + context.getLevel() + " Complete!", getWidth() / 2 - 100, getHeight() / 2 + 30);
        gc.fillText("Score: " + context.getScore(), getWidth() / 2 - 80, getHeight() / 2 + 70);
    }

    private void drawGrid(GraphicsContext gc) {
        gc.setStroke(Color.web("#333333"));
        gc.setLineWidth(0.5);

        int gridSize = 50;
        for (int i = 0; i < getWidth(); i += gridSize) {
            gc.strokeLine(i, 0, i, getHeight());
        }
        for (int i = 0; i < getHeight(); i += gridSize) {
            gc.strokeLine(0, i, getWidth(), i);
        }
    }

    public void movePlayer1Up() {
        if (gameEngine != null) gameEngine.movePlayer1Up();
    }

    public void movePlayer1Down() {
        if (gameEngine != null) gameEngine.movePlayer1Down();
    }

    public void movePlayer1Left() {
        if (gameEngine != null) gameEngine.movePlayer1Left();
    }

    public void movePlayer1Right() {
        if (gameEngine != null) gameEngine.movePlayer1Right();
    }

    public void movePlayer2Up() {
        if (gameEngine != null) gameEngine.movePlayer2Up();
    }

    public void movePlayer2Down() {
        if (gameEngine != null) gameEngine.movePlayer2Down();
    }

    public void movePlayer2Left() {
        if (gameEngine != null) gameEngine.movePlayer2Left();
    }

    public void movePlayer2Right() {
        if (gameEngine != null) gameEngine.movePlayer2Right();
    }

    public void resetGame() {
        if (gameEngine != null) {
            gameEngine.reset();
        }
    }
}
