package com.designpatterns.game.snake;

/**
 * Represents a player square in the game
 */
public class Player {
    private int x;
    private int y;
    private static final int PLAYER_SIZE = 30;
    private int size = PLAYER_SIZE;
    private static final int MOVE_SPEED = 20;

    public Player(int startX, int startY) {
        this.x = startX;
        this.y = startY;
    }

    public void moveUp() {
        y = Math.max(0, y - MOVE_SPEED);
    }

    public void moveDown(int maxHeight) {
        y = Math.min(maxHeight - size, y + MOVE_SPEED);
    }

    public void moveLeft() {
        x = Math.max(0, x - MOVE_SPEED);
    }

    public void moveRight(int maxWidth) {
        x = Math.min(maxWidth - size, x + MOVE_SPEED);
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public static int getPlayerSize() {
        return PLAYER_SIZE;
    }

    public int getSize() {
        return size;
    }

    public void grow(int amount) {
        // Increase player size gradually, with a simple upper limit
        int maxSize = PLAYER_SIZE * 3;
        size = Math.min(maxSize, size + amount);
    }

    public boolean checkCollision(Food food) {
        int foodX = food.getX();
        int foodY = food.getY();
        return x < foodX + Food.getFoodSize() &&
               x + size > foodX &&
               y < foodY + Food.getFoodSize() &&
               y + size > foodY;
    }

    public boolean checkPlayerCollision(Player other) {
        return x < other.x + other.size &&
               x + size > other.x &&
               y < other.y + other.size &&
               y + size > other.y;
    }
}
