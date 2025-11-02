package lotto;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        NumberGenerator numberGenerator = new RandomGenerator();
        Controller controller = new Controller(inputView, numberGenerator);
        controller.run();
    }
}
