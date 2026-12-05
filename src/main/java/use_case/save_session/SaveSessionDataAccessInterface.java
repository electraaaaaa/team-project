package use_case.save_session;
import use_case.session.SessionSnapshot;
public interface SaveSessionDataAccessInterface {
    void save(SessionSnapshot snapshot);   // throws SessionStorageException

}
