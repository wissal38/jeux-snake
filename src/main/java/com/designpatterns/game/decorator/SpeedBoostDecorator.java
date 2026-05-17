package com.designpatterns.game.decorator;

/**
 * Concrete Decorator - Speed Boost power-up
 * Increases speed of the character
 */
public class SpeedBoostDecorator extends CharacterDecorator {
    private static final int SPEED_BONUS = 5;
    private static final long DURATION = 20000; // 20 seconds

    public SpeedBoostDecorator(Character character) {
        super(character, DURATION);
        logger.info("SpeedBoost applied to {}", getCharacterName());
    }

    @Override
    public int getSpeed() {
        return wrappedCharacter.getSpeed() + SPEED_BONUS;
    }

    @Override
    public String getDescription() {
        return wrappedCharacter.getDescription() + " [Speed Boost]";
    }

    @Override
    public double getPrice() {
        return wrappedCharacter.getPrice() + 30.0;
    }

    @Override
    public String getDecoratorName() {
        return "SpeedBoost";
    }

    private String getCharacterName() {
        if (wrappedCharacter instanceof BaseCharacter) {
            return ((BaseCharacter) wrappedCharacter).getName();
        }
        return "Character";
    }
}
