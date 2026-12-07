package com.grupodosfixes.jetpackduel.characters;

import com.codeforall.online.simplegraphics.pictures.Picture;
import com.grupodosfixes.jetpackduel.GameConfig;
import com.grupodosfixes.jetpackduel.types.BulletType;
import com.grupodosfixes.jetpackduel.types.EffectType;

public class Player extends Character {

    //need to store position Y as a float
    private float posY;
    private float velocityY = 0;
    private boolean goingUp = false; //bool for storing if player is going up or down

    private static final float FLY_POWER = -0.8f; //negative for how fast player accelerates UPWARDS
    private static final float GRAVITY =  0.8f; //positive for how fast player accelerates DOWNWARDS
    private static final float MAX_UP_SPEED = -7f; //negative for max speed going UP
    private static final float MAX_DOWN_SPEED = 7f; //positive for max speed going DOWN

    private BulletType bulletType = BulletType.NORMAL;
    private int fireBulletTicks = 0;
    private static final float HASTE_MULTIPLIER = 1.5f;

    private static final int CEILING = 0;
    private final int floor;

    private Picture shockedOverlay;
    private boolean shockedOverlayVisible;
    private int shockedOverlayX;
    private int shockedOverlayY;

    private Picture empoweredOverlay;
    private boolean empoweredOverlayVisible;
    private int empoweredOverlayX;
    private int empoweredOverlayY;

    private Picture slowedOverlay;
    private boolean slowedOverlayVisible;
    private int slowedOverlayX;
    private int slowedOverlayY;

    private Picture immobilizedOverlay;
    private boolean immobilizedOverlayVisible;
    private int immobilizedOverlayX;
    private int immobilizedOverlayY;

    private Picture shieldedOverlay;
    private boolean shieldedOverlayVisible;
    private int shieldedOverlayX;
    private int shieldedOverlayY;

    public Player(int x, int y, int width, int height, int speed, int arenaHeight) {
        super(x, y, width, height, speed, "images/characters/player.png");
        this.posY = y;
        this.floor = Math.min(arenaHeight - height, GameConfig.FLOOR_Y);

        this.shockedOverlay = new Picture(x, y, "images/status_effects/shocked.png");
        this.shockedOverlayX = x;
        this.shockedOverlayY = y;

        this.empoweredOverlay = new Picture(x, y, "images/status_effects/empowered.png");
        this.empoweredOverlayX = x;
        this.empoweredOverlayY = y;

        this.slowedOverlay = new Picture(x, y, "images/status_effects/slowed.png");
        this.slowedOverlayX = x;
        this.slowedOverlayY = y;

        this.immobilizedOverlay = new Picture(x, y, "images/status_effects/immobilized.png");
        this.immobilizedOverlayX = x;
        this.immobilizedOverlayY = y;

        this.shieldedOverlay = new Picture(x, y, "images/status_effects/ornate_shield.png");
        int shieldOffsetX = (width - shieldedOverlay.getWidth()) / 2 + 20;
        int shieldOffsetY = (height - shieldedOverlay.getHeight()) / 2 + 10;
        shieldedOverlay.translate(shieldOffsetX, shieldOffsetY);
        this.shieldedOverlayX = x;
        this.shieldedOverlayY = y;
    }

    //method for going up or down
    public void setGoingUp(boolean goingUp) {
        this.goingUp = goingUp;
    }

    public BulletType getBulletType() {
        return bulletType;
    }

    public void giveFireBullets(int seconds) {
        bulletType = BulletType.FIRE;
        fireBulletTicks = seconds * GameConfig.TICKS_PER_SECOND;
    }

    public int getFireBulletTicksRemaining() {
        return fireBulletTicks;
    }

