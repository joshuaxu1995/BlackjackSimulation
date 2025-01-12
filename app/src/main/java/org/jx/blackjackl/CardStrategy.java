package org.jx.blackjackl;

public interface CardStrategy {
    public Action getAction(Hand hand, int dealerNum);
}
