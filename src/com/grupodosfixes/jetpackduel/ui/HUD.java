package com.grupodosfixes.jetpackduel.ui;

import com.codeforall.online.simplegraphics.graphics.Color;
import com.codeforall.online.simplegraphics.graphics.Rectangle;
import com.codeforall.online.simplegraphics.graphics.Text;
import com.codeforall.online.simplegraphics.pictures.Picture;
import com.grupodosfixes.jetpackduel.GameConfig;
import com.grupodosfixes.jetpackduel.characters.Character;
import com.grupodosfixes.jetpackduel.objects.Deletable;

public class HUD implements Deletable {

    private static final int PORTRAIT_SIZE = 80;
    private static final int GAP = 10;
    private static final int SCREEN_WIDTH = GameConfig.SCREEN_WIDTH;
    private static final int HP_BAR_HEIGHT = 100;
    private static final int HP_BAR_WIDTH = 300;
    private static final int HIGHSCORE_WIDTH = 439;
    private static final int HIGHSCORE_Y = 2;

    private static final int FILL_OFFSET_X = 23;
    private static final int FILL_OFFSET_Y = 38;
    private static final int FILL_SIZE_WIDTH = 254;
    private static final int FILL_SIZE_HEIGHT = 36;


    private static final int PORTRAIT_POSITION_X = 20;
    private static final int PORTRAIT_POSITION_Y = 20;
    private static final int OPPONENT_PORTRAIT_POSITION_X = SCREEN_WIDTH - PORTRAIT_POSITION_X - PORTRAIT_SIZE;
    private static final int OPPONENT_HP_BAR_X = OPPONENT_PORTRAIT_POSITION_X - GAP - HP_BAR_WIDTH;
    private static final int HP_BAR_X = PORTRAIT_POSITION_X + PORTRAIT_SIZE + GAP;
    private static final int HP_BAR_Y = PORTRAIT_POSITION_Y + (PORTRAIT_SIZE - HP_BAR_HEIGHT) / 2;
    private int playerFillWidth = FILL_SIZE_WIDTH;
    private int opponentFillWidth = FILL_SIZE_WIDTH;

    private static final int KILLS_X = 563;
    private static final int KILLS_Y = 59;
    private static final int ROUNDS_X = 790;
    private static final int ROUNDS_Y = 59;

    private Picture portrait;
    private Picture hpBar;
    private Rectangle hpBarFill;
    private Picture opponentPortrait;
    private Picture opponentHpBar;
    private Rectangle opponentHpBarFill;
    private Picture highscore;
    private Text roundsText;
    private Text killsText;
    private int killsCenterX;
    private int roundsCenterX;

    public HUD(boolean showScoreboard) {
        if (showScoreboard) {
            highscore = new Picture((SCREEN_WIDTH / 2) - (HIGHSCORE_WIDTH / 2), HIGHSCORE_Y, "images/hud/highscore_hud.png");
            highscore.draw();

            roundsText = new Text(ROUNDS_X, ROUNDS_Y, "1");
            roundsText.draw();
            roundsText.setColor(Color.YELLOW);
            roundsText.grow(8, 18);
            roundsCenterX = roundsText.getX() + roundsText.getWidth() / 2;

            killsText = new Text(KILLS_X, KILLS_Y, "0");
            killsText.draw();
            killsText.setColor(Color.YELLOW);
            killsText.grow(8, 18);
            killsCenterX = killsText.getX() + killsText.getWidth() / 2;
        }

        portrait = new Picture(PORTRAIT_POSITION_X, PORTRAIT_POSITION_Y, "images/hud/player_portrait.png");
        portrait.draw();

        hpBarFill = new Rectangle(HP_BAR_X + FILL_OFFSET_X, HP_BAR_Y + FILL_OFFSET_Y, FILL_SIZE_WIDTH, FILL_SIZE_HEIGHT);
        hpBarFill.setColor(Color.GREEN);
        hpBarFill.fill();

        hpBar = new Picture(HP_BAR_X, HP_BAR_Y, "images/hud/hp_bar.png");
        hpBar.draw();

        opponentPortrait = new Picture(OPPONENT_PORTRAIT_POSITION_X, PORTRAIT_POSITION_Y, "images/hud/opponent_portrait.png");
        opponentPortrait.draw();

        opponentHpBarFill = new Rectangle(OPPONENT_HP_BAR_X + FILL_OFFSET_X, HP_BAR_Y + FILL_OFFSET_Y, FILL_SIZE_WIDTH, FILL_SIZE_HEIGHT);
        opponentHpBarFill.setColor(Color.RED);
        opponentHpBarFill.fill();

        opponentHpBar = new Picture(OPPONENT_HP_BAR_X, HP_BAR_Y, "images/hud/hp_bar.png");
        opponentHpBar.draw();

    }

    public void centerText (Text text, int centerX) {
        int targetX = centerX - text.getWidth() / 2;
        text.translate(targetX - text.getX(), 0);
    }

    public void updateScore(int kills, int round) {
        if (killsText == null) {
            return;
        }

        roundsText.setText("" + round);
        killsText.setText("" + kills);
        centerText(roundsText, roundsCenterX);
        centerText(killsText, killsCenterX);
    }

    public void updatePlayerHP(int hp) {
        int clampedHp = Math.max(0, Math.min(hp, Character.BASE_HP));
        int newWidth = FILL_SIZE_WIDTH * clampedHp / Character.BASE_HP;
        int widthChange = newWidth - playerFillWidth;

        if (widthChange != 0) {
            double halfWidthChange = widthChange / 2.0;
            hpBarFill.translate(halfWidthChange, 0);
            hpBarFill.grow(halfWidthChange, 0);
            playerFillWidth = newWidth;
        }
    }

    public void updateOpponentHP(int hp, int maxHp) {
        int clampedHp = Math.max(0, Math.min(hp, maxHp));
        int newWidth = FILL_SIZE_WIDTH * clampedHp / maxHp;
        int widthChange = newWidth - opponentFillWidth;

        if (widthChange != 0) {
            double halfWidthChange = widthChange / 2.0;
            opponentHpBarFill.translate(-halfWidthChange, 0);
            opponentHpBarFill.grow(halfWidthChange, 0);
            opponentFillWidth = newWidth;
        }
    }

    public void bringToFront() {
        if (highscore != null) {
            highscore.delete();
            highscore.draw();
        }
        if (roundsText != null) {
            roundsText.delete();
            roundsText.draw();
        }
        if (killsText != null) {
            killsText.delete();
            killsText.draw();
        }

        portrait.delete();
        portrait.draw();

        // the fill must sit under its frame, so redraw it first
        hpBarFill.delete();
        hpBarFill.fill();
        hpBar.delete();
        hpBar.draw();

        opponentPortrait.delete();
        opponentPortrait.draw();

        opponentHpBarFill.delete();
        opponentHpBarFill.fill();
        opponentHpBar.delete();
        opponentHpBar.draw();
    }

    @Override
    public void delete() {
        portrait.delete();
        hpBar.delete();
        opponentPortrait.delete();
        opponentHpBar.delete();
        hpBarFill.delete();
        opponentHpBarFill.delete();
        if (roundsText != null) {
            roundsText.delete();
        }
        if (killsText != null) {
            killsText.delete();
        }
        if (highscore != null) {
            highscore.delete();
        }
    }
}
