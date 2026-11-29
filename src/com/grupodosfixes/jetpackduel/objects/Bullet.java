package com.grupodosfixes.jetpackduel.objects;

import com.codeforall.online.simplegraphics.graphics.Rectangle;
import com.codeforall.online.simplegraphics.pictures.Picture;

public class Bullet implements Collidable {

    private static final int WIDTH = 48;
    private static final int HEIGHT = 14;
    private static final int SPEED = 12; // px per frame

    private int x;
    private final int y;
    private final Picture bulletPicture;

    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
        bulletPicture = new Picture(getX(), getY(), "resources/images/projectiles/player_bullet.png");
        bulletPicture.draw();
    }

    public void update() {
        x += SPEED;
        bulletPicture.translate(SPEED, 0); // forward = right
    }

    public boolean isOutside(int arenaWidth) {
        return getX() >= arenaWidth;
    }

    public void remove() {
        bulletPicture.delete(); // takes the rectangle off the canvas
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
        return WIDTH+x;
    }

    @Override
    public int getHeight() {
        return HEIGHT;
    }
}