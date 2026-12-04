package com.grupodosfixes.jetpackduel.characters;

public class OpponentFactory {

    private static final double HP_INCREASE_PER_OPPONENT = 0.1; // 10% increase per opponent
    private static final double SPEED_INCREASE_PER_OPPONENT = 0.1; // 10% increase per opponent
    private static final double PROJECTILE_SPEED_INCREASE_PER_OPPONENT = 0.1; // 10% increase per opponent

    private final int x;
    private final int y;
    private final int width;
    private final int height;
    private final int minY;
    private final int maxY;
    private final double baseSpeed;

    private int opponentsCreated;

    public OpponentFactory(int x, int y, int width, int height, double baseSpeed, int minY, int maxY) {

        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.baseSpeed = baseSpeed;
        this.minY = minY;
        this.maxY = maxY;
    }

    public Opponent createNextOpponent() {
        int level = opponentsCreated;

        double speed = baseSpeed * Math.pow(1 + SPEED_INCREASE_PER_OPPONENT, level);
        int maxHp = (int) Math.round(Character.BASE_HP * Math.pow(1 + HP_INCREASE_PER_OPPONENT, level));

        opponentsCreated++;

        return new Opponent(x, y, width, height, speed, minY, maxY, maxHp);
    }

    public double getCurrentProjectileSpeedMultiplier() {
        int currentLevel = Math.max(0, opponentsCreated - 1);
        return Math.pow(1 + PROJECTILE_SPEED_INCREASE_PER_OPPONENT, currentLevel);
    }
}