package lotto;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        NumberGenerator numberGenerator = new RandomGenerator();
        LottoService lottoService = new LottoService();
        Controller controller = new Controller(inputView, outputView, lottoService, numberGenerator);
        controller.run();
    }
}
