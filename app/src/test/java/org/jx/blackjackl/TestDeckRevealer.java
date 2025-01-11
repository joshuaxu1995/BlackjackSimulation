package org.jx.blackjackl;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class TestDeckRevealer implements DeckRevealer{

    private Queue<Card> cardQueue;
    
    public TestDeckRevealer(List<Card> cards){
        this.cardQueue = new LinkedList<>(cards);
    }

    @Override
    public Card pullCard() {
        return cardQueue.poll();
    }

    @Override
    public void replaceIfNecessary() {}
}