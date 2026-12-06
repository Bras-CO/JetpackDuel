package com.grupodosfixes.jetpackduel.objects;

import com.grupodosfixes.jetpackduel.characters.Player;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class BulletManager {

    private final List<Bullet> bullets = new CopyOnWriteArrayList<>();
    private final int arenaWidth;

    public BulletManager(int arenaWidth) {
        this.arenaWidth = arenaWidth;
    }

    public void shoot(Player player) {
        // spawn at the player's front, vertically centered
        int startX = player.getX() + player.getWidth();
        int startY = player.getY() + player.getHeight() / 2 - 3;
        bullets.add(new Bullet(startX, startY, player.getBulletType()));
    }

    public void update() {
        for (Bullet b : bullets) {
            b.update();
            if (b.isOutside(arenaWidth)) {
                removeBullet(b);
            }
        }
    }

    public void removeBullet(Bullet bullet) {
        bullet.remove();        // takes the rectangle off the canvas
        bullets.remove(bullet);
    }

    public List<Bullet> getBullets() {
        return bullets;
    }
}