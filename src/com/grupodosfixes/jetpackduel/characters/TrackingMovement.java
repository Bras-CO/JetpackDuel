package com.grupodosfixes.jetpackduel.characters;

public class TrackingMovement implements MovementStrategy {

    private final Player player;
    private final int minY;
    private final int maxY;
    private double positionY;
    private boolean initialized;

    public TrackingMovement(Player player, int minY, int maxY) {
        if (minY > maxY) {
            throw new IllegalArgumentException("minY must not be greater than maxY");
        }
        this.player = player;
        this.minY = minY;
        this.maxY = maxY;
    }

    @Override
    public void move(Opponent opponent) {
        if (!initialized) {
            positionY = opponent.getY();
            initialized = true;
        }

        double targetY = player.getY() + player.getHeight() / 2.0 - opponent.getHeight() / 2.0;
        targetY = Math.max(minY, Math.min(maxY, targetY));

        double distance = targetY - positionY;
        positionY += Math.signum(distance) * Math.min(opponent.getSpeed(), Math.abs(distance));

        opponent.y = (int) Math.round(positionY);
        opponent.updateSpritePosition();
    }
}
