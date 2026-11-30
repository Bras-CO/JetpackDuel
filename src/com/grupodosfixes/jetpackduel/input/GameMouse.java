package com.grupodosfixes.jetpackduel.input;

import com.codeforall.online.simplegraphics.mouse.Mouse;
import com.codeforall.online.simplegraphics.mouse.MouseEvent;
import com.codeforall.online.simplegraphics.mouse.MouseEventType;
import com.codeforall.online.simplegraphics.mouse.MouseHandler;
import com.grupodosfixes.jetpackduel.characters.Player;
import com.grupodosfixes.jetpackduel.objects.BulletManager;
import com.grupodosfixes.jetpackduel.ui.SoundManager;

public class GameMouse implements MouseHandler {

    private Mouse mouse;
    private Player player;
    private BulletManager bullets;
    private SoundManager sound;
    private boolean enabled = false;

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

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

    public SoundManager getSound() {
        return sound;
    }

    public void setSound(SoundManager sound) {
        this.sound = sound;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (player != null && bullets != null && enabled) {
            bullets.shoot(player);
            sound.playEffect("bullet_firing_player");
        }
    }

    @Override
    public void mouseMoved(MouseEvent mouseEvent) {
    }
}