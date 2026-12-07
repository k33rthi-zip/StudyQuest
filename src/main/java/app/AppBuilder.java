package app;

import dataaccess.AffirmationDataAccessObject;
import dataaccess.FileUserDataAccessObject;
import dataaccess.InMemoryStudySessionDataAccessObject;
import dataaccess.SpotifyDataAccessObject;
import entity.Avatar;
import entity.User;
import interfaceadapter.addtask.AddTaskController;
import interfaceadapter.addtask.AddTaskPresenter;
import interfaceadapter.completestudysession.CompleteSessionController;
import interfaceadapter.completestudysession.CompleteSessionPresenter;
import interfaceadapter.completetask.CompleteTaskController;
import interfaceadapter.completetask.CompleteTaskPresenter;
import interfaceadapter.connectspotify.ConnectSpotifyController;
import interfaceadapter.connectspotify.ConnectSpotifyPresenter;
import interfaceadapter.connectspotify.ConnectSpotifyViewModel;
import interfaceadapter.equipavatar.EquipAvatarController;
import interfaceadapter.equipavatar.EquipAvatarPresenter;
import interfaceadapter.generateaffirmation.AffirmationViewModel;
import interfaceadapter.generateaffirmation.GenerateAffirmationController;
import interfaceadapter.generateaffirmation.GenerateAffirmationPresenter;
import interfaceadapter.login.LoginController;
import interfaceadapter.login.LoginPresenter;
import interfaceadapter.login.LoginViewModel;
import interfaceadapter.logout.LogoutController;
import interfaceadapter.logout.LogoutPresenter;
import interfaceadapter.playstudymusic.PlayStudyMusicController;
import interfaceadapter.playstudymusic.PlayStudyMusicPresenter;
import interfaceadapter.purchaseavatar.PurchaseAvatarController;
import interfaceadapter.purchaseavatar.PurchaseAvatarPresenter;
import interfaceadapter.quitstudysession.QuitStudySessionController;
import interfaceadapter.quitstudysession.QuitStudySessionPresenter;
import interfaceadapter.selectstudyduration.SelectDurationController;
import interfaceadapter.selectstudyduration.SelectDurationPresenter;
import interfaceadapter.signup.SignupController;
import interfaceadapter.signup.SignupPresenter;
import interfaceadapter.signup.SignupViewModel;
import interfaceadapter.sorttasks.SortTasksController;
import interfaceadapter.sorttasks.SortTasksPresenter;
import interfaceadapter.startstudysession.StartStudySessionController;
import interfaceadapter.startstudysession.StartStudySessionPresenter;
import interfaceadapter.stopstudymusic.StopStudyMusicController;
import interfaceadapter.stopstudymusic.StopStudyMusicPresenter;
import interfaceadapter.studymode.StudyModeViewModel;
import interfaceadapter.tasklist.AddTaskViewModel;
import interfaceadapter.viewaccount.ViewAccountController;
import interfaceadapter.viewaccount.ViewAccountPresenter;
import interfaceadapter.viewaccount.ViewAccountViewModel;
import interfaceadapter.viewshop.ShopViewModel;
import java.awt.CardLayout;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.nio.file.Path;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;
import usecase.addtask.AddTaskInputBoundary;
import usecase.addtask.AddTaskInteractor;
import usecase.addtask.AddTaskOutputBoundary;
import usecase.completestudysession.CompleteStudySessionInteractor;
import usecase.completetask.CompleteTaskInputBoundary;
import usecase.completetask.CompleteTaskInteractor;
import usecase.completetask.CompleteTaskOutputBoundary;
import usecase.connectspotify.ConnectSpotifyInputBoundary;
import usecase.connectspotify.ConnectSpotifyInteractor;
import usecase.connectspotify.ConnectSpotifyOutputBoundary;
import usecase.equipavatar.EquipAvatarInputBoundary;
import usecase.equipavatar.EquipAvatarInteractor;
import usecase.equipavatar.EquipAvatarOutputBoundary;
import usecase.equipavatar.EquipAvatarUserDataAccessInterface;
import usecase.generateaffirmation.GenerateAffirmationInputBoundary;
import usecase.generateaffirmation.GenerateAffirmationInteractor;
import usecase.generateaffirmation.GenerateAffirmationOutputBoundary;
import usecase.login.LoginInputBoundary;
import usecase.login.LoginInteractor;
import usecase.login.LoginOutputBoundary;
import usecase.logout.LogoutInputBoundary;
import usecase.logout.LogoutInteractor;
import usecase.logout.LogoutOutputBoundary;
import usecase.playstudymusic.PlayStudyMusicInteractor;
import usecase.purchaseavatar.PurchaseAvatarInputBoundary;
import usecase.purchaseavatar.PurchaseAvatarInteractor;
import usecase.purchaseavatar.PurchaseAvatarOutputBoundary;
import usecase.purchaseavatar.PurchaseAvatarUserDataAccessInterface;
import usecase.quitstudysession.QuitStudySessionInteractor;
import usecase.selectstudyduration.SelectDurationInteractor;
import usecase.signup.SignupInputBoundary;
import usecase.signup.SignupInteractor;
import usecase.signup.SignupOutputBoundary;
import usecase.sorttasks.SortTasksInputBoundary;
import usecase.sorttasks.SortTasksInteractor;
import usecase.sorttasks.SortTasksOutputBoundary;
import usecase.startstudysession.StartStudySessionInteractor;
import usecase.stopstudymusic.StopStudyMusicInteractor;
import usecase.viewaccount.ViewAccountInputBoundary;
import usecase.viewaccount.ViewAccountInteractor;
import usecase.viewaccount.ViewAccountOutputBoundary;
import view.AddTaskView;
import view.AffirmationView;
import view.HomeView;
import view.LoginView;
import view.ProfileView;
import view.ShopView;
import view.SignupView;
import view.StudyModeView;

