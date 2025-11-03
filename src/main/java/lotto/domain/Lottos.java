package lotto.domain;

import java.util.ArrayList;
import java.util.List;

public class Lottos {
    private final List<Lotto> lottos = new ArrayList<>();

    public Lottos(int amount, NumberGenerator numberGenerator) {
        for (int i = 0; i < amount; i++) {
            lottos.add(makeLotto(numberGenerator));
        }
    }

    public List<Lotto> lottos() {
        List<Lotto> valuesOfLottos = new ArrayList<>(this.lottos);
        return valuesOfLottos;
    }

    public int amount() {
        return lottos().size();
    }

    private Lotto makeLotto(NumberGenerator numberGenerator) {
        return (new Lotto(numberGenerator.generateNumbers()));
    }
}
