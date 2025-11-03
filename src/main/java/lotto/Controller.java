package lotto;

import java.util.Map;

public class Controller {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoService lottoService;
    private final NumberGenerator numberGenerator;

    Controller(InputView inputView, OutputView outputView, LottoService lottoService, NumberGenerator numberGenerator) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoService = lottoService;
        this.numberGenerator = numberGenerator;
    }

    public void run() {
        Purchase purchase = makePurchase();
        Lottos lottos = new Lottos(purchase.numberOfPieces(), numberGenerator);
        outputView.showLottos(lottos.lottos());

        WinningNumber winningNumber = makeWinningNumber();
        BonusNumber bonusNumber = makeBonusNumber(winningNumber);

        LottoResultDto resultsDto = lottoService.calculateResults(lottos, winningNumber, bonusNumber, purchase);
        outputView.showResults(resultsDto);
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
            return new WinningNumber(inputView.askWinningNumber());
        } catch (IllegalArgumentException e) {
            outputView.showError(e.getMessage().replaceAll("로또", "당첨"));
            return makeWinningNumber();
        }
    }

    private BonusNumber makeBonusNumber(WinningNumber winningNumber) {
        try {
            return new BonusNumber(inputView.askBonus(), winningNumber);
        } catch (IllegalArgumentException e) {
            outputView.showError(e.getMessage());
            return makeBonusNumber(winningNumber);
        }
    }
}
