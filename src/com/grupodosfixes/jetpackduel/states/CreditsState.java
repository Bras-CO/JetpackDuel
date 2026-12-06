package com.grupodosfixes.jetpackduel.states;

import com.codeforall.online.simplegraphics.keyboard.KeyboardEvent;
import com.codeforall.online.simplegraphics.pictures.Picture;
import com.grupodosfixes.jetpackduel.Game;

public class CreditsState implements State {

    private static final String CREDITS_SCREEN = "images/menu/credits_screen.png";

    private final Game game;
    private Picture background;

    public CreditsState(Game game) {
        this.game = game;
    }

    @Override
    public void enter() {
        game.getKeyboard().clearPressedKeys();

        background = new Picture(0,0,CREDITS_SCREEN);
        background.draw();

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

    }
}
