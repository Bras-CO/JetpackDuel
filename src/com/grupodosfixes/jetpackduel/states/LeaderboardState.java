package com.grupodosfixes.jetpackduel.states;

import com.codeforall.online.simplegraphics.graphics.Color;
import com.codeforall.online.simplegraphics.graphics.Text;
import com.codeforall.online.simplegraphics.keyboard.KeyboardEvent;
import com.codeforall.online.simplegraphics.pictures.Picture;
import com.grupodosfixes.jetpackduel.Game;
import com.grupodosfixes.jetpackduel.GameConfig;
import com.grupodosfixes.jetpackduel.Leaderboard;

import java.util.List;
import java.util.Locale;

public class LeaderboardState implements State {

    private static final String BACKGROUND_PATH = "images/menu/leaderboard.png";
    private static final int[] ROW_TEXT_Y = {311, 373, 435, 497, 559};

    private final Game game;
    private Picture background;
    private Text[][] rows;

    public LeaderboardState(Game game) {
        this.game = game;
    }

    @Override
    public void enter() {
        game.getKeyboard().clearPressedKeys();

        background = new Picture(0, 0, BACKGROUND_PATH);
        background.draw();

        List<Leaderboard.Entry> entries = game.getLeaderboard().getEntries();
        rows = new Text[Math.min(entries.size(), ROW_TEXT_Y.length)][3];

        for (int i = 0; i < rows.length; i++) {
            Leaderboard.Entry entry = entries.get(i);
            int y = ROW_TEXT_Y[i];

            rows[i][0] = new Text(490, y, entry.getName());
            rows[i][0].grow(20, 8);

            rows[i][1] = new Text(625, y, "Round " + (entry.getCompletedRounds() + 1));
            rows[i][1].grow(30,8);

            rows[i][2] = new Text(815, y, formatDuration(entry.getDurationMillis()));
            rows[i][2].grow(20,8);

            for (Text text : rows[i]) {
                text.setColor(Color.WHITE);
                text.draw();
            }
        }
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

        for (Text[] row : rows) {
            for (Text text : row) {
                text.delete();
            }
        }
    }

    private Text centeredText(int y, String value) {
        Text text = new Text(0, y, value);
        text.translate((GameConfig.SCREEN_WIDTH - text.getWidth()) / 2.0, 0);
        return text;
    }

    private String formatDuration(long durationMillis) {
        long totalSeconds = durationMillis / 1000;
        return String.format(
                Locale.ROOT,
                "%02d:%02d",
                totalSeconds / 60,
                totalSeconds % 60
        );
    }
}