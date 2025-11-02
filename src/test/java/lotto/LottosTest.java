package lotto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;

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
}
