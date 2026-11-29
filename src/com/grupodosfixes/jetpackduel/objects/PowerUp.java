package com.grupodosfixes.jetpackduel.objects;

import com.codeforall.online.simplegraphics.pictures.Picture;
import com.grupodosfixes.jetpackduel.characters.Opponent;
import com.grupodosfixes.jetpackduel.characters.Player;
import com.grupodosfixes.jetpackduel.effects.StatusEffect;
import com.grupodosfixes.jetpackduel.types.PowerType;

public class PowerUp implements Collidable{

    private static final int SPEED = 10;

    private PowerType type;
    private int lifetimeTicks;
    private int x;
    private int y;
    private Picture sprite;

    public PowerUp(PowerType type, int lifetimeTicks, int x, int y) {
        this.type = type;
        this.lifetimeTicks = lifetimeTicks;
        this.x = x;
        this.y = y;
        this.sprite = new Picture(x, y, getImagePath());
        sprite.draw();
    }

    public PowerType getType() {
        return type;
    }

    public void move() {
        sprite.translate(-SPEED, 0);
        x -= SPEED;
        lifetimeTicks--;
    }

    public boolean isExpired() {
        return lifetimeTicks <= 0;
    }

    public void delete() {
        sprite.delete();
    }

    public void apply(Player player, Opponent opponent) {
        if (type.getHeal() > 0) {
            player.heal(type.getHeal());
        }
        if (type.getDamage() > 0) {
            opponent.takeDamage(type.getDamage());
        }
        switch (type) {
            case ARMOR:
                player.applyEffect(new StatusEffect(type.getEffect(), type.getEffectSeconds()));
                break;
            case FLAME:
                opponent.applyEffect(new StatusEffect(type.getEffect(), type.getEffectSeconds()));
                break;
            case LIGHTNING_STRIKE:
                player.applyEffect(new StatusEffect(type.getEffect(), type.getEffectSeconds()));
                break;
            case HEART:
                break;
        }
    }

    private String getImagePath() {
        switch (type) {
            case HEART:
                return "resources/images/power_ups/heart.png";
            case ARMOR:
                return "resources/images/power_ups/shield.png";
            case FLAME:
                return "resources/images/power_ups/player_flame.png";
            case LIGHTNING_STRIKE:
                return "resources/images/power_ups/player_lightning.png";
            default:
                return "resources/images/power_ups/heart.png";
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

