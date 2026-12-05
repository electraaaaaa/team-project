package use_case.save_session;
import use_case.session.SessionSnapshot;

public class SaveSessionInputData {
    private final SessionSnapshot snapshot;
    public SaveSessionInputData(SessionSnapshot snapshot) { this.snapshot = snapshot; }
    public SessionSnapshot getSnapshot() { return snapshot; }
}
