package app;

import interface_adapter.save_session.SaveSessionController;
import javax.swing.Timer;

/**
 * Saves the session automatically. Changes are saved shortly after the last one, and the program
 * can also force an immediate save, for example when the window closes.
 */
public class AutoSaver {

  private final SaveSessionController controller;
  private final Timer timer;

  /**
   * Constructs the AutoSaver.
   *
   * @param controller : The Controller of the Save Session.
   * @param delayMillis : The time in milliseconds for the save delay.
   */
  public AutoSaver(SaveSessionController controller, int delayMillis) {
    this.controller = controller;
    this.timer = new Timer(delayMillis, event -> controller.execute());
    this.timer.setRepeats(false);
  }

  /**
   * Schedules a save. Every call restarts the countdown, so a burst of changes causes a single
   * write.
   */
  public void requestSave() {
    timer.restart();
  }

  /** Saves immediately and cancels any scheduled save. */
  public void saveNow() {
    timer.stop();
    controller.execute();
  }
}
