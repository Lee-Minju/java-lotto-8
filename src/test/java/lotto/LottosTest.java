package lotto;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import lotto.domain.Lottos;
import lotto.domain.Result;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottosTest {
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
        assertThat(testLottos.lottos().size()).isEqualTo(3);
    }
}
