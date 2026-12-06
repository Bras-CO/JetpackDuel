package com.grupodosfixes.jetpackduel.ui;

import com.codeforall.online.simplegraphics.pictures.Picture;

public class ScrollingLayer {

    private final Picture first;
    private final Picture second;
    private final int width;
    private final double speed;
    private double x1;
    private double x2;

    public ScrollingLayer(String imagePath, double speed) {
        this.speed = speed;
        first = new Picture(0, 0, imagePath);
        width = first.getWidth();
        second = new Picture(width, 0, imagePath);
        x1 = 0;
        x2 = width;
        first.draw();
        second.draw();
    }

    public void update() {
        first.translate(-speed, 0);
        second.translate(-speed, 0);
        x1 -= speed;
        x2 -= speed;

        if (x1 <= -width) { first.translate(2 * width, 0);  x1 += 2 * width; }
        if (x2 <= -width) { second.translate(2 * width, 0); x2 += 2 * width; }
    }

    // delete + draw moves both pictures to the top of the canvas
    public void bringToFront() {
        first.delete();
        first.draw();
        second.delete();
        second.draw();
    }

    public int getWidth() { return width; }
    public int getHeight() { return first.getHeight(); }

    public void delete() {
        first.delete();
        second.delete();
    }
}