/**
 * Builds the StudyQuest application by wiring views, view models and use cases together.
 */
public class AppBuilder {
  private static final String STUDY_PLAYLIST_URI =
      "spotify:playlist:0G4agC55RqgTZTZ8ucPWCU";

  private final JPanel cardPanel = new JPanel();
  private final CardLayout cardLayout = new CardLayout();

  private final InMemoryStudySessionDataAccessObject
      studySessionDataAccessObject =
      new InMemoryStudySessionDataAccessObject();
  private final SpotifyDataAccessObject spotifyDataAccessObject =
      new SpotifyDataAccessObject();

  private final FileUserDataAccessObject
      userDataAccessObject =
      new FileUserDataAccessObject(
          Path.of("data", "users.json"));

  private HomeView homeView;
  private AddTaskViewModel addTaskViewModel;
  private StudyModeViewModel studyModeViewModel;
  private StudyModeView studyMode;
  private AddTaskView addTaskView;
  private ViewAccountViewModel viewAccountViewModel;
  private ProfileView profileView;
  private ConnectSpotifyViewModel connectSpotifyViewModel;
  private ShopViewModel shopViewModel;
  private ShopView shopView;
  private SignupViewModel signupViewModel;
  private SignupView signupView;
  private LoginViewModel loginViewModel;
  private LoginView loginView;
  private AffirmationViewModel affirmationViewModel;
  private AffirmationView affirmationView;

  /**
   * Constructs an AppBuilder with an empty card panel.
   */
  public AppBuilder() {
    cardPanel.setLayout(cardLayout);
  }

