package org.jx.blackjackl;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import static org.jx.blackjackl.Action.HIT;
import static org.jx.blackjackl.Action.STAND;
import static org.jx.blackjackl.Rank.ACE;
import static org.jx.blackjackl.Rank.FIVE;
import static org.jx.blackjackl.Rank.JACK;
import static org.jx.blackjackl.Rank.NINE;
import static org.jx.blackjackl.Rank.TEN;

public class PlayerTest {
    
    private Player player;
    
    @BeforeEach
    void beforeEach(){
        player = new Player("bob", 5, new DumbCardStrategy(), new FlatBettingStrategy(5));
        player.replaceHand(new Hand(2, List.of(shared.card(Rank.FIVE),  shared.card(Rank.NINE))));
    }

    @Nested
    class SimpleHand{

        private List<Hand> result;
        
        @BeforeEach
        void beforeEach(){
            DeckRevealer testDeckRevealer = new TestDeckRevealer(List.of(shared.card(Rank.THREE), shared.card(Rank.JACK)));    
            player.playHand(testDeckRevealer, 8);    
            result = player.playableHands();
        }

        @Test
        void canPlayOutHand(){
            assertEquals(1, result.size());
            assertEquals(List.of(Rank.FIVE, Rank.NINE, Rank.THREE), result.getFirst().ranks());
        }

        @Test
        void shouldIncrementHands(){
            assertEquals(1, player.handsPlayed);
        }

        @Test
        void shouldIncrementActionsMetric(){
            assertEquals(2, player.actionCounts.size());
            assertEquals(1, player.actionCounts.get(STAND));
            assertEquals(1, player.actionCounts.get(HIT));
        }
    }

    @Test
    void canSurrenderHand(){
        var revealer = new TestDeckRevealer(List.of(shared.card(Rank.JACK)));
        player.playHand(revealer, 8);    
        var result = player.playableHands();
        assertEquals(0, result.size());
        assertEquals(1, player.bustedHandCount);
        assertEquals(1, player.bustedHands.size());
        assertEquals(List.of(FIVE, NINE, JACK), player.bustedHands.getFirst().ranks());
    }

    @Test
    void canPlayOutHandInvolvingBust(){
        var revealer = new TestDeckRevealer(List.of(shared.card(Rank.JACK)));
        player.playHand(revealer, 8);    
        var result = player.playableHands();
        assertEquals(0, result.size());
        assertEquals(1, player.bustedHandCount);
        assertEquals(1, player.bustedHands.size());
        assertEquals(List.of(FIVE, NINE, JACK), player.bustedHands.getFirst().ranks());
    }

    @Test
    void blackjackHandShouldAddToOtherHand(){
        player.replaceHand(new Hand(5, List.of(shared.card(Rank.TEN),  shared.card(Rank.ACE))));
        var revealer = new TestDeckRevealer(List.of());
        player.playHand(revealer, -1);    
        var result = player.playableHands();
        assertEquals(0, result.size());
        assertEquals(1, player.blackjackHands.size());
        assertEquals(List.of(TEN, ACE), player.blackjackHands.getFirst().ranks());
    }

    @Test
    void canPlayOutHandInvolvingSplit(){
        player.replaceHand(new Hand(2, List.of(shared.card(Rank.EIGHT),  shared.card(Rank.EIGHT))));
        var revealer = new TestDeckRevealer(List.of(shared.card(Rank.THREE), shared.card(Rank.JACK), shared.card(Rank.SEVEN)));
        player.playHand(revealer, 8);    
        var result = player.playableHands();
        assertEquals(2, result.size());
        assertEquals(List.of(Rank.EIGHT, Rank.THREE, Rank.SEVEN), result.getFirst().ranks());
        assertEquals(List.of(Rank.EIGHT, Rank.JACK), result.getLast().ranks());
    }
}
