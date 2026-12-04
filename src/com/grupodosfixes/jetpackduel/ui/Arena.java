package com.grupodosfixes.jetpackduel.ui;

import com.codeforall.online.simplegraphics.pictures.Picture;
import com.grupodosfixes.jetpackduel.objects.Collidable;
import com.grupodosfixes.jetpackduel.objects.Deletable;

public class Arena implements Deletable {

    private static final String BACKGROUND_PATH = "images/backgrounds/arena_background_smallscreen.png";
    private static final int SCROLL_SPEED = 2; // px per frame

    //storing 2 copies of the background
    private final Picture background1;
    private final Picture background2;
    private final int width;
    private int x1;
    private int x2;

    public Arena() {
        background1 = new Picture(0, 0, BACKGROUND_PATH);
        width = background1.getWidth();
        background2 = new Picture(width, 0, BACKGROUND_PATH);

        x1 = 0;
        x2 = width;

        background1.draw();
        background2.draw();
    }

    public void update() {
        background1.translate(-SCROLL_SPEED, 0);
        background2.translate(-SCROLL_SPEED, 0);
        x1 -= SCROLL_SPEED;
        x2 -= SCROLL_SPEED;

        // once an image is fully off the left edge, put it behind the other one
        if (x1 <= -width) {
            background1.translate(2 * width, 0);
            x1 += 2 * width;
        }
        if (x2 <= -width) {
            background2.translate(2 * width, 0);
            x2 += 2 * width;
        }
    }

    public int getHeight() {
        return background1.getHeight();
    }

    public int getWidth() {
        return background1.getWidth();
    }

    public boolean isOutOfBounds(Collidable collidable) {
        return collidable.getX() < 0 || collidable.getY() < 0
                || collidable.getX() + collidable.getWidth() > width
                || collidable.getY() + collidable.getHeight() > getHeight();
    }

    @Override
    public void delete() {
        background1.delete();
        background2.delete();

    }
}