  /**
   * Adds the home view and its navigation actions.
   *
   * @return this builder
   */
  public AppBuilder addHomeView() {
    homeView = new HomeView();

    homeView.setTaskManagerAction(() -> {
      if (userDataAccessObject.getCurrentUser() == null) {
        return;
      }

      addTaskView.refreshTasks();

      cardLayout.show(
          cardPanel, AddTaskViewModel.VIEW_NAME);
    });

    homeView.setStudyModeAction(() -> {

      User currentUser =
          userDataAccessObject.getCurrentUser();

      if (currentUser == null) {
        return;
      }

      String username = currentUser.getUsername();

      int coins = currentUser
          .getCharacter()
          .getCoins();

      boolean spotifyConnected =
          spotifyDataAccessObject.isConnected(username);

      studyMode.setUsername(username);

      studyModeViewModel.getState().setCoins(coins);

      studyModeViewModel.getState()
          .setSpotifyConnected(spotifyConnected);

      studyModeViewModel.firePropertyChanged();

      cardLayout.show(
          cardPanel,
          StudyModeViewModel.VIEW_NAME
      );
    });
    // Refresh the coin balance every time the Home page is shown, so changes made
    // elsewhere (tasks, study sessions, shop) are reflected here.
    homeView.addComponentListener(new ComponentAdapter() {
      @Override
      public void componentShown(ComponentEvent event) {
        refreshHomeCoins();
      }
    });

    cardPanel.add(homeView, HomeView.VIEW_NAME);

    return this;
  }

  private void refreshHomeCoins() {
    final User currentUser = userDataAccessObject.getCurrentUser();
    if (currentUser != null) {
      homeView.setCoins(currentUser.getCharacter().getCoins());
    }
  }

  /**
   * Adds the task list view.
   *
   * @return this builder
   */
  public AppBuilder addAddTaskView() {
    addTaskViewModel = new AddTaskViewModel();
    addTaskView = new AddTaskView(addTaskViewModel);
    cardPanel.add(addTaskView, AddTaskViewModel.VIEW_NAME);
    return this;
  }

  /**
   * Adds the profile view.
   *
   * @return this builder
   */
  public AppBuilder addProfileView() {
    viewAccountViewModel = new ViewAccountViewModel();
    profileView = new ProfileView(viewAccountViewModel);

    cardPanel.add(profileView, ViewAccountViewModel.VIEW_NAME);

    return this;
  }

  /**
   * Adds the signup view.
   *
   * @return this builder
   */
  public AppBuilder addSignupView() {
    signupViewModel = new SignupViewModel();
    signupView = new SignupView(signupViewModel);

    cardPanel.add(signupView, SignupViewModel.VIEW_NAME);

    return this;
  }

  /**
   * Adds the login view.
   *
   * @return this builder
   */
  public AppBuilder addLoginView() {
    loginViewModel = new LoginViewModel();
    loginView = new LoginView(loginViewModel);

    cardPanel.add(loginView, LoginViewModel.VIEW_NAME);

    return this;
  }

  /**
   * Wires up the signup use case.
   *
   * @return this builder
   */
  public AppBuilder addSignupUseCase() {
    final SignupOutputBoundary outputBoundary =
        new SignupPresenter(signupViewModel);

    final SignupInputBoundary interactor =
        new SignupInteractor(
            userDataAccessObject, outputBoundary);

    final SignupController controller =
        new SignupController(interactor);

    signupView.setSignupController(controller);

    return this;
  }

  /**
   * Wires up the login use case.
   *
   * @return this builder
   */
  public AppBuilder addLoginUseCase() {
    final LoginOutputBoundary outputBoundary =
        new LoginPresenter(loginViewModel);

    final LoginInputBoundary interactor =
        new LoginInteractor(
            userDataAccessObject, outputBoundary);

    final LoginController controller =
        new LoginController(interactor);

    loginView.setLoginController(controller);

    return this;
  }

