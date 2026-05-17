package com.designpatterns.game.decorator;

/**
 * Concrete Decorator - Weapon Upgrade power-up
 * Increases attack power of the character
 */
public class WeaponUpgradeDecorator extends CharacterDecorator {
    private static final int ATTACK_BONUS = 15;
    private static final long DURATION = 25000; // 25 seconds

    public WeaponUpgradeDecorator(Character character) {
        super(character, DURATION);
        logger.info("WeaponUpgrade applied to {}", getCharacterName());
    }

    @Override
    public int getAttackPower() {
        return wrappedCharacter.getAttackPower() + ATTACK_BONUS;
    }

    @Override
    public String getDescription() {
        return wrappedCharacter.getDescription() + " [Weapon Upgrade]";
    }

    @Override
    public double getPrice() {
        return wrappedCharacter.getPrice() + 40.0;
    }

    @Override
    public String getDecoratorName() {
        return "WeaponUpgrade";
    }

    private String getCharacterName() {
        if (wrappedCharacter instanceof BaseCharacter) {
            return ((BaseCharacter) wrappedCharacter).getName();
        }
        return "Character";
    }
}
