package org.jx.blackjackl;

import java.util.ArrayList;
import java.util.List;

public class Player {

    private final String name;
    private final long startingSize;
    private final List<Hand> hands;
        
    public Player(String name, long startingSize){
        this.name = name;
        this.startingSize = startingSize;
        this.hands = new ArrayList<>();
    }


}
