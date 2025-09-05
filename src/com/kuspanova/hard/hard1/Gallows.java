package com.kuspanova.hard.hard1;

public class Gallows {
    private final String word;
    private final char[] maskedWord;
    private int mistakes;
    private final int maxMistakes = 6;

    public Gallows(String word) {
        this.word = word.toLowerCase();
        this.maskedWord = new char[word.length()];
        for (int i = 0; i < word.length(); i++) {
            maskedWord[i] = '*';
        }
        this.mistakes = 0;
    }

    public void checkLetter(char letter) {
        letter = Character.toLowerCase(letter);
        boolean found = false;

        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == letter) {
                maskedWord[i] = letter;
                found = true;
            }
        }

        if (!found) {
            mistakes++;
            System.out.println("Буквы '" + letter + "' нет в слове!");
        } else {
            System.out.println("Есть буква '" + letter + "'!");
        }
    }

    public boolean checkWord() {
        return word.equals(String.valueOf(maskedWord));
    }

    public String getMaskedWord() {
        return String.valueOf(maskedWord);
    }

    public boolean isGameOver() {
        return mistakes >= maxMistakes;
    }

    public int getMistakes() {
        return mistakes;
    }

    public int getMaxMistakes() {
        return maxMistakes;
    }
}

