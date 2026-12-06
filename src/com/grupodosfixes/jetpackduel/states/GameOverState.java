package com.grupodosfixes.jetpackduel.states;

import com.codeforall.online.simplegraphics.graphics.Color;
import com.codeforall.online.simplegraphics.graphics.Text;
import com.codeforall.online.simplegraphics.keyboard.KeyboardEvent;
import com.codeforall.online.simplegraphics.pictures.Picture;
import com.grupodosfixes.jetpackduel.Game;
import com.grupodosfixes.jetpackduel.GameConfig;
import com.grupodosfixes.jetpackduel.ScoreManager;
import com.grupodosfixes.jetpackduel.types.GameMode;

public class GameOverState implements State{

    private static final String GAME_OVER_PATH = "images/menu/new_game_over.png";
    private static final String HIGH_SCORE_PATH = "images/menu/new_high_score.png";
    private static final int HIGH_SCORE_TEXT_Y = 438;
    private static final int GAME_OVER_TEXT_Y = 630;
    private final Game game;
    private final GameMode mode;
    private Picture background;
    private Text message;

    private boolean qualifyingRun;
    private Text prompt;

    public GameOverState(Game game, GameMode mode) {
        this.game = game;
        this.mode = mode;
    }

    @Override
    public void enter() {
        game.getKeyboard().clearPressedKeys();
        ScoreManager score = game.getScore();

        boolean endlessMode = mode == GameMode.ENDLESS;
        qualifyingRun = endlessMode && game.getLeaderboard().qualifies(score.getKills());

        String path = qualifyingRun ? HIGH_SCORE_PATH : GAME_OVER_PATH;
        background = new Picture(0, 0, path);
        background.draw();

        if (endlessMode) {
            if (score.getKills() > 0) {
            String text = "You have defeated " + score.getKills()
                    + " enemies and made it to round " + score.getRound() + "!";
            int textY = qualifyingRun ? HIGH_SCORE_TEXT_Y : GAME_OVER_TEXT_Y;

            message = new Text(0, textY, text);
            message.translate((GameConfig.SCREEN_WIDTH - message.getWidth()) / 2.0, 0);
            message.setColor(Color.WHITE);
            message.grow(message.getWidth() / 2.0, 10);
            message.draw();
            }
        }

        if (qualifyingRun) {
            prompt = new Text(0, 620, "Press Enter to enter your initials");
            prompt.translate((GameConfig.SCREEN_WIDTH - prompt.getWidth()) / 2.0, 0);
            prompt.setColor(Color.WHITE);
            prompt.draw();
            game.getSound().playMusicOnce("victory");
        }
        else {
            game.getSound().playMusicOnce("game_over_sad_face");
        }
    }

    @Override
    public State update() {
        if (game.getKeyboard().wasPressed(KeyboardEvent.KEY_ENTER)) {
            game.getSound().playEffect("menu_click_sound");

            if (qualifyingRun) {
                return new NameEntryState(game, game.getScore().getKills());
            }
            return new MenuState(game);
        }
        return this;
    }

    @Override
    public void exit() {
        background.delete();
        if (message != null) {
            message.delete();
        }
        if (prompt != null) {
            prompt.delete();
        }
    }
}
