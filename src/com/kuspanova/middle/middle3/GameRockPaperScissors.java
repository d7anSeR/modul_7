package com.kuspanova.middle.middle3;

import com.kuspanova.middle.middle2.PlayerGuess;

import java.util.Scanner;

public class GameRockPaperScissors {
    static private PlayerGuess firstPlayer = new PlayerGuess();
    static private PlayerGuess secondPlayer = new PlayerGuess();

    static boolean checkResult() {
        //Например: 0-камень, 1-ножницы, 2-бумага
        int computerNumber = firstPlayer.getNumber();
        int personNumber = secondPlayer.getNumber();
        if (computerNumber == 0 && personNumber == 1
                || computerNumber == 1 && personNumber == 2
                || computerNumber == 2 && personNumber == 0
        ) {
            return true;
        }
        return false;
    }

    static void game(Scanner scan) {
        firstPlayer.setNumber((int) (Math.random() * 3));
        System.out.println("----Камень-ножницы-бумага----");
        int choice;
        while (true) {
            System.out.println("Введите число от 0 до 2 (0-камень, 1-ножницы, 2-бумага): ");
            choice = scan.nextInt();
            if (choice == 0 || choice == 1 || choice == 2) {
                break;
            }
        }
        secondPlayer.setNumber(choice);
        System.out.println("Компьютер - " + firstPlayer.getNumber());
        System.out.println("Человек - " + secondPlayer.getNumber());
        if (checkResult()) {
            System.out.println("Выиграл компьютер");
        } else {
            System.out.println("Выиграл человек");
        }
    }
}