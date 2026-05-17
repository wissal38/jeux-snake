package com.designpatterns.game.snake;

import java.util.ArrayList;
import java.util.List;

/**
 * Game engine for two-player square game
 */
public class TwoPlayerGameEngine {
    private Player player1;
    private Player player2;
    private List<Food> foods;
    private int score1;
    private int score2;
    private int gameWidth;
    private int gameHeight;
    private boolean gameOver;
    private String gameMessage;
    private static final int FOOD_COUNT = 5;
    private static final int WINNING_SCORE = 100;

    public TwoPlayerGameEngine(int width, int height) {
        this.gameWidth = width;
        this.gameHeight = height;
        this.score1 = 0;
        this.score2 = 0;
        this.gameOver = false;
        this.gameMessage = "";
        this.foods = new ArrayList<>();

        // Initialize two players
        this.player1 = new Player(50, height / 2 - 15);
        this.player2 = new Player(-100, -100);

        // Spawn initial food
        for (int i = 0; i < FOOD_COUNT; i++) {
            foods.add(new Food(width, height));
        }
    }

    public void update() {
        if (gameOver) return;

        // Check food collision for player 1
        for (int i = 0; i < foods.size(); i++) {
            Food food = foods.get(i);
            if (player1.checkCollision(food)) {
                handleFoodCollision(food, 1);
                foods.set(i, new Food(gameWidth, gameHeight));
                checkWinningCondition();
            }
        }
    }

    private void handleFoodCollision(Food food, int playerNumber) {
        Food.FoodType type = food.getType();
        int points = 0;

        switch (type) {
            case GOLD:
                points = 10;
                break;
            case RED:
                gameOver = true;
                gameMessage = "Player " + playerNumber + " ate RED! Loser";
                return;
            case DARK_GRAY:
                points = 7;
                break;
        }

        if (playerNumber == 1) {
            score1 += points;
            // Grow player 1 a bit each time it eats a non-red food
            // Use a small increment so growth remains visually smooth
            player1.grow(2);
        } else {
            score2 += points;
        }
    }

    private void checkWinningCondition() {
        if (score1 >= WINNING_SCORE) {
            gameOver = true;
            gameMessage = "Player 1 Wins! Score: " + score1;
        } else if (score2 >= WINNING_SCORE) {
            gameOver = true;
            gameMessage = "Player 2 Wins! Score: " + score2;
        }
    }

    public void movePlayer1Up() {
        player1.moveUp();
    }

    public void movePlayer1Down() {
        player1.moveDown(gameHeight);
    }

    public void movePlayer1Left() {
        player1.moveLeft();
    }

    public void movePlayer1Right() {
        player1.moveRight(gameWidth);
    }

    public void movePlayer2Up() {
        player2.moveUp();
    }

    public void movePlayer2Down() {
        player2.moveDown(gameHeight);
    }

    public void movePlayer2Left() {
        player2.moveLeft();
    }

    public void movePlayer2Right() {
        player2.moveRight(gameWidth);
    }

    public Player getPlayer1() {
        return player1;
    }

    public Player getPlayer2() {
        return player2;
    }

    public List<Food> getFoods() {
        return foods;
    }

    public int getScore1() {
        return score1;
    }

    public int getScore2() {
        return score2;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public String getGameMessage() {
        return gameMessage;
    }

    public void reset() {
        this.score1 = 0;
        this.score2 = 0;
        this.gameOver = false;
        this.gameMessage = "";
        this.foods.clear();

        this.player1 = new Player(50, gameHeight / 2 - 15);
        this.player2 = new Player(-100, -100);

        for (int i = 0; i < FOOD_COUNT; i++) {
            foods.add(new Food(gameWidth, gameHeight));
        }
    }
}
