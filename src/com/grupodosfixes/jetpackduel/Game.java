package com.grupodosfixes.jetpackduel;

import com.codeforall.online.simplegraphics.graphics.Canvas;
import com.grupodosfixes.jetpackduel.input.GameKeyboard;
import com.grupodosfixes.jetpackduel.states.MenuState;
import com.grupodosfixes.jetpackduel.states.State;
import com.grupodosfixes.jetpackduel.ui.SoundManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.nio.file.Paths;

public class Game {
    private GameKeyboard keyboard;
    private SoundManager sound;
    private ScoreManager score;
    private State currentState;
    private Timer gameTimer;
    private Leaderboard leaderboard;

    public void init() {
        sound = new SoundManager();
        Canvas.setMaxY(GameConfig.SCREEN_HEIGHT);
        Canvas.setMaxX(GameConfig.SCREEN_WIDTH);
        this.keyboard = new GameKeyboard();
        keyboard.init();
        score = new ScoreManager();
        try {
            leaderboard = new Leaderboard(Paths.get("highscores.csv"));
        } catch (IOException exception) {
            throw new IllegalStateException("Could not load the Endless Mode leaderboard.", exception);
        }
    }

    public void start() {
        currentState = new MenuState(this);
        currentState.enter();

        for (Frame frame : Frame.getFrames()) {
            frame.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosing(WindowEvent e) {
                    System.exit(0);
                }
            });
        }

        gameTimer = new Timer(GameConfig.TICK_MS, event -> {
            State next = currentState.update();

            if (next != currentState) {
                currentState.exit();
                currentState = next;
                currentState.enter();
            }
        });

        gameTimer.start();
    }

    public GameKeyboard getKeyboard() {
        return keyboard;
    }

    public SoundManager getSound() {
        return sound;
    }

    public ScoreManager getScore() {
        return score;
    }

    public Leaderboard getLeaderboard() {
        return leaderboard;
    }
}
