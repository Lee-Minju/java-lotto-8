package lotto;

import java.util.HashMap;
import java.util.List;
import java.util.Stack;
import lotto.domain.NumberGenerator;
import lotto.domain.Result;

public class TestNumberGenerator implements NumberGenerator {
    private Stack<Result> numberSets = new Stack<>();
    private final HashMap<Result, List<Integer>> numberTable = new HashMap<>() {{
        put(Result.FIRST, List.of(1, 2, 3, 4, 5, 6));
        put(Result.SECOND, List.of(1, 2, 3, 4, 5, 7));
        put(Result.THIRD, List.of(1, 2, 3, 4, 5, 16));
        put(Result.FOURTH, List.of(1, 2, 3, 4, 15, 16));
        put(Result.FIFTH, List.of(1, 2, 3, 14, 15, 16));
        put(Result.NONE, List.of(1, 2, 13, 14, 15, 16));
    }};


    @Override
    public int generateNumber() {
        return 0;
    }

    @Override
    public List<Integer> generateNumbers() {
        return numberTable.get(numberSets.pop());
    }

    public void prepareNext(Result next) {
        numberSets.push(next);
    }

    public void prepareNextInOrder(List<Result> order) {
        for (int i = order.size() - 1; i >= 0; i--) {
            numberSets.push(order.get(i));
        }
    }
}
