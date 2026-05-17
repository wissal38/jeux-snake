package com.designpatterns.game.snake;

/**
 * Represents a single segment of the snake
 */
public class SnakeSegment {
    private int x;
    private int y;
    private static final int SEGMENT_SIZE = 20;

    public SnakeSegment(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public static int getSegmentSize() {
        return SEGMENT_SIZE;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof SnakeSegment)) return false;
        SnakeSegment other = (SnakeSegment) obj;
        return this.x == other.x && this.y == other.y;
    }
}
