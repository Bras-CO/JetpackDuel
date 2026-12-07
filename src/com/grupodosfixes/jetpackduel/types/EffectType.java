package com.grupodosfixes.jetpackduel.types;

public enum EffectType {

    ON_FIRE(true),
    IMMOBILIZED(true),
    SHOCKED(true),
    SLOWED(true),
    SHIELDED(false),
    HASTE(false);

    private final boolean negative;

    EffectType(boolean negative) {
        this.negative = negative;
    }

    public boolean isNegative() {
        return negative;
    }
}
