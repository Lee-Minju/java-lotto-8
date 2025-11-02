package lotto;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottosTest {
    private final WinningNumber testWinningNumber = new WinningNumber("1,2,3,4,5,6", "7");
    private final NumberGenerator testNumberGenerator = new TestNumberGenerator();

    @DisplayName("발행해야 하는 장수에 맞춰서 로또를 발행한다.")
    @Test
    void 로또묶음_로또_발행_테스트() {
        Lottos testLottos = new Lottos(5, testNumberGenerator);

        assertThat(testLottos.amount()).isEqualTo(5);
    }
}
