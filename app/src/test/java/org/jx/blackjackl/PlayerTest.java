package org.jx.blackjackl;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PlayerTest {
    
    private Player player;
    
    @BeforeEach
    void beforeEach(){
        player = new Player("bob", 5, new DumbPlayerStrategy());
        player.replaceHand(Hand.startingHand(2, shared.card(Rank.FIVE),  shared.card(Rank.NINE)));
    }

    @Test
    void canPlayOutHandInvolvingStand(){
        var cards = List.of(shared.card(Rank.THREE), shared.card(Rank.JACK));
        Queue<Card> cardQueue = new LinkedList<>(cards);
        player.playHand(() -> cardQueue.poll());    
        var result = player.hands();
        assertEquals(1, result.size());
        assertEquals(List.of(Rank.FIVE, Rank.NINE, Rank.THREE), result.getFirst().ranks());
    }

    @Test
    void canPlayOutHandInvolvingBust(){
        var cards = List.of(shared.card(Rank.JACK));
        Queue<Card> cardQueue = new LinkedList<>(cards);
        player.playHand(() -> cardQueue.poll());    
        var result = player.hands();
        assertEquals(0, result.size());
        assertEquals(3, player.getPayroll());
    }

    @Test
    void canPlayOutHandInvolvingSplit(){
        player.replaceHand(Hand.startingHand(2, shared.card(Rank.EIGHT),  shared.card(Rank.EIGHT)));
        var cards = List.of(shared.card(Rank.THREE), shared.card(Rank.JACK), shared.card(Rank.SEVEN));
        Queue<Card> cardQueue = new LinkedList<>(cards);
        player.playHand(() -> cardQueue.poll());    
        var result = player.hands();
        assertEquals(2, result.size());
        assertEquals(List.of(Rank.EIGHT, Rank.THREE, Rank.SEVEN), result.getFirst().ranks());
        assertEquals(List.of(Rank.EIGHT, Rank.JACK), result.getLast().ranks());
    }
}
