package com.kuspanova.hard.hard2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Player {
    private final String name;
    private final List<String> cards;
    private int score;

    public Player(String name) {
        this.name = name;
        this.cards = new ArrayList<>();
        this.score = 0;
        initCards();
    }

    private void initCards() {
        cards.add("камень");
        cards.add("ножницы");
        cards.add("бумага");
        cards.add("колодец");
        Collections.shuffle(cards);
    }

    public String playCard() {
        if (cards.isEmpty()) return null;
        return cards.remove(0);
    }

    public void addScore() {
        score++;
    }

    public int getScore() {
        return score;
    }

    public String getName() {
        return name;
    }

    public boolean hasCards() {
        return !cards.isEmpty();
    }
}
