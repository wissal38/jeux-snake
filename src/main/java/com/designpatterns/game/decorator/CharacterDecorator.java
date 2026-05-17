package com.designpatterns.game.decorator;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Decorator Pattern - Abstract decorator
 * Base class for all character decorators
 */
public abstract class CharacterDecorator implements Character {
    protected static final Logger logger = LogManager.getLogger("com.designpatterns.game.decorator");
    protected Character wrappedCharacter;
    protected long applicationTime;
    protected long duration; // in milliseconds

    public CharacterDecorator(Character character) {
        this.wrappedCharacter = character;
        this.applicationTime = System.currentTimeMillis();
    }

    public CharacterDecorator(Character character, long durationMs) {
        this.wrappedCharacter = character;
        this.applicationTime = System.currentTimeMillis();
        this.duration = durationMs;
    }

    @Override
    public int getHealth() {
        return wrappedCharacter.getHealth();
    }

    @Override
    public int getSpeed() {
        return wrappedCharacter.getSpeed();
    }

    @Override
    public int getAttackPower() {
        return wrappedCharacter.getAttackPower();
    }

    @Override
    public String getDescription() {
        return wrappedCharacter.getDescription();
    }

    @Override
    public double getPrice() {
        return wrappedCharacter.getPrice();
    }

    public boolean isExpired() {
        if (duration == 0) return false;
        return System.currentTimeMillis() - applicationTime > duration;
    }

    public long getElapsedTime() {
        return System.currentTimeMillis() - applicationTime;
    }

    public abstract String getDecoratorName();
}
