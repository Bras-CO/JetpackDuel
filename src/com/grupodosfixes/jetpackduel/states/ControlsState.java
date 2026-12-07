package com.grupodosfixes.jetpackduel.states;

import com.codeforall.online.simplegraphics.keyboard.KeyboardEvent;
import com.codeforall.online.simplegraphics.pictures.Picture;
import com.grupodosfixes.jetpackduel.Game;

public class ControlsState implements State{

    private final Game game;
    private Picture background;
    private static final String CONTROLS_SCREEN = "images/menu/controls_screen.png";

    public ControlsState(Game game) {
        this.game = game;
    }

    @Override
    public void enter() {
        game.getKeyboard().clearPressedKeys();

        background = new Picture(0,0,CONTROLS_SCREEN);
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
