package com.grupodosfixes.jetpackduel.states;

import com.grupodosfixes.jetpackduel.Game;

public class MenuState implements State{

    private final Game game;

    public MenuState(Game game) {
        this.game = game;
    }

    @Override
    public void enter() {
        System.out.println("Entrei no menu!");
    }

    @Override
    public State update() {
        return this;
    }

    @Override
    public void exit() {

    }
}
