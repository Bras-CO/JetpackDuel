package com.grupodosfixes.jetpackduel.objects;

import com.codeforall.online.simplegraphics.graphics.Rectangle;
import com.codeforall.online.simplegraphics.pictures.Picture;
import com.grupodosfixes.jetpackduel.types.BulletType;

public class Bullet implements Collidable {

    private static final int WIDTH = 48;
    private static final int HEIGHT = 14;

    private static final int SPEED = 12; // px per frame

    private final BulletType type;
    private int x;
    private final int y;
    //private final Picture bulletPicture;
    private final Rectangle shape;

    public Bullet(int x, int y, BulletType type) {
        this.type = type;
        this.x = x;
        this.y = y;
        //bulletPicture = new Picture(getX(), getY(), "images/projectiles/player_bullet.png");
        //bulletPicture.draw();
        shape = new Rectangle(x, y, type.getWidth(), type.getHeight());
        shape.setColor(type.getColor());
        shape.fill();
    }

    public void update() {
        x += SPEED;
        //bulletPicture.translate(SPEED, 0); // forward = right
        shape.translate(SPEED, 0);
    }

    public boolean isOutside(int arenaWidth) {
        return getX() >= arenaWidth;
    }

    public void remove() {
        //bulletPicture.delete(); // takes the rectangle off the canvas
        shape.delete();
    }

    public BulletType getType() {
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
        return WIDTH;
    }

    @Override
    public int getHeight() {
        return HEIGHT;
    }
}