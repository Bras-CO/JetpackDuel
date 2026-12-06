package com.grupodosfixes.jetpackduel.ui;

import com.grupodosfixes.jetpackduel.objects.Collidable;

public class Arena {

    private static final String BACKGROUND_PATH = "images/backgrounds/arena_background_smallscreen.png";
    private static final String FOREGROUND_PATH = "images/backgrounds/arena_foreground.png";
    private static final double BACKGROUND_SPEED = 2;
    private static final double FOREGROUND_SPEED = 5;

    private final ScrollingLayer background;
    private ScrollingLayer foreground; // created later, in addForeground()

    public Arena() {
        background = new ScrollingLayer(BACKGROUND_PATH, BACKGROUND_SPEED);
    }

    public void addForeground() {
        foreground = new ScrollingLayer(FOREGROUND_PATH, FOREGROUND_SPEED);
    }

    public void updateBackground() {
        background.update();
    }

    public void updateForeground() {
        foreground.update();
        foreground.bringToFront();
    }

    public int getHeight() { return background.getHeight(); }
    public int getWidth() { return background.getWidth(); }

    public boolean isOutOfBounds(Collidable c) {
        return c.getX() < 0 || c.getY() < 0
                || c.getX() + c.getWidth() > getWidth()
                || c.getY() + c.getHeight() > getHeight();
    }

    public void delete() {
        background.delete();
        if (foreground != null) {
            foreground.delete();
        }
    }
}