package com.grupodosfixes.jetpackduel.states;

import com.grupodosfixes.jetpackduel.Game;

public class VictoryState implements State{

    private final Game game;

    public VictoryState(Game game) {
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
