package com.grupodosfixes.jetpackduel.objects;

import com.codeforall.online.simplegraphics.graphics.Rectangle;

public class Bullet implements Collidable {

    private static final int WIDTH = 16;
    private static final int HEIGHT = 6;
    private static final int SPEED = 12; // px per frame

    private int x;
    private final int y;
    private final Rectangle shape;

    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
        shape = new Rectangle(x, y, WIDTH, HEIGHT);
        shape.fill();
    }

    public void update() {
        x += SPEED;
        shape.translate(SPEED, 0); // forward = right
    }

    public boolean isOutside(int arenaWidth) {
        return getWidth() > arenaWidth;
    }

    public void remove() {
        shape.delete(); // takes the rectangle off the canvas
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