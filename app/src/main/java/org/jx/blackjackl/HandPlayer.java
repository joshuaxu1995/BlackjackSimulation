package org.jx.blackjackl;

import java.util.List;

public interface HandPlayer {

    void replaceHand(Hand hand);

    long getBetAmount();

    boolean playHand(DeckRevealer deck, int dealerNum);

    public List<Hand> hands();
}