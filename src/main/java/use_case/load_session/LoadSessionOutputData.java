package use_case.load_session;

import use_case.session.SessionSnapshot;

public class LoadSessionOutputData {
    private final SessionSnapshot snapshot;
    public LoadSessionOutputData(SessionSnapshot snapshot) { this.snapshot = snapshot; }
    public SessionSnapshot getSnapshot() { return snapshot; }
}
