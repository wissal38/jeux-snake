package com.designpatterns.game.decorator;

/**
 * Concrete Decorator - Shield power-up
 * Increases health of the character
 */
public class ShieldDecorator extends CharacterDecorator {
    private static final int SHIELD_BONUS = 50;
    private static final long DURATION = 30000; // 30 seconds

    public ShieldDecorator(Character character) {
        super(character, DURATION);
        logger.info("Shield applied to {}", getCharacterName());
    }

    @Override
    public int getHealth() {
        return wrappedCharacter.getHealth() + SHIELD_BONUS;
    }

    @Override
    public String getDescription() {
        return wrappedCharacter.getDescription() + " [Shield]";
    }

    @Override
    public double getPrice() {
        return wrappedCharacter.getPrice() + 50.0;
    }

    @Override
    public String getDecoratorName() {
        return "Shield";
    }

    private String getCharacterName() {
        if (wrappedCharacter instanceof BaseCharacter) {
            return ((BaseCharacter) wrappedCharacter).getName();
        }
        return "Character";
    }
}
