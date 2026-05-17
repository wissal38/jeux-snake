package com.designpatterns.game.composite;

import javafx.geometry.Bounds;

/**
 * Composite Pattern - Component interface
 * Represents a game object that can be composed or leaf
 */
public interface GameObject {
    void update();
    void render();
    void add(GameObject child);
    void remove(GameObject child);
    GameObject getChild(int index);
    int getChildCount();
    String getName();
    Bounds getBounds();
    void setPosition(double x, double y);
    double getX();
    double getY();
}
