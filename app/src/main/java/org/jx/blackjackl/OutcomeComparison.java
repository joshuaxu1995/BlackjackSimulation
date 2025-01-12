package org.jx.blackjackl;

public class OutcomeComparison{

    public static Outcome noBjCompare(Hand dealerHand, Hand playerHand){
        if (dealerHand.busted()){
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

    public static BlackjackComparisonStatus bjComparison(Hand dealerHand, Hand playerHand){
        if (playerHand.isBlackJack() || dealerHand.isBlackJack()){
            if (playerHand.isBlackJack() && dealerHand.isBlackJack()){
                return BlackjackComparisonStatus.BOTH_BLACKJACK;
            } else if (playerHand.isBlackJack()){
                return BlackjackComparisonStatus.PLAYER_BLACKJACK;
            } else{
                return BlackjackComparisonStatus.DEALER_BLACKJACK;
            }
        }
        return BlackjackComparisonStatus.NO_BLACKJACK;
    }
    
}
