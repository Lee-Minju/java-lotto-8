package lotto.view;

import java.text.NumberFormat;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;
import lotto.domain.Result;
import lotto.dto.LottoResultDto;
import lotto.dto.LottosDto;

public class OutputView {
    private final NumberFormat nf = NumberFormat.getInstance();

    public void showError(String errorMessage) {
        System.out.println(errorMessage);
    }

    public void showLottos(LottosDto lottosDto) {
        System.out.println("\n" + lottosDto.amount() + "개를 구매했습니다.");
        for (List<Integer> numbers : lottosDto.lottos()) {
            System.out.println(makeListFormat(numbers));
        }
    }

    private String makeListFormat(List<Integer> numbers) {
        StringJoiner sj = new StringJoiner(", ");
        for (int number : numbers) {
            sj.add(String.valueOf(number));
        }
        return ("[" + sj + "]");
    }

    public void showResults(LottoResultDto resultDto) {
        Map<Result, Integer> matchingResult = resultDto.matchResults();
        System.out.println("\n당첨 통계\n---");
        for (int i = matchingResult.size() - 1; i >= 0; i--) {
            Result rank = Result.values()[i];
            if (rank.equals(Result.NONE)) {
                continue;
            }
            System.out.println(makeResultFormat(rank, matchingResult.get(rank)));
        }
        System.out.println("총 수익률은 " + resultDto.yield() + "%입니다.");
    }

    private String makeResultFormat(Result rank, int count) {
        String format = "";
        if (rank.equals(Result.SECOND)) {
            format = rank.matchCount() + "개 일치, 보너스 볼 일치 (" + nf.format(rank.prize()) + "원) - " + count + "개";
            return format;
        }
        format = rank.matchCount() + "개 일치 (" + nf.format(rank.prize()) + "원) - " + count + "개";
        return format;
    }
}
