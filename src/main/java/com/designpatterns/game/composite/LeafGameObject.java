package com.designpatterns.game.composite;

import javafx.geometry.Bounds;
import javafx.geometry.BoundingBox;

/**
 * Leaf - Terminal game object that cannot contain children
 */
public abstract class LeafGameObject implements GameObject {
    protected String name;
    protected double x;
    protected double y;
    protected double width;
    protected double height;

    public LeafGameObject(String name, double x, double y, double width, double height) {
        this.name = name;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    @Override
    public void add(GameObject child) {
        throw new UnsupportedOperationException("Leaf objects cannot have children");
    }

    @Override
    public void remove(GameObject child) {
        throw new UnsupportedOperationException("Leaf objects cannot have children");
    }

    @Override
    public GameObject getChild(int index) {
        return null;
    }

    @Override
    public int getChildCount() {
        return 0;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Bounds getBounds() {
        return new BoundingBox(x, y, width, height);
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

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }
}
