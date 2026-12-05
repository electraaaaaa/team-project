package use_case.load_session;
import use_case.session.SessionSnapshot;
import java.util.Optional;

public interface LoadSessionDataAccessInterface {
    Optional<SessionSnapshot> load();
}
