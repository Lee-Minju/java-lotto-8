package lotto.domain;

import static camp.nextstep.edu.missionutils.Randoms.pickNumberInRange;
import static camp.nextstep.edu.missionutils.Randoms.pickUniqueNumbersInRange;

import java.util.List;

public class RandomGenerator implements NumberGenerator {
    private static final int LOTTO_MIN_VALUE = 1;
    private static final int LOTTO_MAX_VALUE = 45;
    private static final int LOTTO_SIZE = 6;

    @Override
    public int generateNumber() {
        return pickNumberInRange(LOTTO_MIN_VALUE, LOTTO_MAX_VALUE);
    }

    @Override
    public List<Integer> generateNumbers() {
        return pickUniqueNumbersInRange(LOTTO_MIN_VALUE, LOTTO_MAX_VALUE, LOTTO_SIZE);
    }
}
