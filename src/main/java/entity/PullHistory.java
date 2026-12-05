package entity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PullHistory {
    private final String type;
    private final int totalPulls;
    private final int currentPity;
    private final List<Collectable> pullList;
    /**
     * Creates a new pull history object.
     * @param type the game String assigned to a given game
     * @param totalPulls the total amount of pulls in the pullList (equivalent to pullList.length())
     * @param currentPity The current pity number
     * @param pullList a list of pull objects in a collection/List
     * @throws IllegalArgumentException if the name is empty
     */
    public PullHistory(String type, int totalPulls, int currentPity, List<Collectable> pullList){
        this.type = type;
        this.totalPulls = totalPulls;
        this.currentPity = currentPity;
        this.pullList = pullList;
    }
    public void addPull(Collectable pull){
        this.pullList.add(pull);
    }

    public int countByRarity(int rarity){
        int count = 0;
        for (int i=0; i< pullList.size();i++){
            if(pullList.get(i).getRarity() == rarity) {
                count += 1;
            }
        }
        return count;
    }

    public List<Integer> getPityPerPull() {
        Integer[] result = new Integer[pullList.size()];
        int pity = 0;

        // walk from the oldest pull (last index) to the newest (index 0)
        for (int i = pullList.size() - 1; i >= 0; i--) {
            pity++;
            result[i] = pity;
            if (pullList.get(i).getRarity() == 5) {
                pity = 0;   // a 5-star resets the counter
            }
        }
        return new ArrayList<>(Arrays.asList(result));
    }

    public int getTotalPulls() {
        return totalPulls;
    }

    public int getCurrentPity() { return currentPity; };

    public String getType() {
        return type;
    }

    public List<Collectable> getPullList() { return pullList;}
}
