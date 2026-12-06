package interface_adapter.save_session;

import use_case.save_session.SaveSessionInputBoundary;
import use_case.save_session.SaveSessionInputData;

/** Controller for the Save Session use case. */
public class SaveSessionController {

  private final SaveSessionInputBoundary saveSessionInteractor;
  private final SessionSnapshotAssembler snapshotAssembler;

  /**
   * Instantiates a new Save session controller.
   *
   * @param saveSessionInteractor the save session interactor
   * @param snapshotAssembler the snapshot assembler
   */
  public SaveSessionController(
      SaveSessionInputBoundary saveSessionInteractor, SessionSnapshotAssembler snapshotAssembler) {
    this.saveSessionInteractor = saveSessionInteractor;
    this.snapshotAssembler = snapshotAssembler;
  }

  /** Collects what is currently shown in every view and asks the use case to save it. */
  public void execute() {
    final SaveSessionInputData inputData = new SaveSessionInputData(snapshotAssembler.assemble());
    saveSessionInteractor.execute(inputData);
  }
}
