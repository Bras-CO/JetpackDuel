package com.grupodosfixes.jetpackduel.types;

public enum ProjectileType {

    FLAME(10, 8, EffectType.ON_FIRE, 5, "JetpackDuel/resources/images/projectiles/fireball.png"),       // Flame has regular speed and regular damage;
    BOULDER(15, 5, EffectType.IMMOBILIZED, 2, "JetpackDuel/resources/images/projectiles/boulder.png"),     // Boulder is slower, but does more damage;
    LIGHTNING(7, 10, EffectType.SHOCKED, 5, "JetpackDuel/resources/images/projectiles/lightning.png"),     // Lightning is the fastest, but deals less damage;
    ICE_BALL(10, 8, EffectType.SLOWED, 5, "JetpackDuel/resources/images/projectiles/ice_ball.png");    // Ice Ball has regular speed and regular damage;

    private final int damage;
    private final int speed;
    private final EffectType effect;
    private final int effectSeconds;
    private final String imagePath;
    private final int width;
    private final int height;

    ProjectileType(int damage, int speed, EffectType effect, int effectSeconds, String imagePath) {
        this.damage = damage;
        this.speed = speed;
        this.effect = effect;
        this.effectSeconds = effectSeconds;
        this.imagePath = imagePath;
        this.width = 64;
        this.height = 42;
    }

    public int getDamage() {
        return damage;
    }

    public int getSpeed() {
        return speed;
    }

    public int getEffectSeconds() {
        return effectSeconds;
    }

    public String getImagePath() {
        return this.imagePath;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public EffectType getEffect() {
        return effect;
    }

    public static ProjectileType randomProjectile() {
        ProjectileType[] projectile = ProjectileType.values();
        int randomIndex = (int) (Math.random() * projectile.length);
        return projectile[randomIndex];
    }
}
