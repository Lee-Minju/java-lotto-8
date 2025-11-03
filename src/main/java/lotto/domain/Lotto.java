package lotto.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    public boolean contains(int number) {
        return this.numbers.contains(number);
    }

    public List<Integer> numbers() {
        List<Integer> copy = new ArrayList<>(this.numbers);
        Collections.sort(copy);
        return copy;
    }

    private void validate(List<Integer> numbers) {
        validateSize(numbers.size());
        validateDistinct(numbers);
        validateRange(numbers);
    }

    private void validateSize(int size) {
        if (size != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    private void validateDistinct(List<Integer> numbers) {
        Set<Integer> shorterSizeWhenDuplicate = new HashSet<>();
        shorterSizeWhenDuplicate.addAll(numbers);
        if (shorterSizeWhenDuplicate.size() < numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복 될 수 없습니다.");
        }
    }

    private void validateRange(List<Integer> numbers) {
        for (int number : numbers) {
            isOutOfRange(number);
        }
    }

    private void isOutOfRange(int number) {
        if (number < 1 || number > 45) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1~45 사이의 숫자여야 합니다.");
        }
    }
}
