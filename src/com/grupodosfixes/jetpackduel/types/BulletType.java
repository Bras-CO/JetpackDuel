package com.grupodosfixes.jetpackduel.types;

public enum BulletType {

    NORMAL(2, "images/projectiles/player_bullet_wind.png", 48, null, 0),
    FIRE(12, "images/projectiles/player_bullet_fire.png", 48, EffectType.ON_FIRE, 3);

    private final int damage;
    private final String imagePath;
    private final int size;
    private final EffectType effect;
    private final int effectSeconds;

    BulletType(int damage, String imagePath, int size, EffectType effect, int effectSeconds) {
        this.damage = damage;
        this.imagePath = imagePath;
        this.size = size;
        this.effect = effect;
        this.effectSeconds = effectSeconds;
    }

    public int getDamage() { return damage; }
    public String getImagePath() { return imagePath; }
    public int getWidth() { return size; }
    public int getHeight() { return size; }
    public EffectType getEffect() { return effect; }
    public int getEffectSeconds() { return effectSeconds; }
    public boolean hasEffect() { return effect != null; }
}