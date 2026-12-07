package com.grupodosfixes.jetpackduel.states;

import com.codeforall.online.simplegraphics.graphics.Color;
import com.codeforall.online.simplegraphics.graphics.Text;
import com.codeforall.online.simplegraphics.keyboard.KeyboardEvent;
import com.codeforall.online.simplegraphics.pictures.Picture;
import com.grupodosfixes.jetpackduel.Game;
import com.grupodosfixes.jetpackduel.GameConfig;
import com.grupodosfixes.jetpackduel.input.GameKeyboard;

import java.io.IOException;

public class NameEntryState implements State {

    private static final String BACKGROUND_PATH = "images/menu/new_high_score.png";
    private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final int LETTER_Y = 438;
    private static final int LETTER_START_X = 590;
    private static final int LETTER_GAP = 50;

    private final Game game;
    private final int completedRounds;
    private final long activePlayMillis;
    private final char[] name = {'A', 'A', 'A'};
    private final Text[] letters = new Text[3];

    private Picture background;
    private Text instructions;
    private Text errorText;
    private int selectedLetter;

    public NameEntryState(Game game, int completedRounds, long activePlayMillis) {
        this.game = game;
        this.completedRounds = completedRounds;
        this.activePlayMillis = activePlayMillis;
    }

    @Override
    public void enter() {
        GameKeyboard keyboard = game.getKeyboard();
        keyboard.clearPressedKeys();

        background = new Picture(0, 0, BACKGROUND_PATH);
        background.draw();

        for (int i = 0; i < letters.length; i++) {
            letters[i] = new Text(LETTER_START_X + i * LETTER_GAP, LETTER_Y, String.valueOf(name[i]));
            letters[i].grow(8, 18);
            letters[i].draw();
        }

        instructions = new Text(0, 475, "UP/DOWN: CHANGE CHARACTER   ENTER: CONFIRM   ESC: SKIP");
        instructions.setColor(Color.WHITE);
        instructions.grow(instructions.getWidth() / 4.0, 5);
        instructions.translate((GameConfig.SCREEN_WIDTH - instructions.getWidth()) / 2.0 + 170, 0);
        instructions.draw();

        errorText = centeredText(690, "");
        errorText.setColor(Color.RED);
        errorText.draw();

        refreshLetters();
    }

    @Override
    public State update() {
        GameKeyboard keyboard = game.getKeyboard();

        if (keyboard.wasPressed(KeyboardEvent.KEY_ESC)) {
            if (selectedLetter > 0) {
                selectedLetter--;
                refreshLetters();
                game.getSound().playEffect("menu_selecting");
                return this;
            }
            return new MenuState(game);
        }

        boolean up = keyboard.wasPressed(KeyboardEvent.KEY_UP);
        boolean down = keyboard.wasPressed(KeyboardEvent.KEY_DOWN);

        if (up != down) {
            int direction = up ? -1 : 1;
            int currentIndex = CHARACTERS.indexOf(name[selectedLetter]);
            int nextIndex = (currentIndex + direction + CHARACTERS.length())
                    % CHARACTERS.length();

            name[selectedLetter] = CHARACTERS.charAt(nextIndex);
            refreshLetters();
            game.getSound().playEffect("menu_selecting");
        }

        if (!keyboard.wasPressed(KeyboardEvent.KEY_ENTER)) {
            return this;
        }

        game.getSound().playEffect("menu_click_sound");

        if (selectedLetter < name.length - 1) {
            selectedLetter++;
            refreshLetters();
            return this;
        }

        try {
            game.getLeaderboard().addScore(new String(name), completedRounds, activePlayMillis);
            return new LeaderboardState(game);
        } catch (IOException exception) {
            errorText.setText("Could not save score: " + exception.getMessage());
            return this;
        }
    }

    @Override
    public void exit() {
        background.delete();
        instructions.delete();
        errorText.delete();

        for (Text letter : letters) {
            letter.delete();
        }
    }

    private void refreshLetters() {
        for (int i = 0; i < letters.length; i++) {
            letters[i].setText(String.valueOf(name[i]));
            letters[i].setColor(i == selectedLetter ? Color.PINK : Color.WHITE);
        }
    }

    private Text centeredText(int y, String value) {
        Text text = new Text(0, y, value);
        text.translate((GameConfig.SCREEN_WIDTH - text.getWidth()) / 2.0, 0);
        return text;
    }
}
