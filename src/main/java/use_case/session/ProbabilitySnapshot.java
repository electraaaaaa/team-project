package use_case.session;

public class ProbabilitySnapshot {
    private final String game;
    private final String bannerType;
    private final String currentPity;
    private final String plannedPulls;
    private final String probabilityText;
    private final String guaranteeMessage;

    public ProbabilitySnapshot(String game, String bannerType, String currentPity,
                               String plannedPulls, String probabilityText,
                               String guaranteeMessage) {
        this.game = game;
        this.bannerType = bannerType;
        this.currentPity = currentPity;
        this.plannedPulls = plannedPulls;
        this.probabilityText = probabilityText;
        this.guaranteeMessage = guaranteeMessage;
    }

    public String getGame() { return game; }
    public String getBannerType() { return bannerType; }
    public String getCurrentPity() { return currentPity; }
    public String getPlannedPulls() { return plannedPulls; }
    public String getProbabilityText() { return probabilityText; }
    public String getGuaranteeMessage() { return guaranteeMessage; }
}