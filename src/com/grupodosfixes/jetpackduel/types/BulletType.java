package com.grupodosfixes.jetpackduel.types;

import com.codeforall.online.simplegraphics.graphics.Color;

public enum BulletType {

    NORMAL( 2, Color.YELLOW,   48,   14,   null,               0),
    FIRE(   20, Color.ORANGE,   48,   14,   EffectType.ON_FIRE, 3);

    private final int damage;
    private final Color color;
    private final int width;
    private final int height;
    private final EffectType effect;
    private final int effectSeconds;

    BulletType(int damage, Color color, int width, int height, EffectType effect, int effectSeconds) {
        this.damage = damage;
        this.color = color;
        this.width = width;
        this.height = height;
        this.effect = effect;
        this.effectSeconds = effectSeconds;
    }

    public int getDamage() { return damage; }
    public Color getColor() { return color; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public EffectType getEffect() { return effect; }
    public int getEffectSeconds() { return effectSeconds; }
    public boolean hasEffect() { return effect != null; }
}