package com.designpatterns.game.composite;

import javafx.geometry.Bounds;
import java.util.ArrayList;
import java.util.List;

/**
 * Composite - Container for game objects
 * Can contain both leaf and composite objects
 */
public class CompositeGameObject implements GameObject {
    protected String name;
    protected List<GameObject> children;
    protected double x;
    protected double y;

    public CompositeGameObject(String name) {
        this.name = name;
        this.children = new ArrayList<>();
        this.x = 0;
        this.y = 0;
    }

    @Override
    public void update() {
        for (GameObject child : children) {
            child.update();
        }
    }

    @Override
    public void render() {
        for (GameObject child : children) {
            child.render();
        }
    }

    @Override
    public void add(GameObject child) {
        children.add(child);
    }

    @Override
    public void remove(GameObject child) {
        children.remove(child);
    }

    @Override
    public GameObject getChild(int index) {
        if (index >= 0 && index < children.size()) {
            return children.get(index);
        }
        return null;
    }

    @Override
    public int getChildCount() {
        return children.size();
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Bounds getBounds() {
        // Composite bounds encompass all children
        if (children.isEmpty()) {
            return null;
        }
        double minX = Double.MAX_VALUE;
        double minY = Double.MAX_VALUE;
        double maxX = Double.MIN_VALUE;
        double maxY = Double.MIN_VALUE;

        for (GameObject child : children) {
            Bounds bounds = child.getBounds();
            if (bounds != null) {
                minX = Math.min(minX, bounds.getMinX());
                minY = Math.min(minY, bounds.getMinY());
                maxX = Math.max(maxX, bounds.getMaxX());
                maxY = Math.max(maxY, bounds.getMaxY());
            }
        }

        return new javafx.geometry.BoundingBox(minX, minY, maxX - minX, maxY - minY);
    }

    @Override
    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public double getX() {
        return x;
    }

    @Override
    public double getY() {
        return y;
    }
}
