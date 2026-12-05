package use_case.session;

import java.util.List;
import java.util.Map;

public class PullHistorySnapshot {
    /** Game name -> text in that game's link box. */
    private final Map<String, String> inputs;
    private final List<GameHistorySnapshot> games;

    public PullHistorySnapshot(Map<String, String> inputs, List<GameHistorySnapshot> games) {
        this.inputs = inputs;
        this.games = games;
    }

    public Map<String, String> getInputs() {
        return inputs;
    }

    public List<GameHistorySnapshot> getGames() {
        return games;
    }

    public static class GameHistorySnapshot {
        private final String gameName;
        private final String errorMessage;
        private final List<BannerSnapshot> banners;

        public GameHistorySnapshot(String gameName, String errorMessage,
                                   List<BannerSnapshot> banners) {
            this.gameName = gameName;
            this.errorMessage = errorMessage;
            this.banners = banners;
        }

        public String getGameName() {
            return gameName;
        }

        public String getErrorMessage() {
            return errorMessage;
        }

        public List<BannerSnapshot> getBanners() {
            return banners;
        }
    }

    public static class BannerSnapshot {
        private final String type;
        private final String totalPulls;
        private final String currentPity;
        private final List<PullSnapshot> pullNames;
        private final List<Integer> pities;

        public BannerSnapshot(String type, String totalPulls, String currentPity,
                              List<PullSnapshot> pullNames, List<Integer> pities) {
            this.type = type;
            this.totalPulls = totalPulls;
            this.currentPity = currentPity;
            this.pullNames = pullNames;
            this.pities = pities;
        }

        public String getType() {
            return type;
        }

        public String getTotalPulls() {
            return totalPulls;
        }

        public String getCurrentPity() {
            return currentPity;
        }

        public List<PullSnapshot> getPulls() {
            return pullNames;
        }

        public List<Integer> getPities() {
            return pities;
        }
    }

    public static class PullSnapshot {
        private final String name;
        private final String type;
        private final int rarity;

        public PullSnapshot(String name, String type, int rarity) {
            this.name = name;
            this.type = type;
            this.rarity = rarity;
        }

        public String getName() { return name; }
        public String getType() { return type; }
        public int getRarity() { return rarity; }
    }
}