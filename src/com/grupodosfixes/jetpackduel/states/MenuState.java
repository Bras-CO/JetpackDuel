package com.grupodosfixes.jetpackduel.states;

import com.codeforall.online.simplegraphics.keyboard.KeyboardEvent;
import com.codeforall.online.simplegraphics.pictures.Picture;
import com.grupodosfixes.jetpackduel.Game;
import com.grupodosfixes.jetpackduel.input.GameKeyboard;
import com.grupodosfixes.jetpackduel.types.GameMode;

public class MenuState implements State{

    private static final String BACKGROUND_PATH = "images/menu/new_menu_screen.png";
    private static final String ARROW_PATH = "images/menu/selection_arrow.png";

    private static final int ARROW_X = 318;
    private static final int[] ARROW_Y = {224, 289, 354, 420, 486, 554};

    private static final int NORMAL = 0;
    private static final int ENDLESS = 1;
    private static final int SOUND = 2;
    private static final int CONTROLS = 3;
    private static final int CREDITS = 4;
    private static final int LEADERBOARD = 5;

    private final Game game;
    private Picture background;
    private Picture arrow;
    private int selected = NORMAL;

    public MenuState(Game game) {
        this.game = game;
    }

    @Override
    public void enter() {
        background = new Picture(0, 0, BACKGROUND_PATH);
        background.draw();

        arrow = new Picture(ARROW_X, ARROW_Y[selected], ARROW_PATH);
        arrow.draw();

        if (!game.getSound().isMusicPlaying("menu_soundtrack")) {
            game.getSound().playMusicOnce("menu_soundtrack");
        }

        game.getKeyboard().clearPressedKeys();
    }

    @Override
    public State update() {
        GameKeyboard keyboard = game.getKeyboard();

        if (keyboard.wasPressed(KeyboardEvent.KEY_UP)) {
            moveArrow(-1);
        }
        if (keyboard.wasPressed(KeyboardEvent.KEY_DOWN)) {
            moveArrow(1);
        }

        if (keyboard.wasPressed(KeyboardEvent.KEY_ENTER)) {
            game.getSound().playEffect("menu_click_sound");

            switch (selected) {
                case NORMAL:
                    return new PlayingState(game, GameMode.NORMAL);
                case ENDLESS:
                    return new PlayingState(game, GameMode.ENDLESS);
                case SOUND:
                    return new SoundSettingsState(game);
                case CONTROLS:
                    return new ControlsState(game);
                case CREDITS:
                    return new CreditsState(game);
                case LEADERBOARD:
                    return new LeaderboardState(game);
            }
        }

        return this;
    }

    @Override
    public void exit() {
        background.delete();
        arrow.delete();
    }

    private void moveArrow(int direction) {
        int previous = selected;

        selected += direction;
        if (selected < 0) {
            selected = ARROW_Y.length - 1;
        } else if (selected >= ARROW_Y.length) {
            selected = 0;
        }

        arrow.translate(0, ARROW_Y[selected] - ARROW_Y[previous]);
        game.getSound().playEffect("menu_selecting");
    }
}
