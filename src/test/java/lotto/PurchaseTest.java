package lotto;

import org.junit.jupiter.api.DisplayName;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class PurchaseTest {
    private static final String intMaxOver = "2147483648";
    private static final String intMinOver = "-2147483649";

    @DisplayName("문자 또는 공백이 포함된 구입금액의 입력이 있다면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"a", "", " ", "\n", "\t", "1000k", "1,000", "1000.5"})
    void 숫자가아닌_구입금액__테스트(String purchaseInput) {
        assertThatThrownBy(() -> new Purchase(purchaseInput))
                .isInstanceOf(IllegalArgumentException.class)
                .message().isEqualTo("[ERROR] 구입할 금액은 1,000원 단위의 숫자여야 합니다.");
    }

    @DisplayName("int 단위를 넘어서는 구입 금액 입력에 예외가 발생한다.")
    @ParameterizedTest
    @CsvSource(value = {intMaxOver + ":[ERROR] 구입할 금액은 2,147,483,647원 이하의 1,000원 단위의 양의 정수여야 합니다.",
            intMinOver + ":[ERROR] 구입할 금액은 1,000원 단위의 양의 정수여야 합니다."}, delimiter = ':')
    void 정수최대범위초과_테스트(String purchaseInput, String expected) {
        assertThatThrownBy(() -> new Purchase(purchaseInput))
                .isInstanceOf(IllegalArgumentException.class)
                .message().isEqualTo(expected);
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

    @DisplayName("구입한 금액에 따라 1,000원에 한장 단위로 로또 장수를 반환한다.")
    @Test
    void 로또_발매횟수_반환_테스트() {
        Purchase testPurchase = new Purchase("5000");

        assertThat(testPurchase.numberOfPieces()).isEqualTo(5);
    }

    @DisplayName("총 상금을 구매한 금액과 비교해서 수익률을 계산한다.")
    @ParameterizedTest
    @CsvSource(value = {"100000:100.00", "50000:50.00", "11256:11.26"}, delimiter = ':')
    void 수익률_계산_테스트(long prize, double expected) {
        Purchase testPurchase = new Purchase("100000");
        double actual = testPurchase.yield(prize);

        assertThat(actual).isEqualTo(expected);
    }
}
