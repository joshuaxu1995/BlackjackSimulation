package org.jx.blackjackl;

public enum Rank{
    ACE(11),
    TWO(2),
    THREE(3),
    FOUR(4),
    FIVE(5),
    SIX(6),
    SEVEN(7),
    EIGHT(8),
    NINE(9),
    TEN(10),
    JACK(10),
    QUEEN(10),
    KING(10);

    public int value;

    Rank(int value){
        this.value = value;
    }

    public static Rank fromInt(int value){
        if (value == 10){
            throw new IllegalArgumentException("Invalid rank value: " + value);
        }
        for (Rank rank: Rank.values()){
            if (rank.value == value){
                return rank;
            }
        }
        throw new IllegalArgumentException("Invalid rank value: " + value);
    }
}
