package com.designpatterns.game.factory;

/**
 * Enum for different enemy types
 */
public enum EnemyType {
    GOBLIN("Goblin", 30, 2, 5),
    ORC("Orc", 60, 1, 10),
    DRAGON("Dragon", 150, 3, 25),
    SKELETON("Skeleton", 40, 2, 8);

    private final String name;
    private final int health;
    private final int speed;
    private final int attackPower;

    EnemyType(String name, int health, int speed, int attackPower) {
        this.name = name;
        this.health = health;
        this.speed = speed;
        this.attackPower = attackPower;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getSpeed() {
        return speed;
    }

    public int getAttackPower() {
        return attackPower;
    }
}
