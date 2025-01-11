package org.jx.blackjackl;

import java.util.Collections;
import java.util.Stack;

public class Deck implements DeckRevealer{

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

    public boolean isExhausted(){
        var expectedCardCount = originalSize * (1 - deckPenetration);
        return allCards.size() <= expectedCardCount;
    }

    @Override
    public Card pullCard(){
        var card = allCards.pop();
        return card;
    }

    Stack<Card> allCards(){
        return allCards;
    }
}
