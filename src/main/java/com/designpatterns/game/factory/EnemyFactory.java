package com.designpatterns.game.factory;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Factory Pattern - Enemy Factory
 * Creates different types of enemies based on type parameter
 */
public class EnemyFactory {
    private static final Logger logger = LogManager.getLogger("com.designpatterns.game");

    /**
     * Creates an enemy of the specified type
     */
    public static Enemy createEnemy(EnemyType type, double x, double y) {
        Enemy enemy = new Enemy(
            type.getName(),
            x,
            y,
            type.getHealth(),
            type.getSpeed(),
            type.getAttackPower(),
            type
        );
        logger.info("Enemy factory created: {} (type: {})", type.getName(), type);
        return enemy;
    }

    /**
     * Creates a random enemy at specified position
     */
    public static Enemy createRandomEnemy(double x, double y) {
        EnemyType[] types = EnemyType.values();
        EnemyType randomType = types[(int) (Math.random() * types.length)];
        return createEnemy(randomType, x, y);
    }

    /**
     * Creates multiple enemies of the same type
     */
    public static Enemy[] createEnemyWave(EnemyType type, int count, double startX, double startY) {
        Enemy[] enemies = new Enemy[count];
        for (int i = 0; i < count; i++) {
            enemies[i] = createEnemy(type, startX + (i * 50), startY);
        }
        logger.info("Enemy wave created: {} x {} enemies", count, type.getName());
        return enemies;
    }
}
