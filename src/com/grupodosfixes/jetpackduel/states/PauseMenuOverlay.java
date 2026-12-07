package com.grupodosfixes.jetpackduel.states;

import com.codeforall.online.simplegraphics.graphics.Color;
import com.codeforall.online.simplegraphics.graphics.Rectangle;
import com.codeforall.online.simplegraphics.graphics.Text;
import com.codeforall.online.simplegraphics.keyboard.KeyboardEvent;
import com.grupodosfixes.jetpackduel.GameConfig;
import com.grupodosfixes.jetpackduel.input.GameKeyboard;
import com.grupodosfixes.jetpackduel.ui.SoundManager;

public class PauseMenuOverlay {

    public enum Action {
        NONE,
        RESUME,
        RETURN_TO_MAIN_MENU,
    }

    private enum Screen {
        PAUSE,
        CONFIRM,
    }

    private static final int PANEL_X = 340;
    private static final int PANEL_Y = 220;
    private static final int PANEL_WIDTH = 600;
    private static final int PANEL_HEIGHT = 300;
    private static final int TITLE_Y = 285;
    private static final int FIRST_OPTION_Y = 380;
    private static final int SECOND_OPTION_Y = 450;
    private static final int CONFIRM_OPTION_SPACING = 100;

    private final Rectangle panel;
    private final Text title;
    private final Text firstOption;
    private final Text secondOption;

    private Screen screen = Screen.PAUSE;
    private int selectedOption;

    public PauseMenuOverlay() {
        panel = new Rectangle(PANEL_X, PANEL_Y, PANEL_WIDTH, PANEL_HEIGHT);
        panel.setColor(Color.BLACK);
        panel.fill();

        title = new Text(0, TITLE_Y, "");
        firstOption = new Text(0, FIRST_OPTION_Y, "");
        secondOption = new Text(0, SECOND_OPTION_Y, "");

        title.draw();
        firstOption.draw();
        secondOption.draw();

        refreshText();
    }

    public Action update(GameKeyboard keyboard, SoundManager sound) {
        if (keyboard.wasPressed(KeyboardEvent.KEY_ESC)) {
            if (screen == Screen.CONFIRM) {
                sound.playEffect("menu_selecting");
                screen = Screen.PAUSE;
                selectedOption = 1;
                refreshText();
                return Action.NONE;
            }
            return Action.RESUME;
        }

        boolean firstDirection;
        boolean secondDirection;

        if (screen == Screen.PAUSE) {
            firstDirection = keyboard.wasPressed(KeyboardEvent.KEY_UP);
            secondDirection = keyboard.wasPressed(KeyboardEvent.KEY_DOWN);
        } else {
            firstDirection = keyboard.wasPressed(KeyboardEvent.KEY_LEFT);
            secondDirection = keyboard.wasPressed(KeyboardEvent.KEY_RIGHT);
        }

        if (firstDirection != secondDirection) {
            selectedOption = 1 - selectedOption;
            refreshSelection();
            sound.playEffect("menu_selecting");
        }

        if (!keyboard.wasPressed(KeyboardEvent.KEY_ENTER)) {
            return Action.NONE;
        }

        sound.playEffect("menu_click_sound");

        if (screen == Screen.PAUSE) {
            if (selectedOption == 0) {
                return Action.RESUME;
            }

            screen = Screen.CONFIRM;
            selectedOption = 1;
            refreshText();
            return Action.NONE;
        }

        if (selectedOption == 0) {
            return Action.RETURN_TO_MAIN_MENU;
        }

        screen = Screen.PAUSE;
        selectedOption = 1;
        refreshText();
        return Action.NONE;
    }

    public void delete() {
        panel.delete();
        title.delete();
        firstOption.delete();
        secondOption.delete();
    }

    private void refreshText() {
        positionText(title, GameConfig.SCREEN_WIDTH / 2, TITLE_Y);

        if (screen == Screen.PAUSE) {
            title.setText("PAUSED");
            firstOption.setText("Resume");
            secondOption.setText("Main Menu");

            positionText(title, GameConfig.SCREEN_WIDTH / 2, TITLE_Y);
            positionText(firstOption, GameConfig.SCREEN_WIDTH / 2, FIRST_OPTION_Y);
            positionText(secondOption, GameConfig.SCREEN_WIDTH / 2, SECOND_OPTION_Y);
        } else {
            title.setText("LEAVE THIS GAME?");
            firstOption.setText("Yes");
            secondOption.setText("No");

            positionText(title, GameConfig.SCREEN_WIDTH / 2, TITLE_Y);
            positionText(firstOption, GameConfig.SCREEN_WIDTH / 2 - CONFIRM_OPTION_SPACING, FIRST_OPTION_Y);
            positionText(secondOption, GameConfig.SCREEN_WIDTH / 2 + CONFIRM_OPTION_SPACING, FIRST_OPTION_Y);
        }

        refreshSelection();
    }

    private void positionText(Text text, int centerX, int y) {
        double targetX = centerX - text.getWidth() / 2.0;
        text.translate(targetX - text.getX(), y - text.getY());
    }

    private void refreshSelection() {
        firstOption.setColor(selectedOption == 0 ? Color.PINK : Color.WHITE);
        secondOption.setColor(selectedOption == 1 ? Color.PINK : Color.WHITE);
        title.setColor(Color.WHITE);
    }
}
