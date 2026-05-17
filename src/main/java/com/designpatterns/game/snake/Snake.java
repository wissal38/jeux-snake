package com.designpatterns.game.snake;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents the snake in the game
 */
public class Snake {
    private List<SnakeSegment> body;
    private Direction direction;
    private Direction nextDirection;
    private static final int SEGMENT_SIZE = 20;

    public enum Direction {
        UP(0, -1), DOWN(0, 1), LEFT(-1, 0), RIGHT(1, 0);

        private final int dx;
        private final int dy;

        Direction(int dx, int dy) {
            this.dx = dx;
            this.dy = dy;
        }

        public int getDx() {
            return dx;
        }

        public int getDy() {
            return dy;
        }
    }

    public Snake(int startX, int startY) {
        this.body = new ArrayList<>();
        this.direction = Direction.RIGHT;
        this.nextDirection = Direction.RIGHT;

        // Initialize snake with 3 segments
        body.add(new SnakeSegment(startX, startY));
        body.add(new SnakeSegment(startX - SEGMENT_SIZE, startY));
        body.add(new SnakeSegment(startX - 2 * SEGMENT_SIZE, startY));
    }

    public void setDirection(Direction newDirection) {
        // Prevent reversing into itself
        if ((direction == Direction.UP && newDirection == Direction.DOWN) ||
            (direction == Direction.DOWN && newDirection == Direction.UP) ||
            (direction == Direction.LEFT && newDirection == Direction.RIGHT) ||
            (direction == Direction.RIGHT && newDirection == Direction.LEFT)) {
            return;
        }
        this.nextDirection = newDirection;
    }

    public void update() {
        direction = nextDirection;

        // Calculate new head position
        SnakeSegment head = body.get(0);
        int newX = head.getX() + direction.getDx() * SEGMENT_SIZE;
        int newY = head.getY() + direction.getDy() * SEGMENT_SIZE;

        // Add new head
        SnakeSegment newHead = new SnakeSegment(newX, newY);
        body.add(0, newHead);

        // Remove tail (unless we just ate something)
        // This will be handled by addSegment() method
    }

    public void addSegment() {
        // When snake eats food, we don't remove the tail
        // This is handled by not calling removeTail() in update
    }

    public void removeTail() {
        if (body.size() > 1) {
            body.remove(body.size() - 1);
        }
    }

    public SnakeSegment getHead() {
        return body.get(0);
    }

    public List<SnakeSegment> getBody() {
        return body;
    }

    public boolean checkSelfCollision() {
        SnakeSegment head = getHead();
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        return false;
    }

    public boolean checkWallCollision(int width, int height) {
        SnakeSegment head = getHead();
        return head.getX() < 0 || head.getX() >= width ||
               head.getY() < 0 || head.getY() >= height;
    }

    public int getLength() {
        return body.size();
    }

    public Direction getDirection() {
        return direction;
    }
}
