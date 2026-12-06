package com.grupodosfixes.jetpackduel.characters;

import com.grupodosfixes.jetpackduel.types.GameMode;

public class OpponentFactory {

    private static final double HP_INCREASE_PER_OPPONENT = 0.1; // 10% increase per opponent
    private static final double SPEED_INCREASE_PER_OPPONENT = 0.1; // 10% increase per opponent
    private static final double PROJECTILE_SPEED_INCREASE_PER_OPPONENT = 0.1; // 10% increase per opponent
    private static final int EVASIVE_START_LEVEL = 4;

    private final int x;
    private final int y;
    private final int width;
    private final int height;
    private final int minY;
    private final int maxY;
    private final double baseSpeed;
    private final GameMode mode;
    private final Player player;

    private static final String[] OPPONENT_IMAGES = {
            "images/characters/opponent1.png",
            "images/characters/opponent2.png",
            "images/characters/opponent3.png"
    };

    private int opponentsCreated;

    public OpponentFactory(int x, int y, int width, int height, double baseSpeed, int minY, int maxY, GameMode mode, Player player) {

        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.baseSpeed = baseSpeed;
        this.minY = minY;
        this.maxY = maxY;
        this.mode = mode;
        this.player = player;
    }

    public Opponent createNextOpponent() {
        int level = opponentsCreated;

        double speed = baseSpeed * Math.pow(1 + SPEED_INCREASE_PER_OPPONENT, level);
        int maxHp = (int) Math.round(Character.BASE_HP * Math.pow(1 + HP_INCREASE_PER_OPPONENT, level));

        MovementStrategy movementStrategy = (mode == GameMode.ENDLESS && level >= EVASIVE_START_LEVEL) ? new EvasiveMovement(player, minY, maxY) : new RandomMovement(minY, maxY);

        String imagePath = OPPONENT_IMAGES[level % OPPONENT_IMAGES.length];

        opponentsCreated++;

        return new Opponent(x, y, width, height, speed, minY, maxY, maxHp, movementStrategy, imagePath);
    }

    public double getCurrentProjectileSpeedMultiplier() {
        int currentLevel = Math.max(0, opponentsCreated - 1);
        return Math.pow(1 + PROJECTILE_SPEED_INCREASE_PER_OPPONENT, currentLevel);
    }
}