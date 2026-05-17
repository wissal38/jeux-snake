package com.designpatterns.game.decorator;

/**
 * Decorator Pattern - Component interface
 * Represents a game character with basic properties
 */
public interface Character {
    int getHealth();
    int getSpeed();
    int getAttackPower();
    String getDescription();
    double getPrice();
}
