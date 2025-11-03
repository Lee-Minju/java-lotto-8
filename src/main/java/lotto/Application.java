package lotto;

import lotto.controller.Controller;
import lotto.domain.NumberGenerator;
import lotto.domain.RandomGenerator;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        NumberGenerator numberGenerator = new RandomGenerator();
        LottoService lottoService = new LottoService(numberGenerator);
        Controller controller = new Controller(inputView, outputView, lottoService);
        controller.run();
    }
}
