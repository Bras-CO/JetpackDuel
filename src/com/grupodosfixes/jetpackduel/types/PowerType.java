package com.grupodosfixes.jetpackduel.types;

public enum PowerType {

    FLAME(20, 0, 0, EffectType.ON_FIRE, 5, "flame_hit_player_opponent"),
    ARMOR(0, 0, 10, EffectType.SHIELDED, 5, "armor_power_up_player"),
    LIGHTNING_STRIKE(25, 0, 0, EffectType.EMPOWERED, 5, "lightning_opponent"),
    HEART(0, 20, 0, null, 0, "health_heart");

    private final int damage;
    private final int heal;
    private final int armor;
    private final EffectType effect;
    private final int effectSeconds;
    private final String sound;

    PowerType(int damage, int heal, int armor, EffectType effect, int effectSeconds, String sound) {
        this.damage = damage;
        this.heal = heal;
        this.armor = armor;
        this.effect = effect;
        this.effectSeconds = effectSeconds;
        this.sound = sound;
    }

    public String getSound() {
        return sound;
    }

    public int getEffectSeconds() {
        return effectSeconds;
    }

    public int getDamage() {
        return damage;
    }

    public int getHeal() {
        return heal;
    }

    public int getArmor() {
        return armor;
    }

    public EffectType getEffect() {
        return effect;
    }

    public static PowerType randomPower() {
        PowerType[] powers = PowerType.values();
        int randomIndex = (int) (Math.random() * powers.length);
        return powers[randomIndex];
    }
}
