package app;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Entry point for the StudyQuest application.
 */
public class Main {

  /**
   * Starts the application.
   *
   * @param args the command-line arguments, which are not used
   */
  public static void main(String[] args) {
    try {
      UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
    } catch (Exception ex) {
      ex.printStackTrace();
    }

    SwingUtilities.invokeLater(() -> {
      final JFrame application = new AppBuilder()
          .addHomeView()
          .addAddTaskView()
          .addAddTaskUseCase()
          .addCompleteTaskUseCase()
          .addSortTasksUseCase()
          .addProfileView()
          .addStudyModeView()
          .addViewAccountUseCase()
          .addShopView()
          .addEquipAvatarUseCase()
          .addPurchaseAvatarUseCase()
          .addSignupView()
          .addSignupUseCase()
          .addLoginView()
          .addLoginUseCase()
          .addAccountNavigation()
          .addAffirmationView()
          .addGenerateAffirmationUseCase()
          .addConnectSpotifyUseCase()
          .build();
      application.setSize(1100, 760);
      application.setLocationRelativeTo(null);
      application.setVisible(true);
    });
  }
}