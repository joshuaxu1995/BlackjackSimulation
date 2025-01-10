package org.jx.blackjackl;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
        for (var i = 0; i < 217; i++){
            newDeck.dealCard();
        }
        assertEquals(false, newDeck.dealCard().exhausted());
        assertEquals(true, newDeck.dealCard().exhausted());
    }
    
}
