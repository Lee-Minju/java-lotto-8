package lotto;

public class Purchase {
    private static final int intMaxValue = Integer.MAX_VALUE;

    private final int money;

    Purchase(String purchaseInput) {
        validate(purchaseInput);
        this.money = convertInt(purchaseInput);
    }

    private void validate(String purchaseInput) {
        validateNumber(purchaseInput);
        long purchaseAmount = convertLong(purchaseInput);
        validateIntRange(purchaseAmount);
        validateFormat(purchaseAmount);
    }

    private void validateNumber(String purchaseInput) {
        try {
            Long.parseLong(purchaseInput);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 구입할 금액은 1,000원 단위의 숫자여야 합니다.");
        }
    }

    private void validateIntRange(long purchaseAmount) {
        if(purchaseAmount < intMaxValue) {
            throw new IllegalArgumentException("[ERROR] 구입할 금액은 2,147,483,647원 이하의 1,000원 단위의 양의 정수여야 합니다.");
        }

        if(purchaseAmount < 1) {
            throw new IllegalArgumentException("[ERROR] 구입할 금액은 1,000원 단위의 양의 정수여야 합니다.");
        }
        if(purchaseAmount > intMaxValue) {
            throw new IllegalArgumentException("[ERROR] 구입할 금액은 2,147,483,647원 이하의 1,000원 단위의 양의 정수여야 합니다.");
        }
    }

    private void validateFormat(long purchaseAmount) {
        if((purchaseAmount % 1000) != 0) {
            throw new IllegalArgumentException("[ERROR] 구입할 금액은 1,000원 단위여야 합니다.");
        }
    }

    private long convertLong(String purchaseInput) {
        return Long.parseLong(purchaseInput);
    }

    private int convertInt(String purchaseInput) {
        return Integer.parseInt(purchaseInput);
    }
}
