package lotto;

import static org.assertj.core.api.Assertions.assertThat;

import lotto.domain.Result;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class ResultTest {
    @DisplayName("당첨 개수와 보너스 번호 일치 유무에 따라 등수를 반환한다.")
    @ParameterizedTest
    @CsvSource(value = {"6:false:FIRST",
            "5:true:SECOND",
            "5:false:THIRD",
            "4:false:FOURTH",
            "3:false:FIFTH",
            "2:false:NONE",
            "1:false:NONE",
            "0:false:NONE",
    }, delimiter = ':')
    void 당첨_결과에_맞는_결과_반환_당첨표해당_테스트(int matchCount, boolean bonusMatch, Result expected) {
        Result actual = Result.valueOf(matchCount, bonusMatch);

        assertThat(actual).isEqualTo(expected);
    }

    @ParameterizedTest
    @CsvSource(value = {"6:true:FIRST",
            "4:true:FOURTH",
            "3:true:FIFTH",
            "2:true:NONE",
            "1:true:NONE",
            "0:true:NONE",
    }, delimiter = ':')
    void 당첨_결과_맞는_결과_반환_이외의경우_테스트(int matchCount, boolean bonusMatch, Result expected) {
        Result actual = Result.valueOf(matchCount, bonusMatch);

        assertThat(actual).isEqualTo(expected);
    }

    @DisplayName("당첨 등수에 맞는 상금을 반환한다.")
    @ParameterizedTest
    @CsvSource(value = {"FIRST:2000000000",
            "SECOND:30000000",
            "THIRD:1500000",
            "FOURTH:50000",
            "FIFTH:5000",
            "NONE:0",
    }, delimiter = ':')
    void 당첨_결과에_맞는_상금_반환_테스트(Result rank, long expected) {
        long actual = rank.prize();

        assertThat(actual).isEqualTo(expected);
    }
}
