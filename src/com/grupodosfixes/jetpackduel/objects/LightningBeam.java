package com.grupodosfixes.jetpackduel.objects;

import com.codeforall.online.simplegraphics.graphics.Color;
import com.codeforall.online.simplegraphics.graphics.Rectangle;
import com.codeforall.online.simplegraphics.pictures.Picture;
import com.grupodosfixes.jetpackduel.types.ProjectileType;

import java.util.ArrayList;
import java.util.List;

public class LightningBeam implements Collidable, Deletable {

    private static final int TICKS_PER_STEP = 3; // higher = slower growth and shrink

    private final ProjectileType type;
    private final int segmentWidth;
    private final int segmentHeight;
    private final int originX;
    private final int y;

    private final double speedMultiplier;
    private double tickCounter = 0;

    // index 0 is the rightmost segment, the last one is the leftmost
    //private final List<Picture> segments = new ArrayList<>();
    private final List<Rectangle> segments = new ArrayList<>();
    private int leftX;
    private boolean shrinking = false;
    private boolean hasHit = false;

    public LightningBeam(int originX, int centerY, ProjectileType type, double speedMultiplier) {
        this.type = type;
        this.speedMultiplier = speedMultiplier;
        this.segmentWidth = type.getWidth();
        this.segmentHeight = type.getHeight();
        this.originX = originX;
        this.y = centerY - segmentHeight / 2;
        this.leftX = originX;
    }

    public void update() {
        tickCounter += speedMultiplier;

        while (tickCounter >= TICKS_PER_STEP && !isFinished()) {
            tickCounter -= TICKS_PER_STEP;

            if (shrinking) {
                removeRightmostSegment();
            } else {
                addLeftSegment();
            }
        }
    }

    private void addLeftSegment() {
        leftX -= segmentWidth;

        Rectangle segment = new Rectangle(leftX, y, segmentWidth, segmentHeight);
        segment.setColor(Color.YELLOW);
        segment.fill();
        //Picture segment = new Picture(leftX, y, type.getImagePath());
        //segment.draw();
        segments.add(segment);

        // once the newest segment touches the left edge of the canvas, start shrinking
        if (leftX <= 0) {
            shrinking = true;
        }
    }

    private void removeRightmostSegment() {
        if (segments.isEmpty()) {
            return;
        }
        //Picture segment = segments.remove(0);
        Rectangle segment = segments.remove(0);
        segment.delete();
    }

    public boolean isFinished() {
        return shrinking && segments.isEmpty();
    }

    public boolean hasHit() {
        return hasHit;
    }

    public void markHit() {
        hasHit = true;
    }

    public ProjectileType getType() {
        return type;
    }

    @Override
    public int getX() {
        return leftX;
    }

    @Override
    public int getY() {
        return y;
    }

    @Override
    public int getWidth() {
        return segments.size() * segmentWidth; //the hit box is the whole line, as it looks
    }

    @Override
    public int getHeight() {
        return segmentHeight;
    }

    @Override
    public void delete() {
        for (Rectangle segment : segments) {
            segment.delete();
        }
        segments.clear();
    }
}