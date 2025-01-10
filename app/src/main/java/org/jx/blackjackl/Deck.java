package org.jx.blackjackl;

import java.util.Collections;
import java.util.Stack;

public class Deck {

    private int originalSize;
    private Stack<Card> allCards;
    private final double deckPenetration;
    
    public static Deck initializeDeck(int numDecks, double deckPenetration){
        Stack<Card> cards = new Stack<>();
        for (int i = 0; i < numDecks; i++){
            for (var rank: Rank.values()){
                for (var suit: Suit.values()){
                    var card = new Card(rank, suit);
                    cards.add(card);
                }
            }
        }
        Collections.shuffle(cards);
        return new Deck(cards, deckPenetration);
    }

    private Deck(Stack<Card> cards, double deckPenetration){
        this.originalSize = cards.size();
        this.allCards = cards;
        this.deckPenetration = deckPenetration;
    }

    public record CardAndDeckStatus(Card card, boolean exhausted) {}

    public CardAndDeckStatus dealCard(){
        var card = allCards.pop();
        var expectedCardCount = originalSize * (1 - deckPenetration);
        var exhausted = allCards.size() <= expectedCardCount;
        return new CardAndDeckStatus(card, exhausted); 
    }

    Stack<Card> allCards(){
        return allCards;
    }
}
