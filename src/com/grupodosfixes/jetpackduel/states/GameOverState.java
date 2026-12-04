package com.grupodosfixes.jetpackduel.states;

import com.grupodosfixes.jetpackduel.Game;

public class GameOverState implements State{

    private final Game game;

    public GameOverState(Game game) {
        this.game = game;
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
