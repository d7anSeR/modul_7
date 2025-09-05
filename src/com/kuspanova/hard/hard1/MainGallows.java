package com.kuspanova.hard.hard1;

import java.util.Scanner;

public class MainGallows {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Первый игрок, введите загаданное слово: ");
        String word = scan.nextLine().toLowerCase();

        Gallows gallows = new Gallows(word);


        while (true) {
            System.out.println("\nСлово: " + gallows.getMaskedWord());
            System.out.println("Ошибок: " + gallows.getMistakes() + "/" + gallows.getMaxMistakes());

            System.out.print("Второй игрок, введите букву: ");
            String input = scan.nextLine().toLowerCase();

            if (input.length() != 1) {
                System.out.println("Введите только одну букву!");
                continue;
            }

            char letter = input.charAt(0);
            gallows.checkLetter(letter);

            if (gallows.checkWord()) {
                System.out.println("\nУра! Слово угадано: " + gallows.getMaskedWord());
                break;
            }

            if (gallows.isGameOver()) {
                System.out.println("\nИгра окончена! Вы проиграли!");
                System.out.println("Было загадано слово: " + word);
                break;
            }
        }

        scan.close();
    }
}
