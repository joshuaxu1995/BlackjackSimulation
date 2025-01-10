package org.jx.blackjackl;

import java.util.ArrayList;
import java.util.List;

public class Player {

    private final String name;
    private long payroll;
    private final List<Hand> hands;
        
    public Player(String name, long startingPayroll){
        this.name = name;
        this.payroll = startingPayroll;
        this.hands = new ArrayList<>();
    }

    public String name(){
        return name;
    }


    public Action getAction(Hand hand){
        var sum = hand.value().sum();
        if (sum >= 17){
            return Action.STAND;
        } else{
            return Action.HIT;
        }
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
