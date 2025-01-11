package org.jx.blackjackl;

import java.util.Collections;
import java.util.Stack;

public class Deck implements DeckRevealer{

    private final int originalSize;
    private Stack<Card> allCards;
    private final double deckPenetration;
    private final int deckCount;
        
    public static Deck initializeDeck(int numDecks, double deckPenetration){
        Stack<Card> cards = getCleanDeck(numDecks);
        return new Deck(numDecks, cards, deckPenetration);
    }

    private static Stack<Card> getCleanDeck(int numDecks) {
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
        return cards;
    }
    
    private Deck(int deckCount, Stack<Card> cards, double deckPenetration){
        this.deckCount = deckCount;
        this.originalSize = deckCount * 52;
        this.allCards = cards;
        this.deckPenetration = deckPenetration;
    }

    boolean isExhausted(){
        var expectedCardCount = originalSize * (1 - deckPenetration);
        return allCards.size() <= expectedCardCount;
    }

    @Override
    public void replaceIfNecessary(){
        if (isExhausted()){
            this.allCards = getCleanDeck(deckCount);
        }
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
