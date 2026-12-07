package com.grupodosfixes.jetpackduel;

public class ScoreManager {

    private int kills = 0;
    private int round = 1;
    private int highScore = 0;

    public void addKill() {
        kills++;
    }

    public void nextRound() {
        round++;
    }

    public int getRound() {
        return round;
    }

    public int getKills() {
        return kills;
    }

    public int getHighScore() {
        return highScore;
    }

    public boolean isNewHighScore() {
        if (kills > highScore) {
            return true;
        }
        return false;
    }

    public void updateHighScore() {
        if (isNewHighScore()) {
            highScore = kills;
        }
    }

    public void reset() {
        kills = 0;
        round = 1;
    }
}
