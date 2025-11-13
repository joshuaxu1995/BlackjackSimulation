package org.jx.blackjackl;

import java.util.List;

public interface HandPlayer {

    void replaceHand(Hand hand);

    double getBetAmount();

    void playHand(DeckRevealer deck, int dealerNum);

    public Hand initialHand();
}
