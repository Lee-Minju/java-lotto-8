package lotto;

import javax.swing.plaf.nimbus.NimbusLookAndFeel;

public class Purchase {
    private final int money;

    Purchase(String purchaseInput) {
        validate(purchaseInput);
        this.money = convert(purchaseInput);
    }

    private void validate(String purchaseInput) {
        validateNumber(purchaseInput);
        int purchaseAmount = convert(purchaseInput);
        validatePositive(purchaseAmount);
        validateFormat(purchaseAmount);
    }

    private void validateNumber(String purchaseInput) {
        try {
            Integer.parseInt(purchaseInput);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 구입할 금액은 1,000원 단위의 숫자여야 합니다.");
        }

    }

    private void validatePositive(int purchaseAmount) {
        if(purchaseAmount < 1) {
            throw new IllegalArgumentException("[ERROR] 구입할 금액은 1,000원 단위의 양의 정수여야 합니다.");
        }
    }

    private void validateFormat(int purchaseAmount) {
        if((purchaseAmount % 1000) != 0) {
            throw new IllegalArgumentException("[ERROR] 구입할 금액은 1,000원 단위여야 합니다.");
        }
    }

    private int convert(String purchaseInput) {
        return Integer.parseInt(purchaseInput);
    }
}
