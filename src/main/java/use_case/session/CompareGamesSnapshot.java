package use_case.session;

import java.util.Map;

public class CompareGamesSnapshot {
    private final Map<String, String> inputs;
    private final String game1;
    private final String game2;
    private final String probability1;
    private final String probability2;

    public CompareGamesSnapshot(Map<String, String> inputs, String game1, String game2,
                                String probability1, String probability2) {
        this.inputs = inputs;
        this.game1 = game1;
        this.game2 = game2;
        this.probability1 = probability1;
        this.probability2 = probability2;
    }

    public Map<String, String> getInputs() { return inputs; }
    public String getGame1() { return game1; }
    public String getGame2() { return game2; }
    public String getProbability1() { return probability1; }
    public String getProbability2() { return probability2; }
}
