package com.grupodosfixes.jetpackduel.characters;

public class EvasiveMovement implements MovementStrategy {

    private final Player player;
    private final int minY;
    private final int maxY;
    private double positionY;
    private double targetY;
    private boolean initialized;

    public EvasiveMovement(Player player, int minY, int maxY) {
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
            targetY = Math.abs(positionY - minY) <= Math.abs(positionY - maxY) ? minY : maxY;
            initialized = true;
        }

        double playerCenterY = player.getY() + player.getHeight() / 2.0;
        double opponentHalfHeight = opponent.getHeight() / 2.0;

        double distanceAtMin = Math.abs(playerCenterY - (minY + opponentHalfHeight));
        double distanceAtMax = Math.abs(playerCenterY - (maxY + opponentHalfHeight));

        if  (distanceAtMin > distanceAtMax) {
            targetY = minY;
        } else if (distanceAtMin < distanceAtMax) {
            targetY = maxY;
        }

        double distanceToTarget = targetY - positionY;
        positionY += Math.signum(distanceToTarget) * Math.min(opponent.getSpeed(), Math.abs(distanceToTarget));

        opponent.y = (int) Math.round(positionY);
        opponent.updateSpritePosition();
    }
}
