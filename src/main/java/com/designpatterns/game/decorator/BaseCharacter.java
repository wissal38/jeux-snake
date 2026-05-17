package com.designpatterns.game.decorator;

/**
 * Concrete Component - Base character implementation
 */
public class BaseCharacter implements Character {
    private String name;
    private int health;
    private int speed;
    private int attackPower;

    public BaseCharacter(String name) {
        this.name = name;
        this.health = 100;
        this.speed = 5;
        this.attackPower = 10;
    }

    @Override
    public int getHealth() {
        return health;
    }

    @Override
    public int getSpeed() {
        return speed;
    }

    @Override
    public int getAttackPower() {
        return attackPower;
    }

    @Override
    public String getDescription() {
        return name;
    }

    @Override
    public double getPrice() {
        return 0.0;
    }

    public String getName() {
        return name;
    }
}
