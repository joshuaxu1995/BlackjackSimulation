package org.jx.blackjackl;

public record ConfigurationRules(double blackjackPayout, boolean dealerHitsSoftSeventeen, double deckPenetration,
int numberDecks, boolean canSurrender) {

    public static ConfigurationRules defaultRules() {
        return new ConfigurationRules(1.5, false, 0.67, 6, false);
    }
}
