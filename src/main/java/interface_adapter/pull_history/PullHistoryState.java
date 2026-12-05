package interface_adapter.pull_history;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * State for the pull history of one banner type.
 */
public class PullHistoryState {

    private String type = "";
    private String totalPulls = "";
    private String currentPity = "";

    private List<Map<String, Object>> pulls = new ArrayList<>();
    private List<Integer> pities = new ArrayList<>();

    public List<Integer> getPities() { return pities; }
    public void setPities(List<Integer> pities) { this.pities = pities; }

    public List<Map<String, Object>> getPulls() {return pulls;}

    public void setPulls(List<Map<String, Object>> pulls) {this.pulls = pulls;}

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getTotalPulls() {
        return totalPulls;
    }

    public void setTotalPulls(String totalPulls) {
        this.totalPulls = totalPulls;
    }

    public String getCurrentPity() {
        return currentPity;
    }

    public void setCurrentPity(String currentPity) {
        this.currentPity = currentPity;
    }
}
