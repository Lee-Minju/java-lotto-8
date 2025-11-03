package lotto.domain;

public enum Result {
    FIRST(6, false, 2000000000L),
    SECOND(5, true, 30000000L),
    THIRD(5, false, 1500000L),
    FOURTH(4, false, 50000L),
    FIFTH(3, false, 5000L),
    NONE(0, false, 0L);

    private final int matchCount;
    private final boolean bonusMatch;
    private final long prize;


    Result(int matchCount, boolean bonusMatch, long prize) {
        this.matchCount = matchCount;
        this.bonusMatch = bonusMatch;
        this.prize = prize;
    }

    public static Result valueOf(int matchCount, boolean bonusMatch) {
        if (matchCount == SECOND.matchCount && bonusMatch) {
            return SECOND;
        }
        if (matchCount == THIRD.matchCount) {
            return THIRD;
        }
        for (Result rank : values()) {
            if (rank.matchCount == matchCount) {
                return rank;
            }
        }
        return NONE;
    }

    public long prize() {
        return Long.valueOf(this.prize);
    }

    public int matchCount() {
        return Integer.valueOf(this.matchCount);
    }
}
