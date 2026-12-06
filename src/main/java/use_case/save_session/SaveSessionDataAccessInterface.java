package use_case.save_session;

import use_case.session.SessionSnapshot;

/** The interface Save session data access interface. */
public interface SaveSessionDataAccessInterface {
  /**
   * Save.
   *
   * @param snapshot the snapshot
   */
  void save(SessionSnapshot snapshot); // throws SessionStorageException
}
