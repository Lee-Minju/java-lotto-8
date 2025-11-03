package lotto;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class WinningNumberTest {
    @DisplayName("당첨번호 입력에 문자가 포함되면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {
            "1,2,3,4,5, ",
            "1,2,3,4,5,\n",
            "1,2,3,4,5,\t",
            "1,2,3,4,5,a",
            "1,2,3,4,5,5.5"
    })
    void 당첨_번호_문자_입력_테스트(String input) {
        assertThatThrownBy(() -> new WinningNumber(input))
                .isInstanceOf(IllegalArgumentException.class)
                .message().isEqualTo("[ERROR] 당첨 번호는 1~45의 숫자여야 합니다.");
    }

    @DisplayName("당첨 번호 입력에 int 범위를 넘어서는 숫자가 있다면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"1,2,3,4,5,2147483648", "1,2,3,4,5,-2147483649"})
    void 당첨_번호_int범위초과_테스트(String input) {
        assertThatThrownBy(() -> new WinningNumber(input))
                .isInstanceOf(IllegalArgumentException.class)
                .message().isEqualTo("[ERROR] 당첨 번호는 1~45의 숫자여야 합니다.");
    }
}
