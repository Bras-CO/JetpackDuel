package com.grupodosfixes.jetpackduel.characters;

import com.codeforall.online.simplegraphics.pictures.Picture;
import com.grupodosfixes.jetpackduel.effects.StatusEffect;
import com.grupodosfixes.jetpackduel.objects.Collidable;
import com.grupodosfixes.jetpackduel.objects.Deletable;
import com.grupodosfixes.jetpackduel.types.EffectType;

import java.util.Iterator;
import java.util.LinkedList;

public abstract class Character implements Collidable, Deletable {

    protected int x;
    protected int y;
    protected int width;
    protected int height;
    protected int hp;
    public static final int BASE_HP = 100;
    protected int maxHp = BASE_HP;
    protected double speed;
    private Picture sprite;
    private int spriteX;
    private int spriteY;
    private LinkedList<StatusEffect> effects = new LinkedList<>();

    public Character(int x, int y, int width, int height, double speed, String imagePath) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.speed = speed;
        this.hp = BASE_HP;

        sprite = new Picture(x, y, imagePath);
        sprite.draw();
        spriteX = sprite.getX();
        spriteY = sprite.getY();
    }

    @Override
    public void delete() {
        sprite.delete();
    }

    protected void setMaxHp(int maxHp) {
        if (maxHp <= 0) {
            throw new IllegalArgumentException("Max HP must be positive");
        }
        this.maxHp = maxHp;
        this.hp = maxHp;
    }

    public void takeDamage(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Damage amount cannot be negative");
        }

        if (hasEffect(EffectType.SHIELDED)) {
            amount = (int) Math.round(amount * 0.25);
        }

        hp = Math.max(0, hp - amount);
    }

    public void heal(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Heal amount cannot be negative");
        }

        hp = Math.min(maxHp, hp + amount);
    }

    public boolean isDead() {
        return hp <= 0;
    }

    public void applyEffect(StatusEffect effect) {
        effects.removeIf(activeEffect ->
                activeEffect.getEffect() == effect.getEffect());
        effects.add(effect);
    }

    public void updateEffects() {
        Iterator<StatusEffect> iterator = effects.iterator();

        while (iterator.hasNext()) {
            StatusEffect effect = iterator.next();
            effect.update();

            int fireDamage = effect.consumeFireDamage();
            if (fireDamage > 0) {
                takeDamage(fireDamage);
            }

            if (effect.isExpired()) {
                iterator.remove();
            }
        }
    }

    public void clearNegativeEffects() {
        effects.removeIf(effect -> effect.getEffect().isNegative());
    }

    public void updateSpritePosition() {
        sprite.translate(x - spriteX, y - spriteY);
        spriteX = x;
        spriteY = y;
    }

    public boolean hasEffect(EffectType type) {
        for  (StatusEffect effect : effects) {
            if (effect.getEffect() == type) {
                return true;
            }
        }
        return false;
    }

    public abstract void update();

    public int getHp() {
        return hp;
    }

    public double getSpeed() {
        return speed;
    }

    public Picture getSprite() {
        return sprite;
    }

    public LinkedList<StatusEffect> getEffects() {
        return effects;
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
        return width;
    }

    @Override
    public int getHeight() {
        return height;
    }

    public int getMaxHp() {
        return maxHp;
    }
}
