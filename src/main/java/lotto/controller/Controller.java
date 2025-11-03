package lotto.controller;

import lotto.domain.BonusNumber;
import lotto.domain.Lottos;
import lotto.domain.Purchase;
import lotto.domain.WinningNumber;
import lotto.dto.LottoResultDto;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Controller {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoService lottoService;

    public Controller(InputView inputView, OutputView outputView, LottoService lottoService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoService = lottoService;
    }

    public void run() {
        Purchase purchase = makePurchase();
        Lottos lottos = lottoService.generateLottos(purchase);
        outputView.showLottos(lottoService.generateLottosDto(lottos));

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
            outputView.showError(e.getMessage());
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
