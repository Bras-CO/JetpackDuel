package com.grupodosfixes.jetpackduel.characters;

public class Opponent extends Character {

    private final int minY;
    private final int maxY;
    private int direction = 1; // 1 for down, -1 for up
    private int pauseTicks;

    public Opponent(int x, int y, int width, int height, int speed, int minY, int maxY) {
        super(x, y, width, height, speed, "JetpackDuel/resources/images/characters/opponent.png");

        if (speed <= 0) {
            throw new IllegalArgumentException("Speed must be positive");
        }
        if (minY > maxY) {
            throw new IllegalArgumentException("minY must not be greater than maxY");
        }

        this.minY = minY;
        this.maxY = maxY;
        this.y  = Math.max(minY, Math.min(maxY, y));
    }

    @Override
    public void update() {
        if (pauseTicks > 0) {
            pauseTicks--;
            return;
        }

        y += direction * speed;

        if (y <= minY) {
            y = minY;
            direction = 1; // Change direction to down
            pauseAndChangeDirection();
        } else if (y >= maxY) {
            y = maxY;
            direction = -1; // Change direction to up
            pauseAndChangeDirection();
        } else if (Math.random() < 0.01) { // 1% chance to change direction randomly
            direction = direction == 1 ? -1 : 1; // Toggle direction
            pauseAndChangeDirection();
        }
        updateSpritePosition();
    }

    private void pauseAndChangeDirection() {
        pauseTicks = 8 + (int)(Math.random() * 23); // Pause for 8 to 30 ticks
    }
}
