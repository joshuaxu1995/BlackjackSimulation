/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */

package org.jx.blackjackl;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author michaelxu
 */
public class Hand {

    private long betSize;
    private final List<Card> cards;

    Hand(long betSize, List<Card> cards){
        this.betSize = betSize;
        this.cards = cards;
    }

    enum Type{
        SOFT,
        HARD;
    }

    public record Value(int sum, Type type){}

    public static Hand startingHand(long betSize, Card card1, Card card2){
        List<Card> cards = new ArrayList<>();
        cards.add(card1);
        cards.add(card2);
        return new Hand(betSize, cards);
    }

    public boolean takeAction(Action action, Deck deck){
        if (action == Action.STAND){
            return stand();
        } 
        if (action == Action.DOUBLE){
            return doubleDown(deck.pullCard());
        } 
        if (action == Action.HIT){
            return hit(deck.pullCard());
        }
        //TODO:
        return false;
    }

    public boolean stand(){
        return true;
    }

    public boolean hit(Card card){ 
        cards.add(card);
        return busted();
    }

    public boolean doubleDown(Card card){ 
        cards.add(card);
        betSize *= 2;
        return true;
    }

    long betSize(){
        return betSize;
    }

    public Value value(){
        var total = 0;
        Type type = Type.HARD;
        for (var card: cards){
            var rank = card.rank();
            if (rank != Rank.ACE){
                total += card.rank().value;
            } else{
                total += 11;
                if (total > 21){
                    total -= 10;
                } else{
                    type = Type.SOFT;
                }
            }
        }
        return new Value(total, type);
    }

    public boolean canDouble(){
        return cards.size() == 2;
    }

    public boolean busted(){
        return value().sum > 21;
    }

    public boolean isBlackJack(){
        return cards.size() == 2 && value().sum == 21;
    }

    public boolean canSplit(){
        return cards.size() == 2 && cards.getFirst().rank() == cards.getLast().rank();
    }
}
