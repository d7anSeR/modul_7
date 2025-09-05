package com.kuspanova.middle.middle1;

import java.util.Scanner;

public class MainThimbles {
    public static void main(String[] args) {
        Player player = new Player();
        while (player.getWinCounter() < 3) {
            System.out.println("----Игра----");
            System.out.println("Выбери в каком из стаканов монетка: в 1-ом, 2-ом или 3-ем?");
            int cup = Thimble.showNumberThimble();
            Scanner scan = new Scanner(System.in);
            System.out.print("Ваш вариант ответа: ");
            int choice = scan.nextInt();
            if (choice != 1 && choice != 2 && choice != 3) {
                System.out.println("Такого варианта нет!");
                System.out.println("Попробуйте еще раз.\n");
            } else {
                if (cup == choice) {
                    player.increaseWinCounter();
                    System.out.println("Поздравляю!!! Вы выиграли!!!)");
                } else {
                    System.out.println("Компьютер спрятал монетку в наперстке под №" + cup);
                    System.out.println("Увы...Но вы не угадали");
                    System.out.println("Попробуйте еще раз.\n");
                }
            }
        }
    }
}

