package com.grupodosfixes.jetpackduel.states;

import com.codeforall.online.simplegraphics.graphics.Color;
import com.codeforall.online.simplegraphics.keyboard.KeyboardEvent;
import com.codeforall.online.simplegraphics.pictures.Picture;
import com.grupodosfixes.jetpackduel.Game;
import com.grupodosfixes.jetpackduel.input.GameKeyboard;
import com.codeforall.online.simplegraphics.graphics.Rectangle;

public class SoundSettingsState implements State{

    private final Game game;
    private Picture background;
    private Rectangle musicRectangle;
    private Rectangle effectsRectangle;
    private GameKeyboard keyboard;
    private Picture arrow;

    private static final int SELECT_MUSIC = 0;
    private static final int SELECT_EFFECTS = 1;
    private int selected = SELECT_MUSIC;
    private static final int BOX_X = 648;
    private static final int MUSIC_BOX_Y = 375;
    private static final int EFFECTS_BOX_Y = 502;
    private static final int BOX_WIDTH = 298;
    private static final int BOX_HEIGHT = 30;
    private static final int ARROW_X = 112;
    private static final int[] ARROW_Y = {356, 484};
    private static final String ARROW_PATH = "images/menu/selection_arrow.png";


    public SoundSettingsState(Game game) {
        this.game = game;
    }

    @Override
    public void enter() {
        keyboard = game.getKeyboard();
        keyboard.clearPressedKeys();
        background = new Picture(0,0,"images/menu/sound_settings.png");
        background.draw();
        drawBars();
        arrow = new Picture(ARROW_X, ARROW_Y[0], ARROW_PATH);
        arrow.draw();

    }

    private void drawBars() {
        if (musicRectangle != null && effectsRectangle != null) {
            musicRectangle.delete();
            effectsRectangle.delete();
        }
        musicRectangle = new Rectangle(BOX_X, MUSIC_BOX_Y, (double) (BOX_WIDTH * game.getSound().getMusicLevel()) / 10, BOX_HEIGHT);
        effectsRectangle = new Rectangle(BOX_X, EFFECTS_BOX_Y, (double) (BOX_WIDTH * game.getSound().getEffectsLevel()) / 10, BOX_HEIGHT);
        musicRectangle.setColor(Color.YELLOW);
        effectsRectangle.setColor(Color.YELLOW);
        musicRectangle.fill();
        effectsRectangle.fill();
    }

    private void changeVolume(int volume) {
        if (selected == SELECT_MUSIC) {
            game.getSound().setMusicVolume(game.getSound().getMusicLevel() + volume);
        }
        else {
            game.getSound().setEffectsVolume(game.getSound().getEffectsLevel() + volume);
        }
    }

    @Override
    public State update() {
        if (keyboard.wasPressed(KeyboardEvent.KEY_UP) || keyboard.wasPressed(KeyboardEvent.KEY_DOWN)) {
            game.getSound().playEffect("menu_click_sound");
            if (selected == SELECT_MUSIC) {
                selected = SELECT_EFFECTS;
                arrow.translate(0, ARROW_Y[1] - ARROW_Y[0]);
            }
            else  {
                selected = SELECT_MUSIC;
                arrow.translate(0, ARROW_Y[0] - ARROW_Y[1]);
            }
            drawBars();
        }
        if (keyboard.wasPressed(KeyboardEvent.KEY_LEFT)) {
            changeVolume(-1);
            drawBars();
            game.getSound().playEffect("menu_click_sound");
        }
        else if (keyboard.wasPressed(KeyboardEvent.KEY_RIGHT)) {
            changeVolume(1);
            drawBars();
            game.getSound().playEffect("menu_click_sound");
        }

        if ((keyboard.wasPressed(KeyboardEvent.KEY_ESC) || keyboard.wasPressed(KeyboardEvent.KEY_ENTER))) {
            game.getSound().playEffect("menu_click_sound");
            return new MenuState(game);
        }
        return this;
    }

    @Override
    public void exit() {
        background.delete();
        musicRectangle.delete();
        effectsRectangle.delete();
        arrow.delete();

    }

}
