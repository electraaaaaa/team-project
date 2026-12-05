package use_case.compare_games;

import entity.PitySystem;
import use_case.calculate_probability.ProbabilityPityDataAccessInterface;

/**
 * Interactor for comparing pity probabilities across games.
 */
public class CompareGamesInteractor
        implements CompareGamesInputBoundary {

    private final ProbabilityPityDataAccessInterface dataAccess;
    private final CompareGamesOutputBoundary outputBoundary;

    public CompareGamesInteractor(
            ProbabilityPityDataAccessInterface dataAccess,
            CompareGamesOutputBoundary outputBoundary) {
        this.dataAccess = dataAccess;
        this.outputBoundary = outputBoundary;
    }

    @Override
    public void execute(CompareGamesInputData inputData) {

        String game1 = inputData.getGame1();
        String game2 = inputData.getGame2();
        String banner1 = inputData.getBanner1();
        String banner2 = inputData.getBanner2();

        int numberOfPulls = inputData.getNumberOfPulls();
        int pity1 = inputData.getPity1();
        int pity2 = inputData.getPity2();

        // Check that two different games are selected.
        if (game1 == null || game2 == null
                || game1.equalsIgnoreCase(game2)) {
            throw new IllegalArgumentException(
                    "Please select two different games.");
        }

        // Check that the number of pulls is valid.
        if (numberOfPulls <= 0) {
            throw new IllegalArgumentException(
                    "Number of pulls must be positive.");
        }

        // Check that banner types are selected.
        if (banner1 == null || banner2 == null
                || banner1.isEmpty() || banner2.isEmpty()) {
            throw new IllegalArgumentException(
                    "Please select a banner type for each game.");
        }

        // Find each game's selected banner pity system.
        PitySystem system1 = dataAccess.getPitySystem(game1, banner1);
        PitySystem system2 = dataAccess.getPitySystem(game2, banner2);

        if (system1 == null || system2 == null) {
            throw new IllegalArgumentException(
                    "Pity rules are unavailable for a selected banner.");
        }

        // Check pity counts against each banner's hard pity.
        if (pity1 < 0 || pity2 < 0
                || pity1 >= system1.getHardPity()
                || pity2 >= system2.getHardPity()) {
            throw new IllegalArgumentException(
                    "Current pity must be below the selected banner's hard pity.");
        }

        // Calculate the two probabilities.
        float probability1 =
                system1.probabilityWithin(pity1, numberOfPulls);

        float probability2 =
                system2.probabilityWithin(pity2, numberOfPulls);

        // Store the comparison results.
        CompareGamesOutputData outputData =
                new CompareGamesOutputData(
                        game1, game2,
                        probability1, probability2);

        // Send the results to the presenter.
        outputBoundary.prepareSuccessView(outputData);
    }
}
