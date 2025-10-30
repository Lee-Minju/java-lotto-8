package lotto;

import org.junit.jupiter.api.DisplayName;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class PurchaseTest {
    @DisplayName("수가 아닌 구입금액의 입력이 있다면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"a", "", " ", "\n", "\t", "1000k", "1,000", "1000.5"})
    void 숫자가아닌_구입금액__테스트(String purchaseInput) {
        assertThatThrownBy(() -> new Purchase(purchaseInput))
                .isInstanceOf(IllegalArgumentException.class)
                .message().isEqualTo("[ERROR] 구입할 금액은 1,000원 단위의 숫자여야 합니다.");
    }

    @DisplayName("양의 정수가 아닌 입력에 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"-1", "0"})
    void 양의정수가_아닌_구입금액_테스트(String purchaseInput) {
        assertThatThrownBy(() -> new Purchase(purchaseInput))
                .isInstanceOf(IllegalArgumentException.class)
                .message().isEqualTo("[ERROR] 구입할 금액은 1,000원 단위의 양의 정수여야 합니다.");
    }

    @DisplayName("1,000원 단위가 아닌 입력에 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"1", "1500", "999"})
    void 천원단위_구입금액_테스트(String purchaseInput) {
        assertThatThrownBy(() -> new Purchase(purchaseInput))
                .isInstanceOf(IllegalArgumentException.class)
                .message().isEqualTo("[ERROR] 구입할 금액은 1,000원 단위여야 합니다.");
    }
}
