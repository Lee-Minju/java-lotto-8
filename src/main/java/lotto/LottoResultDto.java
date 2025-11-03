package lotto;

import java.util.Map;

public class LottoResultDto {
    private final Map<Result, Integer> matchResults;
    private final long totalPrize;
    private final double yield;

    LottoResultDto (Map<Result, Integer> matchResults, long totalPrize, double yield) {
        this.matchResults = matchResults;
        this.totalPrize = totalPrize;
        this.yield = yield;
    }

    public Map<Result, Integer> matchResults() {
        return matchResults;
    }

    public double yield() {
        return yield;
    }

    public long prize() {
        return totalPrize;
    }
}
