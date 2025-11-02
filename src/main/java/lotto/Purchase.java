package lotto;

public class Purchase {
    private static final int INT_MAX_VALUE = Integer.MAX_VALUE;
    private static final int LOTTO_UNIT = 1000;

    private final int money;

    Purchase(String purchaseInput) {
        validate(purchaseInput);
        this.money = convertInt(purchaseInput);
    }

    public int numberOfPieces() {
        return (this.money / LOTTO_UNIT);
    }

    public double yield(long prize) {
        double rate = prize / (double)money;
        return (Math.round(rate * 10000)) / 100.00;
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
        if(purchaseAmount < 1) {
            throw new IllegalArgumentException("[ERROR] 구입할 금액은 1,000원 단위의 양의 정수여야 합니다.");
        }
        if(purchaseAmount > INT_MAX_VALUE) {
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
