package com.grupodosfixes.jetpackduel.states;

import com.codeforall.online.simplegraphics.keyboard.KeyboardEvent;
import com.codeforall.online.simplegraphics.mouse.Mouse;
import com.codeforall.online.simplegraphics.mouse.MouseEvent;
import com.codeforall.online.simplegraphics.mouse.MouseEventType;
import com.codeforall.online.simplegraphics.mouse.MouseHandler;
import com.codeforall.online.simplegraphics.pictures.Picture;
import com.grupodosfixes.jetpackduel.Game;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

public class CreditsState implements State, MouseHandler {

    private static final String CREDITS_SCREEN = "images/menu/credits_screen.png";
    private static final int LEFT_X = 722;
    private static final int RIGHT_X = 947;
    private static final int HALF_HEIGHT_HANDLE = 18;
    private static final int JOEL_TOP_Y = 375 - HALF_HEIGHT_HANDLE;
    private static final int[] MIDDLE_Y = {375, 450, 520, 593};
    private static final String[] URLS = {"https://github.com/Bras-CO", "https://github.com/margaridalerias", "https://github.com/DravenDary", "https://github.com/Dredre2"};

    private final Game game;
    private Picture background;
    private Mouse mouse;
    private boolean enabled = false;


    public CreditsState(Game game) {
        this.game = game;
    }

    private void openURL(String url) {
        Desktop desktop = Desktop.getDesktop();
        try {
            desktop.browse(new URI(url));
        } catch (IOException | URISyntaxException e) {
            System.out.println("Couldn't open browser");
        }
    }

    @Override
    public void enter() {
        game.getKeyboard().clearPressedKeys();

        background = new Picture(0,0,CREDITS_SCREEN);
        background.draw();
        mouse = new Mouse(this);
        mouse.addEventListener(MouseEventType.MOUSE_CLICKED);
        enabled = true;



    }

    @Override
    public State update() {
        if (game.getKeyboard().wasPressed(KeyboardEvent.KEY_ENTER) || game.getKeyboard().wasPressed(KeyboardEvent.KEY_ESC)) {
            game.getSound().playEffect("menu_click_sound");
            return new MenuState(game);
        }
        return this;
    }

    @Override
    public void exit() {
        background.delete();
        enabled = false;

    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getX() < LEFT_X || mouseEvent.getX() > RIGHT_X) {
            return;
        }
        if (!enabled) {
            return;
        }
        for (int i = 0; i < MIDDLE_Y.length; i++) {
            if (mouseEvent.getY() >= MIDDLE_Y[i] - HALF_HEIGHT_HANDLE && mouseEvent.getY() <= MIDDLE_Y[i] + HALF_HEIGHT_HANDLE) {
                game.getSound().playEffect("menu_click_sound");
                openURL(URLS[i]);
                return;

            }

        }

    }

    @Override
    public void mouseMoved(MouseEvent mouseEvent) {

    }
}
