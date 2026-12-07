package use_case.simulate_pulls;

import java.util.SplittableRandom;

public class RunSimulationHandler {
    /**
     * Runs a simulation.
     *
     * @param numSims number of sims
     * @param pullCountPerSim pull count per simulation
     * @param hardPity hard pity
     * @param softPity soft pity
     * @param baseRate base rate
     * @param softPityIncreaseRate soft pity increase rate
     * @param guaranteeLimited guarantee limited 5 star
     * @return a double array
     */
    public double[] runSimulation(
            int numSims,
            int pullCountPerSim,
            int hardPity,
            int softPity,
            double baseRate,
            double softPityIncreaseRate,
            boolean guaranteeLimited) {
        double[] results = new double[numSims];
        SplittableRandom rng =
                new SplittableRandom(); // maybe better for doing more simulations? (from AI)

        for (int sim = 0; sim < numSims; sim++) {
            int pity = 0;
            int limitedPulled = 0;
            boolean guaranteedNextLimited = false;

            for (int pull = 0; pull < pullCountPerSim; pull++) {
                pity++;

                double currentRate;
                if (pity >= hardPity) {
                    currentRate = 1.0;
                } else if (softPity > 0 && pity >= softPity) {
                    int softPullsIntoPity = pity - softPity + 1;
                    currentRate = Math.min(1.0, baseRate + softPullsIntoPity * softPityIncreaseRate);
                } else {
                    currentRate = baseRate;
                }

                if (rng.nextDouble() < currentRate) {
                    // Pulled a 5-star; reset pity counter
                    pity = 0;

                    if (guaranteeLimited && guaranteedNextLimited) {
                        limitedPulled++;
                        guaranteedNextLimited = false;
                    } else {
                        boolean wonFiftyFifty = rng.nextDouble() < 0.5;
                        if (wonFiftyFifty) {
                            limitedPulled++;
                            guaranteedNextLimited = false;
                        } else if (guaranteeLimited) {
                            guaranteedNextLimited = true;
                        }
                    }
                }
            }

            results[sim] = limitedPulled;
        }
        return results;
    }

}
