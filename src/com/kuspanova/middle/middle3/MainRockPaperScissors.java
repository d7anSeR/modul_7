package com.kuspanova.middle.middle3;

import java.util.Scanner;

public class MainRockPaperScissors {
    /**
     * Написать игру “Камень-ножницы-бумага”
     * Программа выбирает случайным образом число от 0 до 2.
     * Под каждым номером содержится либо камень, либо ножницы, либо бумага.
     * Например: 0-камень, 1-ножницы, 2-бумага
     * Программа предлагает ввести вам число от 0 до 2.
     * Если ваши числа совпали — то ничья, если нет — то камень бьёт ножницы, ножницы — бумагу и т.д.
     */
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        GameRockPaperScissors.game(scan);
    }
}

