package use_case.save_session;

import use_case.session.SessionStorageException;

/** The type Save session interactor. */
public class SaveSessionInteractor implements SaveSessionInputBoundary {
  private final SaveSessionDataAccessInterface dao;
  private final SaveSessionOutputBoundary presenter;

  /**
   * Instantiates a new Save session interactor.
   *
   * @param dao the dao
   * @param presenter the presenter
   */
  public SaveSessionInteractor(
      SaveSessionDataAccessInterface dao, SaveSessionOutputBoundary presenter) {
    this.dao = dao;
    this.presenter = presenter;
  }

  @Override
  public void execute(SaveSessionInputData inputData) {
    try {
      dao.save(inputData.getSnapshot());
      presenter.prepareSuccessView();
    } catch (SessionStorageException e) {
      presenter.prepareFailView("Could not save: " + e.getMessage());
    }
  }
}
