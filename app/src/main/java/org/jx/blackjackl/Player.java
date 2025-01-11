package org.jx.blackjackl;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Player {

    private final String name;
    private long payroll;
    private Hand hand;
    private PlayerStrategy playerStrategy;
            
    public Player(String name, long startingPayroll, PlayerStrategy playerStrategy){
        this.name = name;
        this.payroll = startingPayroll;
        this.playerStrategy = playerStrategy;
    }

    public String name(){
        return name;
    }

    public void replaceHand(Hand hand){
        this.hand = hand;
    }

    public List<Hand> playHand(DeckRevealer deck){
        List<Hand> completedHands = new ArrayList<>();
        Queue<Hand> remainingHands = new LinkedList<>();
        remainingHands.add(this.hand);
        while (!remainingHands.isEmpty()) { 
            var currentHand = remainingHands.peek();
            //TODO: Account for blackjack.
            var action = playerStrategy.getAction(currentHand);
            var result =  currentHand.takeAction(action, deck);
            if (result.secondHand() != null){
                remainingHands.add(result.secondHand());
            }
            if (result.endedTurn()){
                completedHands.add(remainingHands.poll());
            }
        }
        return completedHands;
    }

    public long getBetAmount(){
        return 5;
    }

    public void addToPayroll(long amount){
        payroll += amount;
    }

    public void subtractFromPayroll(long amount){
        payroll += amount;
    }
}
