package com.grupodosfixes.jetpackduel.characters;

public class RandomMovement implements MovementStrategy {

    private final int minY;
    private final int maxY;
    private int direction = 1; // 1 for down, -1 for up
    private int pauseTicks;
    private double positionY;
    private boolean initialized;

    public RandomMovement(int minY, int maxY) {
        if (minY > maxY) {
            throw new IllegalArgumentException("minY must not be greater than maxY");
        }
        this.minY = minY;
        this.maxY = maxY;
    }

    @Override
    public void move(Opponent opponent) {
        if (!initialized) {
            positionY = opponent.getY();
            initialized = true;
        }

        if (pauseTicks > 0) {
            pauseTicks--;
            return;
        }

        positionY += direction * opponent.getSpeed();

        if (positionY <= minY) {
            positionY = minY;
            direction = 1; // Change direction to down
            pauseAndChangeDirection();
        } else if (positionY >= maxY) {
            positionY = maxY;
            direction = -1; // Change direction to up
            pauseAndChangeDirection();
        } else if (Math.random() < 0.01) { // 1% chance to change direction randomly
            direction = direction == 1 ? -1 : 1; // Toggle direction
            pauseAndChangeDirection();
        }
        opponent.y = (int) Math.round(positionY);
        opponent.updateSpritePosition();
    }

    private void pauseAndChangeDirection() {
        pauseTicks = 8 + (int) (Math.random() * 23);
    }
}
