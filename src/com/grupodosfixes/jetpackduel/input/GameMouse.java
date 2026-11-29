package com.grupodosfixes.jetpackduel.input;

import com.codeforall.online.simplegraphics.mouse.Mouse;
import com.codeforall.online.simplegraphics.mouse.MouseEvent;
import com.codeforall.online.simplegraphics.mouse.MouseEventType;
import com.codeforall.online.simplegraphics.mouse.MouseHandler;
import com.grupodosfixes.jetpackduel.characters.Player;
import com.grupodosfixes.jetpackduel.objects.BulletManager;

public class GameMouse implements MouseHandler {

    private Mouse mouse;
    private Player player;
    private BulletManager bullets;

    public void setPlayer(Player player) {
        this.player = player;
    }

    public void setBullets(BulletManager bullets) {
        this.bullets = bullets;
    }

    public void init() {
        mouse = new Mouse(this);
        mouse.addEventListener(MouseEventType.MOUSE_CLICKED);
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (player != null && bullets != null) {
            bullets.shoot(player);
        }
    }

    @Override
    public void mouseMoved(MouseEvent mouseEvent) {
    }
}