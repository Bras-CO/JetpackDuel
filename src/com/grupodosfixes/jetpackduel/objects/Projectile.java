package com.grupodosfixes.jetpackduel.objects;

import com.codeforall.online.simplegraphics.pictures.Picture;
import com.grupodosfixes.jetpackduel.types.ProjectileType;

public class Projectile implements Collidable {

    private final ProjectileType type;
    private final Picture sprite;
    private int x;
    private final int y;
    private final int width;
    private final int height;
    private final double speed;
    private double preciseX;
    private int health;

    public Projectile(int centerX, int centerY, ProjectileType type, double speedMultiplier) {
        this.type = type;
        this.speed = type.getSpeed() * speedMultiplier;
        this.width = type.getWidth();
        this.height = type.getHeight();
        this.x = centerX - width / 2;
        this.y = centerY - height / 2;
        this.preciseX = x;
        this.health = type.getMaxHealth();

        // draw the image centered on the hitbox
        sprite = new Picture(x, y, type.getImagePath());
        sprite.translate((width - sprite.getWidth()) / 2.0, (height - sprite.getHeight()) / 2.0);
        sprite.draw();
    }

    public void update() {
        int previousX = x;
        preciseX -= speed;
        x = (int) Math.round(preciseX);
        sprite.translate(x - previousX, 0);
    }

    public boolean isOffScreen() {
        return x + width < 0;
    }

    public void remove() {
        sprite.delete();
    }

    public ProjectileType getType() {
        return type;
    }

    public boolean isDestructible() {
        return type.isDestructible();
    }

    public void takeDamage(int dmg) {
        health -= dmg;
    }

    public boolean isDestroyed(){
        return isDestructible() && health <= 0;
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
}
