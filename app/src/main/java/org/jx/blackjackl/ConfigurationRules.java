package org.jx.blackjackl;

public record ConfigurationRules(double blackjackPayout, boolean dealerHitsSoftSeventeen) {

    public static ConfigurationRules defaultRules() {
        return new ConfigurationRules(1.5, false);
    }
}