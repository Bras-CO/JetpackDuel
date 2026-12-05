package com.grupodosfixes.jetpackduel.objects;

import com.codeforall.online.simplegraphics.graphics.Color;
import com.codeforall.online.simplegraphics.graphics.Rectangle;
import com.codeforall.online.simplegraphics.pictures.Picture;
import com.grupodosfixes.jetpackduel.types.ProjectileType;

public class Projectile implements Collidable {

    private final ProjectileType type;
    //private final Picture sprite;
    private final Rectangle sprite;
    private int x;
    private int y;
    private final int width;
    private final int height;
    private double speed;
    private double preciseX;
    private int health;

    public Projectile(int centerX, int centerY, ProjectileType type) {
        this(centerX, centerY, type, type.getSpeed());
    }

    public Projectile(int centerX, int centerY, ProjectileType type, double speed) {
        this.type = type;
        this.speed = speed;
        this.width = type.getWidth();
        this.height = type.getHeight();
        this.x = centerX - width / 2;
        this.y = centerY - height / 2;
        this.preciseX = x;
        this.health = type.getMaxHealth();

        //this.sprite = new Picture(x, y, type.getImagePath());
        this.sprite = new Rectangle(x, y, width, height);
        if(this.type == ProjectileType.FLAME){
            sprite.setColor(Color.RED);
        } else if(this.type == ProjectileType.BOULDER){
            sprite.setColor(Color.ORANGE);
        } else if(this.type == ProjectileType.LIGHTNING){
            sprite.setColor(Color.YELLOW);
        } else if(this.type == ProjectileType.ICE_BALL){
            sprite.setColor(Color.BLUE);
        }
        sprite.fill();
    }



    public void update() {
        int previousX = x;
        preciseX -= speed;
        x = (int) Math.round(preciseX);
        sprite.translate(x - previousX, 0);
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

    public boolean isDestructible() {
        return type.isDestructible();
    }

    public void takeDamage(int dmg) {
        health -= dmg;
    }

    public boolean isDestroyed(){
        return isDestructible() && health <= 0;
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
