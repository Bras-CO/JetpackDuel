package com.grupodosfixes.jetpackduel.objects;

import com.codeforall.online.simplegraphics.pictures.Picture;
import com.grupodosfixes.jetpackduel.types.ProjectileType;

public class Projectile implements Collidable {

    private final ProjectileType type;
    private final Picture sprite;
    private int x;
    private int y;
    private final int width;
    private final int height;

    public Projectile(int centerX, int centerY, ProjectileType type) {
        this.type = type;
        this.width = type.getWidth();
        this.height = type.getHeight();
        this.x = centerX - width / 2;
        this.y = centerY - height / 2;

        this.sprite = new Picture(x, y, type.getImagePath());
        sprite.draw();
    }

    public void update() {
        int movement = type.getSpeed();
        x -= movement;
        sprite.translate(-movement, 0);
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