  /**
   * Wires up navigation between the login, signup and home views, and the logout use case.
   *
   * @return this builder
   */
  public AppBuilder addAccountNavigation() {

    loginView.setSignupAction(() ->
        cardLayout.show(
            cardPanel, SignupViewModel.VIEW_NAME));

    signupView.setBackToLoginAction(() -> {
      loginView.resetForm();

      cardLayout.show(
          cardPanel, LoginViewModel.VIEW_NAME);
    });

    signupView.setSignupSuccessAction(() -> {
      String username =
          signupViewModel.getState().getUsername();

      loginView.showSignupSuccess(username);

      cardLayout.show(
          cardPanel, LoginViewModel.VIEW_NAME);
    });

    loginView.setLoginSuccessAction(() ->
        cardLayout.show(
            cardPanel, HomeView.VIEW_NAME));

    final LogoutOutputBoundary logoutPresenter =
        new LogoutPresenter(() -> {
          loginView.resetForm();

          cardLayout.show(
              cardPanel, LoginViewModel.VIEW_NAME);
        });

    final LogoutInputBoundary logoutInteractor =
        new LogoutInteractor(
            userDataAccessObject, logoutPresenter);

    final LogoutController logoutController =
        new LogoutController(logoutInteractor);

    homeView.setLogOutAction(logoutController::execute);

    return this;
  }

  /**
   * Wires up the view account use case.
   *
   * @return this builder
   */
  public AppBuilder addViewAccountUseCase() {
    final ViewAccountOutputBoundary outputBoundary =
        new ViewAccountPresenter(viewAccountViewModel);

    final ViewAccountInputBoundary interactor =
        new ViewAccountInteractor(userDataAccessObject, outputBoundary);

    final ViewAccountController controller =
        new ViewAccountController(interactor);

    homeView.setProfileAction(() -> {
      controller.execute();
      cardLayout.show(cardPanel, ViewAccountViewModel.VIEW_NAME);
    });

    profileView.setBackToDashboardAction(() ->
        cardLayout.show(cardPanel, HomeView.VIEW_NAME));

    return this;
  }

  /**
   * Wires up the connect Spotify use case.
   *
   * @return this builder
   */
  public AppBuilder addConnectSpotifyUseCase() {

    connectSpotifyViewModel =
        new ConnectSpotifyViewModel();

    final ConnectSpotifyOutputBoundary presenter =
        new ConnectSpotifyPresenter(
            connectSpotifyViewModel,
            action -> {
              if (SwingUtilities.isEventDispatchThread()) {
                action.run();
              } else {
                SwingUtilities.invokeLater(action);
              }
            });

    final ConnectSpotifyInputBoundary interactor =
        new ConnectSpotifyInteractor(
            spotifyDataAccessObject,
            presenter);

    final ConnectSpotifyController controller =
        new ConnectSpotifyController(interactor);

    profileView.setSpotifyConnection(
        controller,
        connectSpotifyViewModel);

    return this;
  }

