package lotto;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class WinningNumberTest {
    static Stream<Arguments> argumentForCheckMatch() {
        return Stream.of(
                Arguments.arguments(new Lotto(List.of(1, 2, 3, 4, 5, 6)), new WinningNumber("1,2,3,4,5,6", "7"),
                        Result.FIRST),
                Arguments.arguments(new Lotto(List.of(1, 2, 3, 4, 5, 7)), new WinningNumber("1,2,3,4,5,6", "7"),
                        Result.FIRST),
                Arguments.arguments(new Lotto(List.of(1, 2, 3, 4, 5, 16)), new WinningNumber("1,2,3,4,5,6", "7"),
                        Result.FIRST),
                Arguments.arguments(new Lotto(List.of(1, 2, 3, 4, 15, 16)), new WinningNumber("1,2,3,4,5,6", "7"),
                        Result.FIRST),
                Arguments.arguments(new Lotto(List.of(1, 2, 3, 14, 15, 16)), new WinningNumber("1,2,3,4,5,6", "7"),
                        Result.FIRST),
                Arguments.arguments(new Lotto(List.of(1, 2, 13, 14, 15, 16)), new WinningNumber("1,2,3,4,5,6", "7"),
                        Result.FIRST),
                Arguments.arguments(new Lotto(List.of(1, 12, 13, 14, 15, 16)), new WinningNumber("1,2,3,4,5,6", "7"),
                        Result.FIRST),
                Arguments.arguments(new Lotto(List.of(11, 12, 13, 14, 15, 16)), new WinningNumber("1,2,3,4,5,6", "7"),
                        Result.FIRST)
        );
    }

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
        String testBonus = "7";
        assertThatThrownBy(() -> new WinningNumber(input, testBonus))
                .isInstanceOf(IllegalArgumentException.class)
                .message().isEqualTo("[ERROR] 당첨 번호는 1~45의 숫자여야 합니다.");
    }

    @DisplayName("당첨 번호 입력에 int 범위를 넘어서는 숫자가 있다면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"1,2,3,4,5,2147483648", "1,2,3,4,5,-2147483649"})
    void 당첨_번호_int범위초과_테스트(String input) {
        String testBonus = "7";
        assertThatThrownBy(() -> new WinningNumber(input, testBonus))
                .isInstanceOf(IllegalArgumentException.class)
                .message().isEqualTo("[ERROR] 당첨 번호는 1~45의 숫자여야 합니다.");
    }

    @DisplayName("보너스 번호 입력에 문자가 포함되면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"a", "", " ", "\n", "\t", "15k", "10.5"})
    void 숫자가아닌_보너스(String input) {
        String testWinning = "1,2,3,4,5,6";
        assertThatThrownBy(() -> new WinningNumber(testWinning, input))
                .isInstanceOf(IllegalArgumentException.class)
                .message().isEqualTo("[ERROR] 보너스 번호는 1~45의 숫자여야 합니다.");
    }

    @DisplayName("보너스 번호 입력이 1~45 범위 밖이라면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"-1", "46", "2147483648"})
    void 보너스_번호_범위초과_테스트(String input) {
        String testWinning = "1,2,3,4,5,6";
        assertThatThrownBy(() -> new WinningNumber(testWinning, input))
                .isInstanceOf(IllegalArgumentException.class)
                .message().isEqualTo("[ERROR] 보너스 번호는 1~45의 숫자여야 합니다.");
    }

    @DisplayName("당첨 번호와 보너스 번호가 중복된다면 예외가 발생한다.")
    @Test
    void 보너스_번호_중복_테스트() {
        String testWinning = "1,2,3,4,5,6";
        String testBonus = "1";
        assertThatThrownBy(() -> new WinningNumber(testWinning, testBonus))
                .isInstanceOf(IllegalArgumentException.class)
                .message().isEqualTo("[ERROR] 보너스 번호는 당첨 번호와 중복 될 수 없습니다.");
    }

    @DisplayName("로또에 따라 당첨 결과(등수)를 반환한다.")
    @ParameterizedTest
    @MethodSource("argumentForCheckMatch")
    void 로또에_따라_당첨_등수_반환_테스트(Lotto lotto, WinningNumber winningNumber, Result expected) {
        Result actual = winningNumber.checkMatch(lotto);

        assertThat(actual).isEqualTo(expected);
    }
}
