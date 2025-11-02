package lotto;

import java.util.List;

public class TestNumberGenerator implements NumberGenerator {
    @Override
    public int generateNumber() {
        return 0;
    }

    @Override
    public List<Integer> generateNumbers() {
        return List.of(1, 2, 3, 4, 5, 6);
    }
}
