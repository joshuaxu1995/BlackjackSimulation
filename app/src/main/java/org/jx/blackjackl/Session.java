package org.jx.blackjackl;

import java.lang.module.Configuration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.jx.blackjackl.Rank.ACE;

public class Session {

    private final DeckRevealer deck;
    private final List<Player> players;
    private final Dealer dealer;
    Map<String, Map<Outcome, Long>> outcomes;
    private final ConfigurationRules configurationRules;

    public Session(List<Player> players, ConfigurationRules configurationRules, DeckRevealer deck){
        this.deck = deck;
        this.players = players;
        this.dealer = new Dealer(configurationRules.dealerHitsSoftSeventeen());
        this.outcomes = new HashMap<>();
        this.configurationRules = configurationRules;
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
                else if (status == BlackjackComparisonStatus.DEALER_BLACKJACK){
                    player.subtractFromPayroll(player.initialHand().betSize());
                }
                incrementOutcome(outcomeMaybe.get(), player.name());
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
                incrementOutcome(Outcome.DEALER_WIN_PLAYER_BUST, player.name());
                player.subtractFromPayroll(hand.betSize());
            }
            for (var hand: player.surrenderedHands){
                incrementOutcome(Outcome.DEALER_PARTIAL_WIN_SURRENDER, player.name());
                player.subtractFromPayroll(hand.betSize() / 2);
            }
            for (var hand: player.comparableHands()){
                Outcome compare = OutcomeComparison.noBjCompare(dealerHand, hand);
                switch (compare) {
                    case DEALER_WIN_FACEOFF -> player.subtractFromPayroll(hand.betSize());
                    case PLAYER_WIN_FACEOFF -> player.addToPayroll(hand.betSize());
                    case PUSH -> {}
                    case PLAYER_WIN_DEALER_BUST -> player.addToPayroll(hand.betSize());
                    default -> throw new IllegalStateException("cannot get here with value: " + compare);
                }
                incrementOutcome(compare, player.name());
            }
        }
    }


    private void incrementOutcome(Outcome compare, String playerName) {
        outcomes.putIfAbsent(playerName, new HashMap<>());
        var playerOutcomeMap = outcomes.get(playerName);
        playerOutcomeMap.put(compare, playerOutcomeMap.getOrDefault(compare, 0L) + 1);
    }
}
