package use_case.session;

import java.util.List;

public class PullHistorySnapshot {
    private final List<GameHistorySnapshot> games;

    public PullHistorySnapshot(List<GameHistorySnapshot> games) { this.games = games; }

    public List<GameHistorySnapshot> getGames() { return games; }

    public static class GameHistorySnapshot {
        private final String gameName;
        private final String url;            // text in the link box
        private final String errorMessage;
        private final List<BannerSnapshot> banners;

        public GameHistorySnapshot(String gameName, String url, String errorMessage,
                                   List<BannerSnapshot> banners) {
            this.gameName = gameName;
            this.url = url;
            this.errorMessage = errorMessage;
            this.banners = banners;
        }

        public String getGameName() { return gameName; }
        public String getUrl() { return url; }
        public String getErrorMessage() { return errorMessage; }
        public List<BannerSnapshot> getBanners() { return banners; }
    }

    public static class BannerSnapshot {
        private final String type;
        private final String totalPulls;
        private final int currentPity;
        private final List<String> pullNames;   // newest first, same order as the table
        private final List<Integer> pities;     // same length as pullNames

        public BannerSnapshot(String type, String totalPulls, int currentPity,
                              List<String> pullNames, List<Integer> pities) {
            this.type = type;
            this.totalPulls = totalPulls;
            this.currentPity = currentPity;
            this.pullNames = pullNames;
            this.pities = pities;
        }

        public String getType() { return type; }
        public String getTotalPulls() { return totalPulls; }
        public int getCurrentPity() { return currentPity; }
        public List<String> getPullNames() { return pullNames; }
        public List<Integer> getPities() { return pities; }
    }
}
