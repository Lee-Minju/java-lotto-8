package lotto;

import java.text.NumberFormat;
import java.util.List;
import java.util.Map;

public class OutputView {
    private final NumberFormat nf = NumberFormat.getInstance();

    public void showError(String errorMessage) {
        System.out.println(errorMessage);
    }

    public void showLottos(List<List<Integer>> lottos) {
        System.out.println("\n" + lottos.size() + "개를 구매했습니다.");
        for (List<Integer> numbers : lottos) {
            System.out.println(makeListFormat(numbers));
        }
    }

    private String makeListFormat(List<Integer> numbers) {
        StringBuilder sb = new StringBuilder();
        for (int number : numbers) {
            sb.append(number);
        }
        String format = String.join(sb.toString(), ", ");
        return ("[" + format + "]");
    }

    public void showResults(Map<Result, Integer> matchingResult, double yield) {
        System.out.println("\n당첨 통계\n---");
        for (int i = matchingResult.size(); i >= 0; i--) {
            Result rank = Result.values()[i];
            if (rank.equals(Result.NONE)) {
                continue;
            }
            System.out.println(makeResultFormat(rank, matchingResult.get(rank)));
        }
        System.out.println("총 수익률은 " + yield + "%입니다.");
    }

    private String makeResultFormat(Result rank, int count) {
        String format = "";
        if(rank.equals(Result.SECOND)) {
            format = rank.matchCount() + "개 일치, 보너스 볼 일치 (" + nf.format(rank.prize()) + ") - " + count + "개";
            return format;
        }
        format = rank.matchCount() + "개 일치 (" + nf.format(rank.prize()) + ") - " + count + "개";
        return format;
    }
}
