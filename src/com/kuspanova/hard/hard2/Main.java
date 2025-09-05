package com.kuspanova.hard.hard2;

public class Main {
    public static void main(String[] args) {
        Player p1 = new Player("Игрок 1");
        Player p2 = new Player("Игрок 2");

        Game game = new Game(p1, p2);
        game.playGame();
    }
}

