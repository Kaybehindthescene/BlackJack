package com.pluralsight;

import java.util.ArrayList;

public class Hand {
    private ArrayList<Card> cards;

    public Hand() {
        cards = new ArrayList<>();
    }

    // A Card is dealt to the Hand and the Hand is responsible // to store the card
    public void deal(Card card) {
        cards.add(card);
    }

    public int getSize() {
        return cards.size();
    }

    // The Hand uses the methods of each card to determine // the value of each card - and adds up all values
    public int getValue() {
        int value = 0;
        int aceCount = 0;

        for (Card card : cards) {
            card.flip(); // turn the card over to see the value
            int cardValue = card.getPointValue();
            //if the card class returns 11 we count them
            if (cardValue == 11){
                aceCount++;
            }
            value += cardValue;
            card.flip(); // hide the card again
        }//if value is less than 21 make some aces count as 1 instead of 11
        while (value > 21 && aceCount > 0) {
            value -= 10; // make one ace a 1 from 11
            aceCount --;
        }
        return value;
    }
}