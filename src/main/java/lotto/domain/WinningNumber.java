package lotto.domain;

import java.util.ArrayList;
import java.util.List;

public class WinningNumber {
    private final Lotto winningLotto;

    public WinningNumber(String winningInput) {
        try {
            String[] split = winningInput.split(",");
            validateWinning(split);
            this.winningLotto = new Lotto(parse(split));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(e.getMessage().replaceAll("로또", "당첨"));
        }
    }

    public boolean contains(int number) {
        return this.winningLotto.contains(number);
    }


    public int countMatches(Lotto lotto) {
        int matchCount = 0;
        for (int number : winningLotto.numbers()) {
            if (lotto.contains(number)) {
                matchCount++;
            }
        }
        return matchCount;
    }

    private void validateWinning(String[] winningInput) {
        try {
            for (String number : winningInput) {
                Integer.parseInt(number.trim());
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 1~45의 숫자여야 합니다.");
        }
    }

    private List<Integer> parse(String[] winningInput) {
        List<Integer> winningLottoInput = new ArrayList<>();
        for (String number : winningInput) {
            int converted = Integer.parseInt(number.trim());
            winningLottoInput.add(converted);
        }
        return winningLottoInput;
    }
}
