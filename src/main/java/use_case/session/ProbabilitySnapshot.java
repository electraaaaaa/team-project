package use_case.session;

import java.util.Map;

public class ProbabilitySnapshot {
    private final Map<String, String> inputs;
    private final String probabilityText;
    private final String guaranteeMessage;
    private final String errorMessage;

    public ProbabilitySnapshot(Map<String, String> inputs, String probabilityText,
                               String guaranteeMessage, String errorMessage) {
        this.inputs = inputs;
        this.probabilityText = probabilityText;
        this.guaranteeMessage = guaranteeMessage;
        this.errorMessage = errorMessage;
    }

    public Map<String, String> getInputs() {
        return inputs;
    }

    public String getProbabilityText() {
        return probabilityText;
    }

    public String getGuaranteeMessage() {
        return guaranteeMessage;
    }

    public String getErrorMessage() {
        return errorMessage;
    }
}