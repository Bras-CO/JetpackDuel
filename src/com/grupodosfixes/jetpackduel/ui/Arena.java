package com.grupodosfixes.jetpackduel.ui;

import com.codeforall.online.simplegraphics.pictures.Picture;
import com.grupodosfixes.jetpackduel.objects.Collidable;

public class Arena {

    private static final String BACKGROUND_PATH = "images/backgrounds/arena_background_smallscreen.png";
    private static final String FOREGROUND_PATH = "images/backgrounds/arena_foreground.png";
    private static final double BACKGROUND_SPEED = 2;
    private static final double FOREGROUND_SPEED = 5;

    // each layer is two copies of the same image, plus their tracked x positions
    private final Picture[] background = new Picture[2];
    private final double[] backgroundX = new double[2];
    private final Picture[] foreground = new Picture[2];
    private final double[] foregroundX = new double[2];

    private final int width;

    public Arena() {
        // the layer created (drawn) last appears on top
        width = createLayer(background, backgroundX, BACKGROUND_PATH);
        createLayer(foreground, foregroundX, FOREGROUND_PATH);
    }

    private int createLayer(Picture[] pics, double[] xs, String path) {
        pics[0] = new Picture(0, 0, path);
        int w = pics[0].getWidth();
        pics[1] = new Picture(w, 0, path);
        xs[0] = 0;
        xs[1] = w;
        pics[0].draw();
        pics[1].draw();
        return w;
    }

    public void update() {
        scroll(background, backgroundX, BACKGROUND_SPEED);
        scroll(foreground, foregroundX, FOREGROUND_SPEED);
    }

    private void scroll(Picture[] pics, double[] xs, double speed) {
        for (int i = 0; i < 2; i++) {
            pics[i].translate(-speed, 0);
            xs[i] -= speed;

            // fully off the left edge: put it behind the other copy
            if (xs[i] <= -width) {
                pics[i].translate(2 * width, 0);
                xs[i] += 2 * width;
            }
        }
    }

    public int getHeight() { return background[0].getHeight(); }
    public int getWidth() { return width; }

    public boolean isOutOfBounds(Collidable c) {
        return c.getX() < 0 || c.getY() < 0
                || c.getX() + c.getWidth() > width
                || c.getY() + c.getHeight() > getHeight();
    }

    public void delete() {
        for (int i = 0; i < 2; i++) {
            background[i].delete();
            foreground[i].delete();
        }
    }
}