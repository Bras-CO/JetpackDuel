package com.grupodosfixes.jetpackduel.effects;

import com.grupodosfixes.jetpackduel.GameConfig;
import com.grupodosfixes.jetpackduel.types.EffectType;

public class StatusEffect {

    private final EffectType effect;
    private int ticksRemaining;
    private int ticksElapsed;
    private int fireDamageTicksDelivered = 0;

    public StatusEffect(EffectType effect, int seconds) {
        this.effect = effect;
        this.ticksRemaining = seconds * GameConfig.TICKS_PER_SECOND;
        this.ticksElapsed = 0;
    }

    public EffectType getEffect() {
        return effect;
    }

    public void update() {
        ticksRemaining--;
        ticksElapsed++;
    }

    public boolean isExpired() {
        return ticksRemaining <= 0;
    }

    public boolean isFireDamageTick() {
        return ticksElapsed % GameConfig.TICKS_PER_SECOND == 0;
    }

    public int consumeFireDamage() {
        if (effect != EffectType.ON_FIRE || !isFireDamageTick() || fireDamageTicksDelivered >= 3) {
            return 0;
        }
        fireDamageTicksDelivered++;
        return fireDamageTicksDelivered == 3 ? 1 : 2;
    }

    public int getTicksRemaining() {
        return ticksRemaining;
    }
}
