package com.example.spring1;

public class GameRunner {
    MarioGame game;
    public GameRunner(MarioGame game) {
        this.game = game;
    }
    public void run() {
        System.out.println("MarioGame is running " + game);
        game.up();
        game.left();
        game.down();
        game.right();
    }
}
