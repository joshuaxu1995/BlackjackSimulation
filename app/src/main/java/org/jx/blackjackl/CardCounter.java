package org.jx.blackjackl;

public interface CardCounter {
    public void updateCount(Card card);
    public int getTrueCount();
    public void resetCount();
}
