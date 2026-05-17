package com.designpatterns.game.snake;

import java.util.Random;

/**
 * Represents food items in the snake game
 */
public class Food {
    private int x;
    private int y;
    private FoodType type;
    private static final int FOOD_SIZE = 15;
    private static final int SEGMENT_SIZE = 20;
    private Random random = new Random();

    public enum FoodType {
        GOLD(10, "#FFD700"),      // Golden circle - 10 points
        RED(-1, "#FF0000"),       // Red circle - death
        DARK_GRAY(7, "#404040");  // Dark gray - 7 points first, 2 after

        private final int points;
        private final String color;

        FoodType(int points, String color) {
            this.points = points;
            this.color = color;
        }

        public int getPoints() {
            return points;
        }

        public String getColor() {
            return color;
        }
    }

    public Food(int maxWidth, int maxHeight) {
        this.x = (random.nextInt(maxWidth / SEGMENT_SIZE)) * SEGMENT_SIZE;
        this.y = (random.nextInt(maxHeight / SEGMENT_SIZE)) * SEGMENT_SIZE;
        this.type = randomFoodType();
    }

    private FoodType randomFoodType() {
        FoodType[] types = FoodType.values();
        return types[random.nextInt(types.length)];
    }

    public void respawn(int maxWidth, int maxHeight) {
        this.x = (random.nextInt(maxWidth / SEGMENT_SIZE)) * SEGMENT_SIZE;
        this.y = (random.nextInt(maxHeight / SEGMENT_SIZE)) * SEGMENT_SIZE;
        this.type = randomFoodType();
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public FoodType getType() {
        return type;
    }

    public static int getFoodSize() {
        return FOOD_SIZE;
    }

    public boolean checkCollision(SnakeSegment head) {
        int headX = head.getX();
        int headY = head.getY();
        return Math.abs(headX - x) < SEGMENT_SIZE && Math.abs(headY - y) < SEGMENT_SIZE;
    }
}
