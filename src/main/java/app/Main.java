package app;

import javax.swing.JFrame;

/** The Main Application. */
public class Main {
  /** Runs the App. @param args the input arguments */
  public static void main(String[] args) {
    Appbuilder appbuilder = new Appbuilder();
    JFrame application =
        appbuilder
            .addProbabilityView()
            .addProbabilityUseCase()
            .addConversionView()
            .addConversionUseCase()
            .addPullHistoryView()
            .addPullHistoryUseCase()
            .addSimulateView()
            .addSimulateUseCase()
            .addSessionPersistence()
            .build();

    application.pack();
    application.setLocationRelativeTo(null);
    application.setVisible(true);
  }
}
