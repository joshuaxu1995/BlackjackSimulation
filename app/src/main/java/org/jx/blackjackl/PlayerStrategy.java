package org.jx.blackjackl;

public interface PlayerStrategy {
    public Action getAction(Hand hand, int dealerNum);
}
