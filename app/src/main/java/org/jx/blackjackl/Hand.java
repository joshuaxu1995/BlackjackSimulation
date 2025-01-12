/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */

package org.jx.blackjackl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author michaelxu
 */
public class Hand {

    private double betSize;
    private final List<Card> cards;
    private boolean turnEnded;
    private boolean surrendered;

    Hand(double betSize, List<Card> cards){
        this.betSize = betSize;
        this.cards = new ArrayList<>(cards);
        this.turnEnded = false;
    }

    enum Type{
        SOFT,
        HARD;
    }

    public record Value(int sum, Type type){}

    public static Hand firstCardToHand(double betSize, Card card1){
        List<Card> cards = new ArrayList<>();
        cards.add(card1);
        return new Hand(betSize, cards);
    }

    public void addSecondHardToHand(Card card2){
        cards.add(card2);
    }

    public static Hand dealerStarthand(Card card1){
        return firstCardToHand(-1, card1);
    }

    public Optional<Hand> takeAction(Action action, DeckRevealer deck){
        if (!canAction(action)){
            //TODO: Untested.
            throw new IllegalArgumentException("Cannot take action: " + action + " on hand: " + this);
        }
        return switch (action){
            case STAND -> stand();
            case DOUBLE -> doubleDown(deck.pullCard());
            case HIT -> hit(deck.pullCard());
            case SPLIT -> split(deck.pullCard(), deck.pullCard());
            case SURRENDER ->surrender();
        };
    }

    private Optional<Hand> split(Card card1, Card card2){
        var secondOriginalCard = cards.get(1);
        cards.remove(1);
        var secondHand = Hand.firstCardToHand(betSize, secondOriginalCard);
        this.addSecondHardToHand(card1);
        secondHand.addSecondHardToHand(card2);
        turnEnded = false;
        return Optional.of(secondHand);
    }

    private Optional<Hand> stand(){
        turnEnded = true;
        return Optional.empty();
    }

    private Optional<Hand> hit(Card card){ 
        cards.add(card);
        turnEnded = busted();
        return Optional.empty();
    }

    private Optional<Hand> doubleDown(Card card){ 
        cards.add(card);
        betSize *= 2;
        turnEnded = true;
        return Optional.empty();
    }

    private Optional<Hand> surrender(){
        turnEnded = true;
        surrendered = true;
        return Optional.empty();
    }

    boolean turnEnded(){
        return turnEnded;
    }

    double betSize(){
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

    public boolean canAction(Action action){
        if (turnEnded){
            return false;
        }
        return switch (action){
            case STAND -> true;
            case HIT -> true;
            case DOUBLE -> cards.size() == 2;
            case SPLIT -> cards.size() == 2 && cards.getFirst().rank() == cards.getLast().rank();
            case SURRENDER -> cards.size() == 2;
        };
    }

    public boolean busted(){
        return value().sum > 21;
    }

    public boolean isBlackJack(){
        return cards.size() == 2 && value().sum == 21;
    }

    public boolean surrendered(){
        return surrendered;
    }

    public List<Rank> ranks(){
        return cards.stream().map(Card::rank).toList();
    }

    //TODO: Test
    @Override 
    public String toString(){
        return String.join(" ", cards.toString());
    }
}
