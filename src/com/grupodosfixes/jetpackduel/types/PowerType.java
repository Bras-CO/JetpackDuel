package com.grupodosfixes.jetpackduel.types;

public enum PowerType {

    FLAME( 0, null, 10, "flame_hit_player_opponent"),
    ARMOR( 0, EffectType.SHIELDED, 5, "armor_power_up_player"),
    LIGHTNING_STRIKE(0, EffectType.HASTE, 5, "lightning_opponent"),
    HEART( 25, null, 0, "health_heart");

    private final int heal;
    private final EffectType effect;
    private final int effectSeconds;
    private final String sound;

    PowerType(int heal, EffectType effect, int effectSeconds, String sound) {
        this.heal = heal;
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

    public int getHeal() {
        return heal;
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
