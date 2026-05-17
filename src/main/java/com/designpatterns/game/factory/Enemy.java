package com.designpatterns.game.factory;

import com.designpatterns.game.composite.LeafGameObject;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Enemy class - represents a game enemy
 */
public class Enemy extends LeafGameObject {
    private static final Logger logger = LogManager.getLogger("com.designpatterns.game");
    private int health;
    private int speed;
    private int attackPower;
    private EnemyType type;

    public Enemy(String name, double x, double y, int health, int speed, int attackPower, EnemyType type) {
        super(name, x, y, 30, 30);
        this.health = health;
        this.speed = speed;
        this.attackPower = attackPower;
        this.type = type;
        logger.info("Enemy created: {} at ({}, {})", name, x, y);
    }

    @Override
    public void update() {
        // Enemy AI logic
    }

    @Override
    public void render() {
        // Enemy rendering logic
    }

    public int getHealth() {
        return health;
    }

    public void takeDamage(int damage) {
        this.health -= damage;
        if (health <= 0) {
            logger.info("Enemy {} defeated", name);
        }
    }

    public int getSpeed() {
        return speed;
    }

    public int getAttackPower() {
        return attackPower;
    }

    public EnemyType getType() {
        return type;
    }

    public boolean isAlive() {
        return health > 0;
    }
}
