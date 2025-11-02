package lotto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Lottos {
    private final List<Lotto> lottos = new ArrayList<>();
    private HashMap<Result, Integer> results = new HashMap<>();

    Lottos(int amount, NumberGenerator numberGenerator) {
        for (int i = 0; i < amount; i++) {
            lottos.add(makeLotto(numberGenerator));
        }
        clearResults();
    }

    public List<List<Integer>> lottos() {
        List<List<Integer>> valuesOfLottos = new ArrayList<>();
        for(Lotto lotto : lottos) {
            valuesOfLottos.add(lotto.numbers());
        }
        return valuesOfLottos;
    }

    public int amount() {
        return this.lottos.size();
    }

    public long prize(WinningNumber winningNumber) {
        updateResults(winningNumber);
        long prize = 0;
        for (Result rank : Result.values()) {
            prize += (rank.prize() * results.get(rank));
        }
        return prize;
    }

    public Map<Result, Integer> results(WinningNumber winningNumber) {
        updateResults(winningNumber);
        return Map.copyOf(this.results);
    }

    private void updateResults(WinningNumber winningNumber) {
        clearResults();
        for (Lotto lotto : lottos) {
            Result rank = winningNumber.checkMatch(lotto);
            addCount(rank);
        }
    }

    private void addCount(Result rank) {
        results.put(rank, results.get(rank) + 1);
    }

    private void clearResults() {
        for (Result rank : Result.values()) {
            results.put(rank, 0);
        }
    }

    private Lotto makeLotto(NumberGenerator numberGenerator) {
        return (new Lotto(numberGenerator.generateNumbers()));
    }
}
