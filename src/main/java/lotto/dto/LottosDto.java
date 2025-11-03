package lotto.dto;

import java.util.List;

public class LottosDto {
    private final int amount;
    private final List<List<Integer>> lottos;

    public LottosDto(int amount, List<List<Integer>> lottos) {
        this.amount = amount;
        this.lottos = lottos;
    }

    public int amount() {
        return amount;
    }

    public List<List<Integer>> lottos() {
        return lottos;
    }
}