  /**
   * Adds the study mode view and wires up all of its use cases.
   *
   * @return this builder
   */
  public AppBuilder addStudyModeView() {

    studyModeViewModel = new StudyModeViewModel();

    // SM01: Select Study Duration
    final SelectDurationPresenter selectPresenter =
        new SelectDurationPresenter(studyModeViewModel);

    final SelectDurationInteractor selectInteractor =
        new SelectDurationInteractor(selectPresenter);

    final SelectDurationController selectController =
        new SelectDurationController(selectInteractor);

    // SM02: Start Study Session
    final StartStudySessionPresenter startPresenter =
        new StartStudySessionPresenter(studyModeViewModel);

    final StartStudySessionInteractor startInteractor =
        new StartStudySessionInteractor(
            studySessionDataAccessObject,
            startPresenter
        );

    final StartStudySessionController startController =
        new StartStudySessionController(startInteractor);

    // SM03: Complete Study Session
    final CompleteSessionPresenter completePresenter =
        new CompleteSessionPresenter(studyModeViewModel);

    final CompleteStudySessionInteractor completeInteractor =
        new CompleteStudySessionInteractor(
            studySessionDataAccessObject,
            userDataAccessObject,
            completePresenter
        );

    final CompleteSessionController completeController =
        new CompleteSessionController(completeInteractor);

    // SM04: Quit Study Session
    final QuitStudySessionPresenter quitPresenter =
        new QuitStudySessionPresenter(studyModeViewModel);

    final QuitStudySessionInteractor quitInteractor =
        new QuitStudySessionInteractor(
            studySessionDataAccessObject,
            quitPresenter
        );

    final QuitStudySessionController quitController =
        new QuitStudySessionController(quitInteractor);

    // SM05: Play Study Music
    final PlayStudyMusicPresenter playMusicPresenter =
        new PlayStudyMusicPresenter(studyModeViewModel);

    final PlayStudyMusicInteractor playMusicInteractor =
        new PlayStudyMusicInteractor(
            spotifyDataAccessObject,
            playMusicPresenter,
            STUDY_PLAYLIST_URI
        );

    final PlayStudyMusicController playMusicController =
        new PlayStudyMusicController(playMusicInteractor);

    // SM06: Stop Study Music
    final StopStudyMusicPresenter stopMusicPresenter =
        new StopStudyMusicPresenter(studyModeViewModel);

    final StopStudyMusicInteractor stopMusicInteractor =
        new StopStudyMusicInteractor(
            spotifyDataAccessObject,
            stopMusicPresenter
        );

    final StopStudyMusicController stopMusicController =
        new StopStudyMusicController(stopMusicInteractor);

    // Create Study Mode View
    studyMode = new StudyModeView(
        studyModeViewModel,
        selectController,
        startController,
        completeController,
        quitController,
        playMusicController,
        stopMusicController
    );

    studyMode.setBackToDashboardAction(() ->
        cardLayout.show(cardPanel, HomeView.VIEW_NAME)
    );

    cardPanel.add(
        studyMode,
        StudyModeViewModel.VIEW_NAME
    );

    return this;
  }

  /**
   * Wires up the add task use case.
   *
   * @return this builder
   */
  public AppBuilder addAddTaskUseCase() {
    final AddTaskOutputBoundary outputBoundary =
        new AddTaskPresenter(addTaskViewModel);

    final AddTaskInputBoundary interactor =
        new AddTaskInteractor(
            userDataAccessObject, outputBoundary);

    addTaskView.setAddTaskController(
        new AddTaskController(interactor));

    addTaskView.setBackToDashboardAction(() ->
        cardLayout.show(cardPanel, HomeView.VIEW_NAME));

    return this;
  }

  /**
   * Wires up the complete task use case.
   *
   * @return this builder
   */
  public AppBuilder addCompleteTaskUseCase() {
    final CompleteTaskOutputBoundary outputBoundary =
        new CompleteTaskPresenter(addTaskViewModel);
    final CompleteTaskInputBoundary interactor =
        new CompleteTaskInteractor(
            userDataAccessObject,
            userDataAccessObject,
            outputBoundary);
    addTaskView.setCompleteTaskController(new CompleteTaskController(interactor));
    return this;
  }

  /**
   * Adds the shop view and its navigation actions.
   *
   * @return this builder
   */
  public AppBuilder addShopView() {
    shopViewModel = new ShopViewModel();
    shopView = new ShopView(shopViewModel);

    homeView.setShopAction(() -> {

      User currentUser = userDataAccessObject.getCurrentUser();

      if (currentUser == null) {
        return;
      }

      Avatar currentAvatar = currentUser.getCharacter().getWardrobe().getCurrentAvatar();
      List<Avatar> purchasedAvatars =
          currentUser.getCharacter().getWardrobe().getPurchasedAvatars();
      List<Avatar> unpurchasedAvatars =
          currentUser.getCharacter().getWardrobe().getUnpurchasedAvatars();
      int coins = currentUser.getCharacter().getCoins();

      shopViewModel.getState().setCurrentAvatar(currentAvatar);
      shopViewModel.getState().setPurchasedAvatars(purchasedAvatars);
      shopViewModel.getState().setUnpurchasedAvatars(unpurchasedAvatars);
      shopViewModel.getState().setCoins(coins);

      shopViewModel.firePropertyChanged();

      cardLayout.show(cardPanel, ShopViewModel.VIEW_NAME);
    });

    cardPanel.add(shopView, ShopViewModel.VIEW_NAME);

    shopView.setHomeAction(() -> cardLayout.show(cardPanel, HomeView.VIEW_NAME));

    return this;
  }

