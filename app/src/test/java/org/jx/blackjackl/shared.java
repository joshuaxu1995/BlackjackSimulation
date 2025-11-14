package org.jx.blackjackl;

import java.util.List;

public class shared {
    public static Card card(Rank rank){
        return new Card(rank, Suit.DIAMOND);
    }

    static Hand blackJackhand(){
        var card1= card(Rank.TEN);
        var card2 = card(Rank.ACE);
        var hand = new Hand(5, List.of(card1, card2));
        return hand;
    }

    static Hand fiveHand(){
        return new Hand(5, List.of(card(Rank.TWO), card(Rank.THREE)));
    }

    static Hand sixHand(){
        return new Hand(5, List.of(card(Rank.TWO), card(Rank.FOUR)));
    }

    static Hand sevenHand(){
        return new Hand(5, List.of(card(Rank.TWO), card(Rank.FIVE)));
    }

    static Hand eightHand(){
        return new Hand(5, List.of(card(Rank.THREE), card(Rank.FIVE)));
    }

    static Hand nineHand(){
        return new Hand(5, List.of(card(Rank.THREE), card(Rank.SIX)));
    }

    static Hand tenHand(){
        return new Hand(5, List.of(card(Rank.THREE), card(Rank.SEVEN)));
    }

    static Hand elevenHand(){
        return new Hand(5, List.of(card(Rank.THREE), card(Rank.EIGHT)));
    }

    static Hand twelveHand(){
        return new Hand(5, List.of(card(Rank.FOUR), card(Rank.EIGHT)));
    }

    static Hand thirteenHand(){
        return new Hand(5, List.of(card(Rank.FIVE), card(Rank.EIGHT)));
    }

    static Hand fourteenHand(){
        return new Hand(5, List.of(card(Rank.FIVE), card(Rank.NINE)));
    }

    static Hand fifteenHand(){
        return new Hand(5, List.of(card(Rank.SIX), card(Rank.NINE)));
    }

    static Hand sixteenHand(){
        return sixteenHand(2);
    }

    static Hand sixteenHand(int cardCount){
        if (cardCount == 3){
            return new Hand(5, List.of(card(Rank.TWO), card(Rank.TWO), card(Rank.TEN)));
        } else if (cardCount == 2){
            return new Hand(5, List.of(card(Rank.SIX), card(Rank.TEN)));
        } else {
            throw new IllegalArgumentException("Card count must be 2 or 3, got: " + cardCount);
        }
    }

    static Hand seventeenHand(){
        return new Hand(5, List.of(card(Rank.SEVEN), card(Rank.TEN)));
    }

    static Hand eighteenHand(){
        return new Hand(5, List.of(card(Rank.EIGHT), card(Rank.TEN)));
    }

    static Hand nineteenHand(){
        return new Hand(5, List.of(card(Rank.NINE), card(Rank.TEN)));
    }

    static Hand twentyHand(){
        return new Hand(5, List.of(card(Rank.JACK), card(Rank.TEN)));
    }

    static Hand twentyOneHand(){
        return new Hand(5, List.of(card(Rank.SEVEN), card(Rank.TEN), card(Rank.FOUR)));
    }

    static Hand handByValue(int value){
        return handByValue(value, 2);
    }   

    static Hand handByValue(int value, int cardCount){
        return switch (value) {
            case 5 -> fiveHand();
            case 6 -> sixHand();
            case 7 -> sevenHand();
            case 8 -> eightHand();
            case 9 -> nineHand();
            case 10 -> tenHand();
            case 11 -> elevenHand();
            case 12 -> twelveHand();
            case 13 -> thirteenHand();
            case 14 -> fourteenHand();
            case 15 -> fifteenHand();
            case 16 -> sixteenHand(cardCount);
            case 17 -> seventeenHand();
            case 18 -> eighteenHand();
            case 19 -> nineteenHand();
            case 20 -> twentyHand();
            case 21 -> twentyOneHand();
            default -> throw new IllegalArgumentException("Hand value must be between 5 and 21, got: " + value);
        };
    }

    static Hand splitHand(Rank rank){
        return new Hand(5, List.of(card(rank), card(rank)));
    }
}
