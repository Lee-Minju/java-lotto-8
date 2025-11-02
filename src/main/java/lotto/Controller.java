package lotto;

import java.util.Map;

public class Controller {
    private final  InputView inputView;
    private final OutputView outputView;
    private final  NumberGenerator numberGenerator;

    Controller(InputView inputView, OutputView outputView, NumberGenerator numberGenerator) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.numberGenerator = numberGenerator;
    }

    public void run() {
        Purchase purchase = new Purchase(inputView.askBudget());
        Lottos lottos = new Lottos(purchase.numberOfPieces(), numberGenerator);
        outputView.showLottos(lottos.lottos());
        WinningNumber winningNumber = new WinningNumber(inputView.askWinningNumber(), inputView.askBonus());
        long prize = lottos.prize(winningNumber);
        Map<Result, Integer> matchingResult = lottos.results(winningNumber);
        double yield = purchase.yield(prize);
        outputView.showResults(matchingResult, yield);
    }
}
