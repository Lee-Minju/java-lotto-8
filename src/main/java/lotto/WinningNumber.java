package lotto;

import java.util.ArrayList;
import java.util.List;

public class WinningNumber {
    private final Lotto winningLotto;
    private final int bonus;

    WinningNumber(String winningInput, String bonusInput) {
        String[] split = winningInput.split(",");
        validateWinning(split);
        this.winningLotto = new Lotto(parse(split));
        validateBonus(bonusInput);
        this.bonus = Integer.parseInt(bonusInput);
    }

    public Result checkMatch(Lotto lotto) {
        int matchCount = 0;
        for(int number : winningLotto.numbers()) {
            if(lotto.contains(number)) {
                matchCount++;
            }
        }
        return (Result.valueOf(matchCount, lotto.contains(bonus)));
    }

    private void validateWinning(String[] winningInput) {
        try {
            for (String number : winningInput) {
                Integer.parseInt(number);
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 1~45의 숫자여야 합니다.");
        }
    }

    private List<Integer> parse(String[] winningInput) {
        List<Integer> winningLottoInput = new ArrayList<>();
        for (String number : winningInput) {
            int converted = Integer.parseInt(number);
            winningLottoInput.add(converted);
        }
        return winningLottoInput;
    }

    private void validateBonus(String bonusInput) {
        try {
            int converted = Integer.parseInt(bonusInput);
            validateRange(converted);
            validateDistinct(converted);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1~45의 숫자여야 합니다.");
        }
    }

    private void validateRange(int bonusInput) {
        if (bonusInput < 1 || bonusInput > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1~45의 숫자여야 합니다.");
        }
    }

    private void validateDistinct(int bonusInput) {
        if (this.winningLotto.contains(bonusInput)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복 될 수 없습니다.");
        }
    }
}
