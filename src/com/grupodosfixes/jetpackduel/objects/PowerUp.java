package com.grupodosfixes.jetpackduel.objects;

import com.codeforall.online.simplegraphics.pictures.Picture;
import com.grupodosfixes.jetpackduel.characters.Player;
import com.grupodosfixes.jetpackduel.effects.StatusEffect;
import com.grupodosfixes.jetpackduel.types.PowerType;

public class PowerUp implements Collidable {

    private static final int SPEED = 10;
    private static final int WIDTH = 64;
    private static final int HEIGHT = 42;

    private final PowerType type;
    private int lifetimeTicks;
    private int x;
    private final int y;
    private final Picture sprite;

    public PowerUp(PowerType type, int lifetimeTicks, int x, int y) {
        this.type = type;
        this.lifetimeTicks = lifetimeTicks;
        this.x = x;
        this.y = y;

        sprite = new Picture(x, y, getImagePath());
        sprite.translate((WIDTH - sprite.getWidth()) / 2.0, (HEIGHT - sprite.getHeight()) / 2.0);
        sprite.draw();
    }

    public PowerType getType() { return type; }

    public void move() {
        sprite.translate(-SPEED, 0);
        x -= SPEED;
        lifetimeTicks--;
    }

    public boolean isExpired() { return lifetimeTicks <= 0; }
    public void delete() { sprite.delete(); }

    public void apply(Player player) {
        player.heal(type.getHeal());
        if (type == PowerType.ARMOR) player.clearNegativeEffects();
        if (type == PowerType.FLAME) player.giveFireBullets(type.getEffectSeconds());
        if (type.getEffect() != null) {
            player.applyEffect(new StatusEffect(type.getEffect(), type.getEffectSeconds()));
        }
    }

    private String getImagePath() {
        switch (type) {
            case ARMOR: return "images/power_ups/player_shield.png";
            case FLAME: return "images/power_ups/player_flame.png";
            case LIGHTNING_STRIKE: return "images/power_ups/player_lightning.png";
            default: return "images/power_ups/heart.png";
        }
    }

    @Override
    public int getX() {
        return x;
    }

    @Override
    public int getY() {
        return y;
    }

    @Override
    public int getWidth() {
        return sprite.getWidth();
    }

    @Override
    public int getHeight() {
        return sprite.getHeight();
    }
}

