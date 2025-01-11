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
}
