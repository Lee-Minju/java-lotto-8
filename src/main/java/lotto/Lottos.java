package lotto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Lottos {
    private final List<Lotto> lottos = new ArrayList<>();

    Lottos(int amount, NumberGenerator numberGenerator) {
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
