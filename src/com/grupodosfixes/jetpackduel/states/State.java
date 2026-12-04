package com.grupodosfixes.jetpackduel.states;

public interface State {
    void enter();
    State update();
    void exit();
}
