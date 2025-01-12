package org.jx.blackjackl;

import java.lang.module.Configuration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.jx.blackjackl.Rank.ACE;

public class Session {

    private DeckRevealer deck;
    private List<Player> players;
    private Dealer dealer;
    Map<Outcome, Long> outcomes;
    private ConfigurationRules configurationRules;

    public Session(List<Player> players, ConfigurationRules configurationRules, DeckRevealer deck){
        this.deck = deck;
        this.players = players;
        this.dealer = new Dealer(configurationRules.dealerHitsSoftSeventeen());
        this.outcomes = new HashMap<>();
        this.configurationRules = configurationRules;
    }
    

    double winPercentage(double start, double end, double roundSize, double totalRounds){
        //TODO: Test
        var difference = (end - start) / roundSize;
        var evenAmount = (totalRounds - Math.abs(difference)) / 2;
        var wins = evenAmount;
        if (difference > 0){
            wins += difference;
        }
        return wins/ totalRounds;
    }

    void playRounds(long numberRounds){
        for (int i = 0; i < numberRounds; i++){
            playRound();
        }
    }

    void playRound(){
        initializeTable();
        var playOutHand = checkForBlackjack();
        if (playOutHand){
            var dealerShouldTakeAction = playersTakeAction();
            if (dealerShouldTakeAction){
                dealer.playHand(deck, -1);
            }
            determineOutcome(dealer.initialHand());
        }
        deck.replaceIfNecessary();
    }


    private boolean playersTakeAction() {
        var dealerShouldTakeAction = false;
        for (var player: players){
            player.playHand(deck, dealer.showingCard());
            dealerShouldTakeAction |= !player.playableHands().isEmpty();
        }
        return dealerShouldTakeAction;
    }

    private boolean checkForBlackjack(){
        if (dealer.showingCard() == ACE.value){
            for (var player: players){
                var playerChoseInsurance = player.chooseTakeInsurance();
                var dealerHasBlackjack = dealer.initialHand().isBlackJack();
                var insuranceAmount = player.initialHand().betSize()/ 2;
                if (playerChoseInsurance){
                    if (dealerHasBlackjack){
                        player.subtractFromPayroll(insuranceAmount);
                        return false;
                    } else{
                        player.subtractFromPayroll(insuranceAmount);
                    }
                }
            }
        }
        var playOutHand = false;
        for (var player: players){
            var status = OutcomeComparison.bjComparison(dealer.initialHand(), player.initialHand());
            Optional<Outcome> outcomeMaybe = status.toOutcome();
            if (outcomeMaybe.isPresent()){
                if (status == BlackjackComparisonStatus.PLAYER_BLACKJACK){
                    player.addToPayroll((long) (player.initialHand().betSize() * configurationRules.blackjackPayout()));
                }
                if (status == BlackjackComparisonStatus.DEALER_BLACKJACK){
                    player.subtractFromPayroll(player.initialHand().betSize());
                }
                outcomes.put(outcomeMaybe.get(), outcomes.getOrDefault(outcomeMaybe.get(), 0L) + 1);
            } else{
                playOutHand = true;
            }
        }
        return playOutHand;
    }

    private void initializeTable() {
        List<HandPlayer> handPlayers = new ArrayList<>(players);
        handPlayers.add(dealer);
        for (var player: handPlayers){
            var hand = Hand.firstCardToHand(player.getBetAmount(), deck.pullCard());
            player.replaceHand(hand);
        }
        for (var player: handPlayers){
            player.initialHand().addSecondHardToHand(deck.pullCard());
        }
    }

    private void determineOutcome(Hand dealerHand) {
        for (var player: players){
            for (var hand: player.bustedHands){
                outcomes.put(Outcome.DEALER_WIN, outcomes.getOrDefault(Outcome.DEALER_WIN, 0L) + 1);
                player.subtractFromPayroll(hand.betSize());
            }
            for (var hand: player.surrenderedHands){
                outcomes.put(Outcome.DEALER_WIN, outcomes.getOrDefault(Outcome.DEALER_WIN, 0L) + 1);
                player.subtractFromPayroll(hand.betSize() / 2);
            }
            for (var hand: player.comparableHands()){
                Outcome compare = OutcomeComparison.noBjCompare(dealerHand, hand);
                switch (compare) {
                    case DEALER_WIN -> player.subtractFromPayroll(hand.betSize());
                    case PLAYER_WIN -> player.addToPayroll(hand.betSize());
                    case PUSH -> {}
                    case PLAYER_BLACKJACK -> throw new IllegalStateException("Should not be possible");
                }
                outcomes.put(compare, outcomes.getOrDefault(compare, 0L) + 1);
            }
        }
    } 
}
