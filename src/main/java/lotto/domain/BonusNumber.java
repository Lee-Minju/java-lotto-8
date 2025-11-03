package lotto.domain;

public class BonusNumber {
    private final int number;

    public BonusNumber(String numberInput, WinningNumber winningNumber) {
        validate(numberInput, winningNumber);
        this.number = Integer.parseInt(numberInput.trim());
    }

    public int number() {
        return this.number;
    }

    private void validate(String bonusInput, WinningNumber winningNumber) {
        try {
            int converted = Integer.parseInt(bonusInput.trim());
            validateRange(converted);
            validateDistinct(converted, winningNumber);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1~45의 숫자여야 합니다.");
        }
    }

    private void validateRange(int bonusInput) {
        if (bonusInput < 1 || bonusInput > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1~45의 숫자여야 합니다.");
        }
    }

    private void validateDistinct(int bonusInput, WinningNumber winningNumber) {
        if (winningNumber.contains(bonusInput)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복 될 수 없습니다.");
        }
    }
}
