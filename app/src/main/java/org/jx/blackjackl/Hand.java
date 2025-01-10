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
public record Hand(long betSize, List<Card> cards) {

    enum Type{
        SOFT,
        HARD;
    }

    public record Value(int sum, Type type){}

    public static Hand startingHand(long betSize, Card card1, Card card2){
        return new Hand(betSize, List.of(card1, card2));
    }

    private List<Card> getCardsPlusNew(Card card) {
        List<Card> currentCards = new ArrayList<>();
        for (var inProgressCard: cards){
            currentCards.add(inProgressCard);
        }
        currentCards.add(card);
        return currentCards;
    }

    public Hand hit(Card card){ 
        List<Card> currentCards = getCardsPlusNew(card);
        return new Hand(betSize, currentCards);
    }

    public Hand doubleDown(Card card){ 
        List<Card> currentCards = getCardsPlusNew(card);
        return new Hand(betSize * 2, currentCards);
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
        //TODO: Test
        return cards.size() == 2 && value().sum == 21;
    }

    public boolean canSplit(){
        return cards.size() == 2 && cards.getFirst().rank() == cards.getLast().rank();
    }
}
