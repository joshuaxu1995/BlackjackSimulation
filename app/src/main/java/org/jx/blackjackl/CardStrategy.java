package org.jx.blackjackl;

public interface CardStrategy {
    Action getAction(Hand hand, int dealerNum);
    boolean shouldTakeInsurance();
}
