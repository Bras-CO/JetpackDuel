package com.grupodosfixes.jetpackduel;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Game game = new Game();
            game.init();
            game.start();
        });
    }
}
