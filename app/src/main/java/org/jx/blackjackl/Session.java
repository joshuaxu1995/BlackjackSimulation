package org.jx.blackjackl;

import java.util.List;

import org.jx.blackjackl.Session.Outcome;

public class Session {

    private Deck deck;
    private List<Player> players;
    private Dealer dealer;

    public Session(List<Player> players, Deck deck){
        this.deck = deck;
        this.players = players;
        this.dealer = new Dealer();
    }

    enum Outcome{
        PLAYER_BLACKJACK,
        PLAYER_WIN,
        PUSH,
        DEALER_WIN
    }

    public static void main(String[] args){
        var deckCount = 6;
        var deckPenetration = 0.8;
        var player1 = new Player("Jimmy", 1_000_000, new BasicPlayerStrategy());
        var session = new Session(List.of(player1), Deck.initializeDeck(deckCount, deckPenetration));
        session.playRounds(150);
        System.out.println(player1.getPayroll());
    }

    void playRounds(long numberRounds){
        for (int i = 0; i < numberRounds; i++){
            playRound();
        }
    }

    void playRound(){
        initializeTable();
        var dealerShouldTakeAction = false;
        for (var player: players){
            dealerShouldTakeAction |= player.playHand(deck);
        }
        if (dealerShouldTakeAction){
            var dealerHand = dealer.playHand(deck);
            determineOutcome(dealerHand);
        }
        deck.replaceIfNecessary();
    }

    private void initializeTable() {
        for (var player: players){
            var hand = Hand.startingHand(player.getBetAmount(), deck.pullCard(), deck.pullCard());
            player.replaceHand(hand);
        }
        dealer.replaceHand(Hand.dealerStarthand(deck.pullCard(), deck.pullCard()));
    }

    private void determineOutcome(Hand dealerHand) {
        for (var player: players){
            for (var hand: player.hands()){
                Outcome compare = compare(dealerHand, hand);
                if (compare == Outcome.DEALER_WIN){
                    // System.out.println("Dealer win: " + dealerHand + " and player: " + hand);
                    player.subtractFromPayroll(hand.betSize());
                }
                else if (compare == Outcome.PLAYER_WIN){
                    // System.out.println("Player win: " + dealerHand + " and player: " + hand);
                    player.addToPayroll(hand.betSize());
                }
                else if (compare == Outcome.PLAYER_BLACKJACK){
                    // System.out.println("Player win: " + dealerHand + " and player: " + hand);
                    player.addToPayroll((long) (hand.betSize() * 1.5));
                }
            }
        }
    }

    static Outcome compare(Hand dealerHand, Hand playerHand){
        // System.out.println("Dealer: " + dealerHand + " and player: " + playerHand);
        if (dealerHand.busted()){
            //TODO: Test this line.
            return Outcome.PLAYER_WIN;
        }
        if (playerHand.isBlackJack() || dealerHand.isBlackJack()){
            if (playerHand.isBlackJack() && dealerHand.isBlackJack()){
                return Outcome.PUSH;
            } else if (playerHand.isBlackJack()){
                return Outcome.PLAYER_BLACKJACK;
            } else{
                return Outcome.DEALER_WIN;
            }
        }
        var playerValue = playerHand.value().sum();
        var dealerValue = dealerHand.value().sum();
        if (playerValue > dealerValue){
            return Outcome.PLAYER_WIN;
        } else if (playerValue < dealerValue){
            return Outcome.DEALER_WIN;
        }
        return Outcome.PUSH;
    } 
}
