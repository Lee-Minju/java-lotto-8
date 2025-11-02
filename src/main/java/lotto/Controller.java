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
        Purchase purchase = makePurchase();
        Lottos lottos = new Lottos(purchase.numberOfPieces(), numberGenerator);
        outputView.showLottos(lottos.lottos());
        WinningNumber winningNumber = makeWinningNumber();
        long prize = lottos.prize(winningNumber);
        Map<Result, Integer> matchingResult = lottos.results(winningNumber);
        double yield = purchase.yield(prize);
        outputView.showResults(matchingResult, yield);
    }

    private Purchase makePurchase() {
        try {
            return new Purchase(inputView.askBudget());
        } catch (IllegalArgumentException e) {
            outputView.showError(e.getMessage());
            return makePurchase();
        }
    }

    private WinningNumber makeWinningNumber() {
        try {
            return new WinningNumber(inputView.askWinningNumber(), inputView.askBonus());
        } catch (IllegalArgumentException e) {
            outputView.showError(e.getMessage());
            return makeWinningNumber();
        }
    }
}
