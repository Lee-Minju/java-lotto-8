package lotto;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.domain.BonusNumber;
import lotto.domain.WinningNumber;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class BonusNumberTest {
    private WinningNumber testWinningNumber;

    @BeforeEach
    void SetUp() {
        testWinningNumber = new WinningNumber("1,2,3,4,5,6");
    }

    @DisplayName("보너스 번호 입력에 문자가 포함되면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"a", "", " ", "\n", "\t", "15k", "10.5"})
    void 숫자가아닌_보너스(String input) {
        assertThatThrownBy(() -> new BonusNumber(input, testWinningNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .message().isEqualTo("[ERROR] 보너스 번호는 1~45의 숫자여야 합니다.");
    }

    @DisplayName("보너스 번호 입력이 1~45 범위 밖이라면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"-1", "46", "2147483648"})
    void 보너스_번호_범위초과_테스트(String input) {
        assertThatThrownBy(() -> new BonusNumber(input, testWinningNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .message().isEqualTo("[ERROR] 보너스 번호는 1~45의 숫자여야 합니다.");
    }

    @DisplayName("당첨 번호와 보너스 번호가 중복된다면 예외가 발생한다.")
    @Test
    void 보너스_번호_중복_테스트() {
        String input = "1";
        assertThatThrownBy(() -> new BonusNumber(input, testWinningNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .message().isEqualTo("[ERROR] 보너스 번호는 당첨 번호와 중복 될 수 없습니다.");
    }
}
