package com.grupodosfixes.jetpackduel.types;

public enum ProjectileType {

    FLAME(20, 15, EffectType.ON_FIRE, 3, "images/projectiles/fireball.png", "flame_hit_player_opponent", 64,  42,  0),
    BOULDER(35, 5, EffectType.IMMOBILIZED, 2, "images/projectiles/big_boulder.png", "boulder_hit_opponent", 200,  200, 20),
    LIGHTNING(15, 20, EffectType.SHOCKED, 1, "images/projectiles/lightning.png", "lightning_opponent", 64,  42,  0),
    ICE_BALL(20, 15, EffectType.SLOWED, 2, "images/projectiles/ice_ball.png", "ice_ball_hit", 64,  42,  0);

    private final int damage;
    private final int speed;
    private final EffectType effect;
    private final int effectSeconds;
    private final String imagePath;
    private final String hitSound;
    private final int width;
    private final int height;
    private final int maxHealth;


    ProjectileType(int damage, int speed, EffectType effect, int effectSeconds, String imagePath, String hitSound, int width, int height, int maxHealth) {
        this.damage = damage;
        this.speed = speed;
        this.effect = effect;
        this.effectSeconds = effectSeconds;
        this.imagePath = imagePath;
        this.hitSound = hitSound;
        this.width = width;
        this.height = height;
        this.maxHealth = maxHealth;
    }


    public boolean isDestructible() {
        return maxHealth > 0;
    }

    public int getMaxHealth() {
        return maxHealth;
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
