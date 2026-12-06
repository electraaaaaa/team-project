package use_case.load_session;

import java.util.Optional;
import use_case.session.SessionSnapshot;

/** The interface Load session data access interface. */
public interface LoadSessionDataAccessInterface {
  /**
   * Load optional.
   *
   * @return the optional
   */
  Optional<SessionSnapshot> load();
}
