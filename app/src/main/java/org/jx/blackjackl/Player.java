package org.jx.blackjackl;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Player {

    private final String name;
    private long payroll;
    private List<Hand> hands;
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
        this.hands = new ArrayList<>();
        hands.add(hand);
    }

    public List<Hand> hands(){
        return this.hands;
    }

    public boolean playHand(DeckRevealer deck){
        List<Hand> completedHands = new ArrayList<>();
        Queue<Hand> remainingHands = new LinkedList<>();
        remainingHands.add(this.hands.getFirst());
        while (!remainingHands.isEmpty()) { 
            var currentHand = remainingHands.peek();
            //TODO: Account for blackjack.
            var action = playerStrategy.getAction(currentHand);
            var result = currentHand.takeAction(action, deck);
            if (result.isPresent()){
                remainingHands.add(result.get());
            }
            if (currentHand.busted()){
                remainingHands.poll();
                subtractFromPayroll(currentHand.betSize());
            }
            else if (currentHand.turnEnded()){
                completedHands.add(remainingHands.poll());
            }
        }
        hands = completedHands;
        return !hands.isEmpty();
    }

    public long getBetAmount(){
        return 5;
    }

    public long getPayroll(){
        return payroll;
    }

    public void addToPayroll(long amount){
        payroll += amount;
    }

    public void subtractFromPayroll(long amount){
        addToPayroll(-amount);
    }
}
