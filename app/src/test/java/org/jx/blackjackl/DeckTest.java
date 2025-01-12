package org.jx.blackjackl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DeckTest {

    private Deck newDeck;
    private DumbCardCounter cardCounter;
    
    @BeforeEach
    void beforeEach(){
        cardCounter = new DumbCardCounter();
        newDeck = Deck.initializeDeck(6, 0.7, cardCounter);
    }

    @Test
    void canInitializeDeckToRightSize(){
        assertEquals(312, newDeck.allCards().size());
    }

    @Test
    void canUpdateCount(){
        newDeck = Deck.initializeDeck(1, 0, cardCounter);
        newDeck.pullCard();
        assertNotEquals(0, cardCounter.getTrueCount());
        newDeck.replaceIfNecessary();
        assertEquals(0, cardCounter.getTrueCount());
    }

    @Test
    void canDealToRightPenetration(){
        for (var i = 0; i < 218; i++){
            newDeck.pullCard();
        }
        newDeck.replaceIfNecessary();
        assertEquals(94, newDeck.allCards().size());
        newDeck.pullCard();
        newDeck.replaceIfNecessary();
        assertEquals(312, newDeck.allCards().size());
    }
    
}
