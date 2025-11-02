package lotto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

public class LottosTest {
    private static final WinningNumber testWinningNumber = new WinningNumber("1,2,3,4,5,6", "7");
    private TestNumberGenerator testNumberGenerator;
    private Lottos testLottos;

    @BeforeEach
    void setUp() {
        testNumberGenerator = new TestNumberGenerator();
        testNumberGenerator.prepareNextInOrder(List.of(Result.FIRST, Result.SECOND, Result.FOURTH));
        testLottos = new Lottos(3, testNumberGenerator);
    }

    @DisplayName("발행해야 하는 장수에 맞춰서 로또를 발행한다.")
    @Test
    void 로또묶음_로또_발행_테스트() {
        assertThat(testLottos.amount()).isEqualTo(3);
    }

    @DisplayName("로또 결과에 알맞는 상금을 오류없이 계산한다.")
    @Test
    void 상금_계산_테스트() {
        Long expected = Result.FIRST.prize() + Result.SECOND.prize() + Result.FOURTH.prize();
        Long actual = testLottos.prize(testWinningNumber);

        assertThat(actual).isEqualTo(expected);
    }

    @DisplayName("당첨 번호에 따른 로또 결과를 계산한다.")
    @ParameterizedTest
    @CsvSource(value = {"FIRST:1", "SECOND:1", "THIRD:0", "FOURTH:1", "FIFTH:0", "NONE:0"}, delimiter = ':')
    void 당첨_결과_테스트(Result rank, int count) {
        Map<Result, Integer> testResults = testLottos.results(testWinningNumber);

        assertThat(testResults.get(rank)).isEqualTo(count);
    }
}
