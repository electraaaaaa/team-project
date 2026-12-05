package use_case.session;

public class ConversionSnapshot {
    private final String gameName;
    private final String numberOfPulls;
    private final String targetCurrency;
    private final String costText;
    private final String warningMessage;
    private final String conversionError;
    private final boolean showingResult;

    public ConversionSnapshot(String gameName, String numberOfPulls, String targetCurrency,
                              String costText, String warningMessage, String conversionError,
                              boolean showingResult) {
        this.gameName = gameName;
        this.numberOfPulls = numberOfPulls;
        this.targetCurrency = targetCurrency;
        this.costText = costText;
        this.warningMessage = warningMessage;
        this.conversionError = conversionError;
        this.showingResult = showingResult;
    }

    public String getGameName() {
        return gameName;
    }

    public String getNumberOfPulls() {
        return numberOfPulls;
    }

    public String getTargetCurrency() {
        return targetCurrency;
    }

    public String getCostText() {
        return costText;
    }

    public String getWarningMessage() {
        return warningMessage;
    }

    public String getConversionError() {
        return conversionError;
    }

    public boolean isShowingResult() {
        return showingResult;
    }
}