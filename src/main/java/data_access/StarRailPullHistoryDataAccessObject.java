
package data_access;

import entity.*;
import okhttp3.HttpUrl;

public class StarRailPullHistoryDataAccessObject
        extends HoyoverseGamePullHistoriesTemplate {

    private static final int CHARACTER_EVENT = 11;
    private static final int LIGHT_CONE = 12;
    private static final int STANDARD = 1;
    private static final int DEPARTURE = 2;
    public StarRailPullHistoryDataAccessObject(CollectableFactory collectableFactory,
                                               GamePullHistoriesFactory gamePullHistoriesFactory,
                                               PullHistoryFactory pullHistoryFactory) {
        super(collectableFactory, gamePullHistoriesFactory, pullHistoryFactory);
    }


    @Override
    public GamePullHistories getGamePullHistory(String game, String warpHistoryUrl) {

        HttpUrl originalUrl = HttpUrl.parse(warpHistoryUrl);

        if (originalUrl == null || !originalUrl.isHttps()) {
            throw new IllegalArgumentException(
                    "Invalid warp history URL."
            );
        }

        String authkey =
                originalUrl.queryParameter("authkey");

        String authkeyVer =
                originalUrl.queryParameter("authkey_ver");

        String signType =
                originalUrl.queryParameter("sign_type");

        if (authkey == null || authkeyVer == null
                || signType == null) {
            throw new IllegalArgumentException(
                    "Missing authorization parameters."
            );
        }

        GamePullHistories histories =
                gamePullHistoriesFactory.create(game);

        histories.addHistory(getPullHistory(
                authkey, authkeyVer, signType, CHARACTER_EVENT, "Character"
        ));

        histories.addHistory(getPullHistory(
                authkey, authkeyVer, signType, LIGHT_CONE, "Light Cone"
        ));

        histories.addHistory(getPullHistory(
                authkey, authkeyVer, signType, STANDARD, "Standard"
        ));

        histories.addHistory(getPullHistory(
                authkey, authkeyVer, signType, DEPARTURE, "Departure"
        ));

        return histories;
    }

    @Override
    protected String getAPIURL() {
        return "https://public-operation-hkrpg-sg.hoyoverse.com"
          + "/common/gacha_record/api/getGachaLog";
    }

    @Override
    protected int getPageSize() {
        return 20;
    }

    @Override
    protected String getGameBiz() {
        return "hkrpg_global";
    }

    @Override
    protected String getGameName() {
        return "Honkai: Star Rail";
    }
}
