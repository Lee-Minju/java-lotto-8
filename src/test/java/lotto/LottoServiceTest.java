package lotto;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import lotto.domain.BonusNumber;
import lotto.domain.Lottos;
import lotto.domain.Purchase;
import lotto.domain.Result;
import lotto.domain.WinningNumber;
import lotto.dto.LottoResultDto;
import lotto.service.LottoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class LottoServiceTest {
    private LottoService testService;
    private LottoResultDto testResult;
    Purchase testPurchase;

    @BeforeEach
    void setUp() {
        WinningNumber testWinningNumber = new WinningNumber("1,2,3,4,5,6");
        BonusNumber testBonusNumber = new BonusNumber("7", testWinningNumber);
        testPurchase = new Purchase("3000");
        TestNumberGenerator testGenerator = new TestNumberGenerator();
        testGenerator.prepareNextInOrder(List.of(Result.FIRST, Result.SECOND, Result.FOURTH));
        Lottos testLottos = new Lottos(testPurchase.numberOfPieces(), testGenerator);

        testService = new LottoService(testGenerator);
        testResult = testService.calculateResults(testLottos, testWinningNumber, testBonusNumber, testPurchase);
    }

    @DisplayName("로또 결과에 알맞는 상금을 오류없이 계산한다.")
    @Test
    void 상금_계산_테스트() {
        Long expected = Result.FIRST.prize() + Result.SECOND.prize() + Result.FOURTH.prize();
        Long actual = testResult.prize();

        assertThat(actual).isEqualTo(expected);
    }

    @DisplayName("당첨 번호에 따른 로또 결과를 계산한다.")
    @ParameterizedTest
    @CsvSource(value = {"FIRST:1", "SECOND:1", "THIRD:0", "FOURTH:1", "FIFTH:0", "NONE:0"}, delimiter = ':')
    void 당첨_결과_테스트(Result rank, int count) {
        Map<Result, Integer> testResults = testResult.matchResults();

        assertThat(testResults.get(rank)).isEqualTo(count);
    }

    @DisplayName("총 상금을 구매한 금액과 비교해서 수익률을 계산한다.")
    @Test
    void 수익률_계산_테스트() {
        double expected =
                (Result.FIRST.prize() + Result.SECOND.prize() + Result.FOURTH.prize()) / (double) testPurchase.money();
        double actual = testResult.yield();
        assertThat(actual).isEqualTo(Math.round(expected * 1000) / 10.0);
    }
}
