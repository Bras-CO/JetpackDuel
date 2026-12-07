package com.grupodosfixes.jetpackduel.characters;

public class Opponent extends Character {

    private static final String DEFAULT_IMAGE = "images/characters/opponent1.png";

    private final MovementStrategy movementStrategy;

    public Opponent(int x, int y, int width, int height, double speed, int minY, int maxY) {
        this(x, y, width, height, speed, minY, maxY, BASE_HP);
    }

    public Opponent(int x, int y, int width, int height, double speed, int minY, int maxY, int maxHp) {
        this(x, y, width, height, speed, minY, maxY, maxHp, new RandomMovement(minY, maxY));
    }

    public Opponent(int x, int y, int width, int height, double speed, int minY, int maxY, int maxHp,
                    MovementStrategy movementStrategy) {
        this(x, y, width, height, speed, minY, maxY, maxHp, movementStrategy, DEFAULT_IMAGE);
    }

    public Opponent(int x, int y, int width, int height, double speed, int minY, int maxY, int maxHp,
                    MovementStrategy movementStrategy, String imagePath) {
        super(x, y, width, height, speed, imagePath);

        if (speed <= 0) {
            throw new IllegalArgumentException("Speed must be positive");
        }
        if (minY > maxY) {
            throw new IllegalArgumentException("minY must not be greater than maxY");
        }

        setMaxHp(maxHp);
        this.y = Math.max(minY, Math.min(maxY, y));
        this.movementStrategy = movementStrategy;
    }

    @Override
    public void update() {
        movementStrategy.move(this);
    }
}