  /**
   * Wires up the equip avatar use case.
   *
   * @return this builder
   */
  public AppBuilder addEquipAvatarUseCase() {

    final EquipAvatarOutputBoundary outputBoundary =
        new EquipAvatarPresenter(shopViewModel);

    final EquipAvatarUserDataAccessInterface equipAvatarDataAccess =
        userDataAccessObject;

    final EquipAvatarInputBoundary interactor =
        new EquipAvatarInteractor(equipAvatarDataAccess, outputBoundary);

    final EquipAvatarController controller = new EquipAvatarController(interactor);

    shopView.setEquipAvatarController(controller);

    return this;
  }

  /**
   * Wires up the purchase avatar use case.
   *
   * @return this builder
   */
  public AppBuilder addPurchaseAvatarUseCase() {

    final PurchaseAvatarOutputBoundary outputBoundary =
        new PurchaseAvatarPresenter(shopViewModel);

    final PurchaseAvatarUserDataAccessInterface purchaseAvatarDataAccess =
        userDataAccessObject;

    final PurchaseAvatarInputBoundary interactor =
        new PurchaseAvatarInteractor(purchaseAvatarDataAccess, outputBoundary);

    final PurchaseAvatarController controller = new PurchaseAvatarController(interactor);

    shopView.setPurchaseAvatarController(controller);

    return this;
  }

  /**
   * Adds the affirmation view and its navigation actions.
   *
   * @return this builder
   */
  public AppBuilder addAffirmationView() {
    affirmationViewModel = new AffirmationViewModel();
    affirmationView = new AffirmationView(affirmationViewModel);

    cardPanel.add(affirmationView, AffirmationViewModel.VIEW_NAME);

    homeView.setAffirmationAction(() ->
        cardLayout.show(cardPanel, AffirmationViewModel.VIEW_NAME));

    affirmationView.setHomeAction(() ->
        cardLayout.show(cardPanel, HomeView.VIEW_NAME));

    return this;
  }

  /**
   * Wires up the generate affirmation use case.
   *
   * @return this builder
   */
  public AppBuilder addGenerateAffirmationUseCase() {
    final GenerateAffirmationOutputBoundary outputBoundary =
        new GenerateAffirmationPresenter(affirmationViewModel);

    final GenerateAffirmationInputBoundary interactor =
        new GenerateAffirmationInteractor(
            new AffirmationDataAccessObject(), outputBoundary);

    affirmationView.setGenerateAffirmationController(
        new GenerateAffirmationController(interactor));

    return this;
  }

  /**
   * Wires up the sort tasks use case.
   *
   * @return this builder
   */
  public AppBuilder addSortTasksUseCase() {
    final SortTasksOutputBoundary outputBoundary = new SortTasksPresenter(addTaskViewModel);
    final SortTasksInputBoundary interactor =
        new SortTasksInteractor(
            userDataAccessObject, outputBoundary);
    addTaskView.setSortTasksController(new SortTasksController(interactor));
    return this;
  }

  /**
   * Builds the application window, showing the login view first.
   *
   * @return the application window
   */
  public JFrame build() {
    final JFrame application = new JFrame("StudyQuest");
    application.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    application.add(cardPanel);
    cardLayout.show(cardPanel, LoginViewModel.VIEW_NAME);
    return application;
  }
}