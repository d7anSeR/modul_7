package com.kuspanova.middle.middle2;

import java.util.Scanner;

public class MainGuess {
    /**
     * Должно быть 2 игрока. Первый (сама программа) загадывает число от 1 до 10.
     * Второй должен угадать число, вводя его на клавиатуре.
     * Если число больше предложенного, программа должна выводить “число больше”, если меньше — то “число меньше”.
     * Должно быть 2 режима игры: без указания количество попыток и с ограниченным числом попыток.
     * Игра должны быть написана в ООП стиле, с использованием классов и методов.
     */
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Какой режим игры будем использовать?");
        System.out.println("1. Без указания кол-ва попыток");
        System.out.println("2. С ограниченным кол-вом");
        System.out.println("Ваш выбор: ");
        int choiceGame = scan.nextInt();
        System.out.println();
        if (choiceGame == 1) {
            GameGuess.game(scan, 0);
        } else if (choiceGame == 2) {
            System.out.print("Введите число попыток: ");
            int attempts = scan.nextInt();
            GameGuess.game(scan, attempts);
        } else {
            System.out.println("Такого варианта нет!");
        }
    }

}

