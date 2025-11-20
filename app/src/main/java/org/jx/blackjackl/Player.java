package org.jx.blackjackl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class Player implements HandPlayer {

    private final String name;
    private double payroll;
    private List<Hand> hands;
    private CardStrategy playerStrategy;

    List<Hand> bustedHands;
    List<Hand> surrenderedHands;
    long handsPlayed;
    long bustedHandCount;
    Map<Action, Long> actionCounts;
    private BettingStrategy bettingStrategy;

    public Player(String name, double startingPayroll, CardStrategy playerStrategy, BettingStrategy bettingStrategy){
        this.name = name;
        this.payroll = startingPayroll;
        this.playerStrategy = playerStrategy;
        this.bettingStrategy = bettingStrategy;
        actionCounts = new HashMap<>();
    }

    public String name(){
        return name;
    }

    @Override
    public void replaceHand(Hand hand){
        this.hands = new ArrayList<>();
        this.bustedHands = new ArrayList<>();
        this.surrenderedHands = new ArrayList<>();
        hands.add(hand);
    }

    @Override
    public Hand initialHand(){
        return hands.get(0);
    }

    public List<Hand> comparableHands(){
        List<Hand> hands = new ArrayList<>();
        hands.addAll(this.hands);
        return hands;
    }

    public List<Hand> playableHands(){
        return this.hands;
    }

    public boolean chooseIfToTakeInsurance(){
        return playerStrategy.shouldTakeInsurance();
    }

    @Override
    public void playHand(DeckRevealer deck, int dealerNum){
        List<Hand> completedHands = new ArrayList<>();
        Queue<Hand> remainingHands = new LinkedList<>();
        remainingHands.add(this.hands.getFirst());
        while (!remainingHands.isEmpty()) {
            var currentHand = remainingHands.peek();
            var action = playerStrategy.getAction(currentHand, dealerNum);
            // if (action == Action.SPLIT){
            //     System.out.println("Throw breakpoint here. TODO: Remove statement later");
            // }

            var toDoRemovePreviousHandRanks = currentHand.ranks();
            var result = currentHand.takeAction(action, deck);
            //TODO: Remove this line.
            // if (action == Action.STAND){
            // }
            if (name.equals("DumbJimmy")){
                System.out.println("previous hand: " + toDoRemovePreviousHandRanks + " and current hand: " + currentHand.ranks() + " and dealer num: " + dealerNum + " and action: " + action);
            }
            actionCounts.put(action, actionCounts.getOrDefault(action, 0L) + 1);
            if (result.isPresent()){
                remainingHands.add(result.get());
            }
            if (currentHand.surrendered()){
                surrenderedHands.add(remainingHands.poll());
            }
            else if (currentHand.busted()){
                bustedHandCount++;
                bustedHands.add(remainingHands.poll());
            }
            else if (currentHand.turnEnded()){
                completedHands.add(remainingHands.poll());
            }
        }
        hands = completedHands;
        handsPlayed++;
    }

    @Override
    public double getBetAmount(){
        return bettingStrategy.getBetAmount();
    }

    public double getPayroll(){
        return payroll;
    }

    public void addToPayroll(double amount){
        payroll += amount;
    }

    public void subtractFromPayroll(double amount){
        addToPayroll(-amount);
    }
}
