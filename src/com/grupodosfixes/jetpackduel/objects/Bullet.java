package com.grupodosfixes.jetpackduel.objects;

import com.codeforall.online.simplegraphics.pictures.Picture;
import com.grupodosfixes.jetpackduel.types.BulletType;

public class Bullet implements Collidable {

    private static final int SPEED = 12; // px per frame

    private final BulletType type;
    private int x;
    private final int y;
    private final Picture picture;

    public Bullet(int x, int y, BulletType type) {
        this.type = type;
        this.x = x;
        this.y = y;
        picture = new Picture(x, y, type.getImagePath());
        picture.draw();
    }

    public void update() {
        x += SPEED;
        picture.translate(SPEED, 0);
    }

    public boolean isOutside(int arenaWidth) {
        return x >= arenaWidth;
    }

    public void remove() {
        picture.delete();
    }

    public BulletType getType() {
        return type;
    }

    @Override
    public int getX() { return x; }

    @Override
    public int getY() { return y; }

    @Override
    public int getWidth() { return type.getWidth(); }

    @Override
    public int getHeight() { return type.getHeight(); }
}