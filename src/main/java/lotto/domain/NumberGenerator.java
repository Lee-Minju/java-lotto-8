package lotto.domain;

import java.util.List;

public interface NumberGenerator {
    int generateNumber();

    List<Integer> generateNumbers();
}
