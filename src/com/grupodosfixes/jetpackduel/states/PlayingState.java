package com.grupodosfixes.jetpackduel.states;

import com.grupodosfixes.jetpackduel.Game;
import com.grupodosfixes.jetpackduel.types.GameMode;

public class PlayingState implements State{

    private final Game game;
    private final GameMode mode;

    public PlayingState(Game game, GameMode mode) {
        this.game = game;
        this.mode = mode;
    }

    @Override
    public void enter() {

    }

    @Override
    public State update() {
        return this;
    }

    @Override
    public void exit() {

    }
}
