package com.grupodosfixes.jetpackduel.types;

public enum ProjectileType {

    FLAME(20, 15, EffectType.ON_FIRE, 3, "resources/images/projectiles/fireball.png", "flame_hit_player_opponent"),       // Flame has regular speed and regular damage;
    BOULDER(35, 10, EffectType.IMMOBILIZED, 2, "resources/images/projectiles/boulder.png", "boulder_hit_opponent"),     // Boulder is slower, but does more damage;
    LIGHTNING(15, 20, EffectType.SHOCKED, 1, "resources/images/projectiles/lightning.png", "lightning_opponent"),     // Lightning is the fastest, but deals less damage;
    ICE_BALL(20, 15, EffectType.SLOWED, 2, "resources/images/projectiles/ice_ball.png", "ice_ball_hit");    // Ice Ball has regular speed and regular damage;

    private final int damage;
    private final int speed;
    private final EffectType effect;
    private final int effectSeconds;
    private final String imagePath;
    private final int width;
    private final int height;
    private final String hitSound;

    ProjectileType(int damage, int speed, EffectType effect, int effectSeconds, String imagePath, String hitSound) {
        this.damage = damage;
        this.speed = speed;
        this.effect = effect;
        this.effectSeconds = effectSeconds;
        this.imagePath = imagePath;
        this.width = 64;
        this.height = 42;
        this.hitSound = hitSound;
    }

    public String getHitSound() {
        return hitSound;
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
