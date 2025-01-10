package org.jx.blackjackl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DeckTest {

    private Deck newDeck;
    
    @BeforeEach
    void beforeEach(){
        newDeck = Deck.initializeDeck(6, 0.7);
    }

    @Test
    void canInitializeDeckToRightSize(){
        assertEquals(312, newDeck.allCards().size());
    }

    @Test
    void canDealToRightPenetration(){
        for (var i = 0; i < 218; i++){
            newDeck.pullCard();
        }
        assertFalse(newDeck.isExhausted());
        newDeck.pullCard();
        assertTrue(newDeck.isExhausted());
    }
    
}
