package com.kuspanova.middle.middle2;

import java.util.Scanner;

public class GameGuess {
    static PlayerGuess firstPlayer;
    static PlayerGuess secondPlayer;

    static int checkResult() {
        if (firstPlayer.getNumber() > secondPlayer.getNumber())
            return 1;
        else if (firstPlayer.getNumber() < secondPlayer.getNumber())
            return 2;
        else
            return 3;
    }

    static void game(Scanner scan, int attempts) {
        PlayerGuess computer = new PlayerGuess();
        PlayerGuess player = new PlayerGuess();
        computer.setNumber((int) (Math.random() * 10) + 1);
        boolean flagGame = true;
        int count = 0;
        while (flagGame) {
            count++;
            System.out.print("Введите ваше число:");
            int numberPerson = scan.nextInt();
            scan.nextLine();
            player.setNumber(numberPerson);
            firstPlayer = player;
            secondPlayer = computer;
            int resultChecking = checkResult();
            if (resultChecking == 1) {
                System.out.println("Число больше");
            } else if (resultChecking == 2) {
                System.out.println("Число меньше");
            } else {
                System.out.println("Ура!!! Вы угадали число!!!");
                flagGame = false;
            }
            if (resultChecking != 3) {
                if (count == attempts && attempts != 0) {
                    flagGame = false;
                } else {
                    System.out.println("-------------------");
                    System.out.println("Играем дальше? (введите \"y\" - если да, и \"n\" есть нет)");
                    System.out.println("Ваш ответ: ");
                    String choice = scan.nextLine();
                    if (choice.equals("y") || choice.equals("Y")) {
                        System.out.println("Продолжаем играть....");
                    } else if (choice.equals("n") || choice.equals("N")) {
                        System.out.println("Игра окончена! Спасибо за игру!:)");
                        flagGame = false;
                    } else {
                        System.out.println("Такого варианта нет!!!!");
                        flagGame = false;
                    }
                }
            }
        }
    }
}