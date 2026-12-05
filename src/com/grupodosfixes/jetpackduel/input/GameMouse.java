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
    private final Player player;
    private final BulletManager bullets;
    private final SoundManager sound;
    private boolean enabled = false;

    public GameMouse(Player player, BulletManager bullets, SoundManager sound) {
        this.player = player;
        this.bullets = bullets;
        this.sound = sound;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void init() {
        mouse = new Mouse(this);
        mouse.addEventListener(MouseEventType.MOUSE_CLICKED);
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (enabled) {
            bullets.shoot(player);
            sound.playEffect("bullet_firing_player");
        }
    }

    @Override
    public void mouseMoved(MouseEvent mouseEvent) {
    }
}