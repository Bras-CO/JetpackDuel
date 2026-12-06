package com.grupodosfixes.jetpackduel.states;

import com.codeforall.online.simplegraphics.graphics.Color;
import com.codeforall.online.simplegraphics.graphics.Rectangle;
import com.codeforall.online.simplegraphics.graphics.Text;
import com.codeforall.online.simplegraphics.keyboard.KeyboardEvent;
import com.codeforall.online.simplegraphics.pictures.Picture;
import com.grupodosfixes.jetpackduel.Game;
import com.grupodosfixes.jetpackduel.GameConfig;
import com.grupodosfixes.jetpackduel.Leaderboard;
import com.grupodosfixes.jetpackduel.input.GameKeyboard;

import java.util.List;
import java.util.Locale;

public class LeaderboardState implements State {

    private static final String BACKGROUND_PATH = "images/menu/new_menu_screen.png";
    private static final int PANEL_X = 250;
    private static final int PANEL_Y = 145;
    private static final int PANEL_WIDTH = 780;
    private static final int PANEL_HEIGHT = 500;
    private static final int ROW_START_Y = 300;
    private static final int ROW_GAP = 31;

    private final Game game;
    private Picture background;
    private Rectangle panel;
    private Text title;
    private Text[] rows;
    private Text hint;

    public LeaderboardState(Game game) {
        this.game = game;
    }

    @Override
    public void enter() {
        GameKeyboard keyboard = game.getKeyboard();
        keyboard.clearPressedKeys();

        background = new Picture(0, 0, BACKGROUND_PATH);
        background.draw();

        panel = new Rectangle(PANEL_X, PANEL_Y, PANEL_WIDTH, PANEL_HEIGHT);
        panel.setColor(Color.BLACK);
        panel.fill();

        title = centeredText(205, "ENDLESS MODE - TOP 5");
        title.setColor(Color.WHITE);
        title.draw();

        List<Leaderboard.Entry> entries = game.getLeaderboard().getEntries();
        rows = new Text[Leaderboard.MAX_ENTRIES];

        for (int i = 0; i < rows.length; i++) {
            String row;
            if (i < entries.size()) {
                Leaderboard.Entry entry = entries.get(i);
                row = String.format(
                        Locale.ROOT,
                        "%2d.  %s     %d completed rounds",
                        i + 1,
                        entry.getName(),
                        entry.getCompletedRounds()
                );
            } else if (entries.isEmpty() && i == 0) {
                row = "No scores yet";
            } else {
                row = String.format(Locale.ROOT, "%2d.  ---     ---", i + 1);
            }

            rows[i] = centeredText(ROW_START_Y + i * ROW_GAP, row);
            rows[i].setColor(Color.WHITE);
            rows[i].draw();
        }

        hint = centeredText(665, "Press Enter or Escape to return");
        hint.setColor(Color.WHITE);
        hint.draw();
    }

    @Override
    public State update() {
        if (game.getKeyboard().wasPressed(KeyboardEvent.KEY_ENTER)
                || game.getKeyboard().wasPressed(KeyboardEvent.KEY_ESC)) {
            game.getSound().playEffect("menu_click_sound");
            return new MenuState(game);
        }
        return this;
    }

    @Override
    public void exit() {
        background.delete();
        panel.delete();
        title.delete();
        hint.delete();

        for (Text row : rows) {
            row.delete();
        }
    }

    private Text centeredText(int y, String value) {
        Text text = new Text(0, y, value);
        text.translate((GameConfig.SCREEN_WIDTH - text.getWidth()) / 2.0, 0);
        return text;
    }
}
