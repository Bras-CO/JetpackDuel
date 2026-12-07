package com.grupodosfixes.jetpackduel.states;

import com.codeforall.online.simplegraphics.keyboard.KeyboardEvent;
import com.codeforall.online.simplegraphics.pictures.Picture;
import com.grupodosfixes.jetpackduel.Game;

public class VictoryState implements State {

    private static final String BACKGROUND_PATH = "images/backgrounds/victory_screen.png";

    private final Game game;
    private Picture background;

    public VictoryState(Game game) {
        this.game = game;
    }

    @Override
    public void enter() {
        game.getKeyboard().clearPressedKeys();

        background = new Picture(0, 0, BACKGROUND_PATH);
        background.draw();

        game.getSound().playMusicOnce("victory");
    }

    @Override
    public State update() {
        if (game.getKeyboard().wasPressed(KeyboardEvent.KEY_ENTER)) {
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
