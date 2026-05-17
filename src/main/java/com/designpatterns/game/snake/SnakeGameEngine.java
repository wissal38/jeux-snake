package com.designpatterns.game.snake;

import java.util.ArrayList;
import java.util.List;

/**
 * Game engine for Snake game
 */
public class SnakeGameEngine {
    private Snake snake;
    private List<Food> foods;
    private int score;
    private int gameWidth;
    private int gameHeight;
    private boolean gameOver;
    private boolean gameWon;
    private String gameMessage;
    private int darkGrayCount;
    private static final int SEGMENT_SIZE = 20;
    private static final int FOOD_COUNT = 5;
    private static final int WINNING_SCORE = 100;
    private long lastUpdateTime;
    private static final long UPDATE_INTERVAL = 100; // milliseconds (10 updates per second)

    public SnakeGameEngine(int width, int height) {
        this.gameWidth = width;
        this.gameHeight = height;
        this.score = 0;
        this.gameOver = false;
        this.gameWon = false;
        this.gameMessage = "";
        this.darkGrayCount = 0;
        this.foods = new ArrayList<>();
        this.lastUpdateTime = System.currentTimeMillis();

        // Initialize snake at center
        int startX = (width / 2 / SEGMENT_SIZE) * SEGMENT_SIZE;
        int startY = (height / 2 / SEGMENT_SIZE) * SEGMENT_SIZE;
        this.snake = new Snake(startX, startY);

        // Spawn initial food
        for (int i = 0; i < FOOD_COUNT; i++) {
            foods.add(new Food(width, height));
        }
    }

    public void update() {
        if (gameOver || gameWon) return;

        // Check if enough time has passed for next update
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastUpdateTime < UPDATE_INTERVAL) {
            return;
        }
        lastUpdateTime = currentTime;

        // Move snake
        snake.update();

        // Check wall collision
        if (snake.checkWallCollision(gameWidth, gameHeight)) {
            gameOver = true;
            gameMessage = "Loser";
            return;
        }

        // Check self collision
        if (snake.checkSelfCollision()) {
            gameOver = true;
            gameMessage = "Loser";
            return;
        }

        // Check food collision
        for (int i = 0; i < foods.size(); i++) {
            Food food = foods.get(i);
            if (food.checkCollision(snake.getHead())) {
                handleFoodCollision(food);
                foods.set(i, new Food(gameWidth, gameHeight));

                // Check winning condition
                if (score >= WINNING_SCORE) {
                    gameWon = true;
                    gameMessage = "Winner - Bravo!";
                }
            }
        }

        // Remove tail after movement (normal movement without eating)
        snake.removeTail();
    }

    private void handleFoodCollision(Food food) {
        Food.FoodType type = food.getType();

        switch (type) {
            case GOLD:
                score += 10;
                snake.addSegment();
                break;
            case RED:
                gameOver = true;
                gameMessage = "Loser";
                break;
            case DARK_GRAY:
                if (darkGrayCount == 0) {
                    score += 7;
                } else {
                    score += 2;
                }
                darkGrayCount++;
                snake.addSegment();
                break;
        }
    }

    public void setSnakeDirection(Snake.Direction direction) {
        snake.setDirection(direction);
    }

    public Snake getSnake() {
        return snake;
    }

    public List<Food> getFoods() {
        return foods;
    }

    public int getScore() {
        return score;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public boolean isGameWon() {
        return gameWon;
    }

    public String getGameMessage() {
        return gameMessage;
    }

    public void reset() {
        this.score = 0;
        this.gameOver = false;
        this.gameWon = false;
        this.gameMessage = "";
        this.darkGrayCount = 0;
        this.foods.clear();

        int startX = (gameWidth / 2 / SEGMENT_SIZE) * SEGMENT_SIZE;
        int startY = (gameHeight / 2 / SEGMENT_SIZE) * SEGMENT_SIZE;
        this.snake = new Snake(startX, startY);

        for (int i = 0; i < FOOD_COUNT; i++) {
            foods.add(new Food(gameWidth, gameHeight));
        }
    }
}
