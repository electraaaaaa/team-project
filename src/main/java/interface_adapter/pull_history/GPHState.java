
package interface_adapter.pull_history;

import java.util.ArrayList;
import java.util.List;

/**
 * State for the game pull histories of one game.
 */
public class GPHState {

    private String gameName = "";
    private List<PHState> pullHistories = new ArrayList<>();
    private String errorMessage = "";

    public String getGameName() {
        return gameName;
    }

    public void setGameName(String gameName) {
        this.gameName = gameName;
    }

    public List<PHState> getPullHistories() {
        return pullHistories;
    }

    public void setPullHistories(List<PHState> pullHistories) {
        this.pullHistories = new ArrayList<>(pullHistories);
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}