    //method for updating how much the player is going UP or DOWN
    @Override
    public void update() {
        if (fireBulletTicks > 0 && --fireBulletTicks == 0) {
            bulletType = BulletType.NORMAL;
        }

        if (hasEffect(EffectType.SHOCKED)) {
            return;
        }

        float multiplier = 1f;
        if (hasEffect(EffectType.SLOWED) || hasEffect(EffectType.IMMOBILIZED)) {
            multiplier *= 0.5f;
        }
        if (hasEffect(EffectType.HASTE)) {
            multiplier *= HASTE_MULTIPLIER;
        }

        velocityY += (goingUp ? FLY_POWER : GRAVITY) * multiplier; //check if player is going up or down, apply fly power or gravity force respectively
        velocityY = Math.max(MAX_UP_SPEED * multiplier, Math.min(MAX_DOWN_SPEED * multiplier, velocityY)); //make sure the speed does not exceed max velocity
        posY += velocityY;

        if (posY < CEILING) { posY = CEILING; velocityY = 0; }
        else if (posY > floor) { posY = floor; velocityY = 0; }

        y = Math.round(posY); //apply posY(float) to y(int)
        updateSpritePosition();
    }

    @Override
    public void updateEffects() {
        super.updateEffects();

        boolean shocked = hasEffect(EffectType.SHOCKED);
        if (shocked && !shockedOverlayVisible) {
            shockedOverlay.draw();
            shockedOverlayVisible = true;
        } else if (!shocked && shockedOverlayVisible) {
            shockedOverlay.delete();
            shockedOverlayVisible = false;
        }

        boolean empowered = hasEffect(EffectType.HASTE);
        if (empowered && !empoweredOverlayVisible) {
            empoweredOverlay.draw();
            empoweredOverlayVisible = true;
        } else if (!empowered && empoweredOverlayVisible) {
            empoweredOverlay.delete();
            empoweredOverlayVisible = false;
        }

        boolean slowed = hasEffect(EffectType.SLOWED);
        if (slowed && !slowedOverlayVisible) {
            slowedOverlay.draw();
            slowedOverlayVisible = true;
        } else if (!slowed && slowedOverlayVisible) {
            slowedOverlay.delete();
            slowedOverlayVisible = false;
        }

        boolean immobilized = hasEffect(EffectType.IMMOBILIZED);
        if (immobilized && !immobilizedOverlayVisible) {
            immobilizedOverlay.draw();
            immobilizedOverlayVisible = true;
        } else if (!immobilized && immobilizedOverlayVisible) {
            immobilizedOverlay.delete();
            immobilizedOverlayVisible = false;
        }

        boolean shielded = hasEffect(EffectType.SHIELDED);
        if (shielded && !shieldedOverlayVisible) {
            shieldedOverlay.draw();
            shieldedOverlayVisible = true;
        } else if (!shielded && shieldedOverlayVisible) {
            shieldedOverlay.delete();
            shieldedOverlayVisible = false;
        }
    }

    @Override
    public void updateSpritePosition() {
        super.updateSpritePosition();

        shockedOverlay.translate(x - shockedOverlayX, y - shockedOverlayY);
        shockedOverlayX = x;
        shockedOverlayY = y;

        empoweredOverlay.translate(x - empoweredOverlayX, y - empoweredOverlayY);
        empoweredOverlayX = x;
        empoweredOverlayY = y;

        slowedOverlay.translate(x - slowedOverlayX, y - slowedOverlayY);
        slowedOverlayX = x;
        slowedOverlayY = y;

        immobilizedOverlay.translate(x - immobilizedOverlayX, y - immobilizedOverlayY);
        immobilizedOverlayX = x;
        immobilizedOverlayY = y;

        shieldedOverlay.translate(x - shieldedOverlayX, y - shieldedOverlayY);
        shieldedOverlayX = x;
        shieldedOverlayY = y;
    }

    @Override
    public void delete() {
        super.delete();

        if (shockedOverlayVisible) {
            shockedOverlay.delete();
            shockedOverlayVisible = false;
        }
        if (empoweredOverlayVisible) {
            empoweredOverlay.delete();
            empoweredOverlayVisible = false;
        }
        if (slowedOverlayVisible) {
            slowedOverlay.delete();
            slowedOverlayVisible = false;
        }
        if (immobilizedOverlayVisible) {
            immobilizedOverlay.delete();
            immobilizedOverlayVisible = false;
        }
        if (shieldedOverlayVisible) {
            shieldedOverlay.delete();
            shieldedOverlayVisible = false;
        }
    }
}
