package com.kuspanova.hard.hard2;

public class Game {
    private final Player player1;
    private final Player player2;

    public Game(Player p1, Player p2) {
        this.player1 = p1;
        this.player2 = p2;
    }

    private Player checkWinner(String c1, String c2) {
        if (c1.equals(c2)) return null;

        switch (c1) {
            case "камень" -> {
                if (c2.equals("ножницы")) return player1;
                if (c2.equals("колодец") || c2.equals("бумага")) return player2;
            }
            case "ножницы" -> {
                if (c2.equals("бумага")) return player1;
                if (c2.equals("камень") || c2.equals("колодец")) return player2;
            }
            case "бумага" -> {
                if (c2.equals("камень") || c2.equals("колодец")) return player1;
                if (c2.equals("ножницы")) return player2;
            }
            case "колодец" -> {
                if (c2.equals("камень") || c2.equals("ножницы")) return player1;
                if (c2.equals("бумага")) return player2;
            }
        }
        return null;
    }

    public void playGame() {
        int round = 1;
        while (player1.hasCards() && player2.hasCards()) {
            System.out.println("\n=== Раунд " + round + " ===");

            String c1 = player1.playCard();
            String c2 = player2.playCard();

            System.out.println(player1.getName() + " кладёт " + c1);
            System.out.println(player2.getName() + " кладёт " + c2);

            Player winner = checkWinner(c1, c2);

            if (winner == null) {
                System.out.println("Ничья!");
            } else {
                System.out.println("Победитель раунда: " + winner.getName());
                winner.addScore();
            }
            round++;
        }

        System.out.println("\n=== Игра окончена ===");
        System.out.println(player1.getName() + " очки: " + player1.getScore());
        System.out.println(player2.getName() + " очки: " + player2.getScore());

        if (player1.getScore() > player2.getScore()) {
            System.out.println("Победил " + player1.getName());
        } else if (player2.getScore() > player1.getScore()) {
            System.out.println("Победил " + player2.getName());
        } else {
            System.out.println("Ничья!");
        }
    }
}