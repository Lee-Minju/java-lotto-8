package lotto.dto;

import java.util.Map;
import lotto.domain.Result;

public class LottoResultDto {
    private final Map<Result, Integer> matchResults;
    private final long totalPrize;
    private final double yield;

    public LottoResultDto(Map<Result, Integer> matchResults, long totalPrize, double yield) {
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
