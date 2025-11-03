package lotto;

import java.util.EnumMap;
import java.util.Map;

public class LottoService {
    public LottoResultDto calculateResults(Lottos lottos, WinningNumber winningNumber,
                                           BonusNumber bonusNumber, Purchase purchase) {
        Map<Result, Integer> matchResults = calculateMatch(winningNumber, bonusNumber, lottos);
        long prize = calculatePrize(matchResults);
        double yield = calculateYield(prize, purchase.money());
        return new LottoResultDto(matchResults, prize, yield);
    }

    private double calculateYield(long prize, int money) {
        double rate = prize / (double) money;
        return (Math.round(rate * 1000)) / 10.0;
    }

    private long calculatePrize(Map<Result, Integer> results) {
        long prize = 0;
        for (Result rank : Result.values()) {
            prize += (rank.prize() * results.get(rank));
        }
        return prize;
    }

    private Map<Result, Integer> calculateMatch(WinningNumber winningNumber, BonusNumber bonusNumber, Lottos lottos) {
        Map<Result, Integer> matchResults = new EnumMap<>(Result.class);
        for (Result rank : Result.values()) {
            matchResults.put(rank, 0);
        }
        for (Lotto lotto : lottos.lottos()) {
            int count = winningNumber.countMatches(lotto);
            boolean isMatch = lotto.contains(bonusNumber.number());
            Result rank = Result.valueOf(count, isMatch);
            matchResults.put(rank, matchResults.get(rank) + 1);
        }
        return matchResults;
    }
}
