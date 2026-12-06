package use_case.save_session;

import use_case.session.SessionSnapshot;

/** The type Save session input data. */
public class SaveSessionInputData {
  private final SessionSnapshot snapshot;

  /**
   * Instantiates a new Save session input data.
   *
   * @param snapshot the snapshot
   */
  public SaveSessionInputData(SessionSnapshot snapshot) {
    this.snapshot = snapshot;
  }

  /**
   * Gets snapshot.
   *
   * @return the snapshot
   */
  public SessionSnapshot getSnapshot() {
    return snapshot;
  }
}
