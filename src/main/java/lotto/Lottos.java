package lotto;

import java.util.ArrayList;
import java.util.List;

public class Lottos {
    private final List<Lotto> lottos = new ArrayList<>();

    Lottos(int amount, NumberGenerator numberGenerator) {
        for(int i = 0; i < amount; i++) {
            lottos.add(makeLotto(numberGenerator));
        }
    }

    public int amount() {
        return this.lottos.size();
    }

    public long prize(WinningNumber winningNumber) {
        long prize = 0;
        for(Lotto lotto : lottos) {
            Result rank = winningNumber.checkMatch(lotto);
            prize += rank.prize();
        }
        return prize;
    }

    private Lotto makeLotto(NumberGenerator numberGenerator) {
        return (new Lotto(numberGenerator.generateNumbers()));
    }
}
