package app;

import interface_adapter.purchase_avatar.PurchaseAvatarController;
import interface_adapter.purchase_avatar.PurchaseAvatarPresenter;
import use_case.purchase_avatar.PurchaseAvatarInputBoundary;
import use_case.purchase_avatar.PurchaseAvatarInteractor;
import use_case.purchase_avatar.PurchaseAvatarOutputBoundary;
import use_case.purchase_avatar.PurchaseAvatarUserDataAccessInterface;
import view.StudyModeView;
import view.AddTaskView;
import view.HomeView;
import view.ProfileView;
import java.awt.CardLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;
import java.util.ArrayList;
import java.util.List;

import data_access.*;
import entity.Avatar;
import entity.StudyCharacter;
import entity.User;
import entity.Wardrobe;
import interface_adapter.add_task.AddTaskController;
import interface_adapter.add_task.AddTaskPresenter;
import interface_adapter.complete_study_session.CompleteSessionController;
import interface_adapter.complete_study_session.CompleteSessionPresenter;
import interface_adapter.complete_task.CompleteTaskController;
import interface_adapter.complete_task.CompleteTaskPresenter;
import interface_adapter.equip_avatar.EquipAvatarController;
import interface_adapter.equip_avatar.EquipAvatarPresenter;
import interface_adapter.quit_study_session.QuitStudySessionController;
import interface_adapter.quit_study_session.QuitStudySessionPresenter;
import interface_adapter.select_study_duration.SelectDurationController;
import interface_adapter.select_study_duration.SelectDurationPresenter;
import interface_adapter.sort_tasks.SortTasksController;
import interface_adapter.sort_tasks.SortTasksPresenter;
import interface_adapter.start_study_session.StartStudySessionController;
import interface_adapter.start_study_session.StartStudySessionPresenter;
import interface_adapter.study_mode.StudyModeViewModel;
import interface_adapter.task_list.AddTaskViewModel;
import interface_adapter.view_account.ViewAccountController;
import interface_adapter.view_account.ViewAccountPresenter;
import interface_adapter.view_account.ViewAccountViewModel;
import interface_adapter.signup.SignupController;
import interface_adapter.signup.SignupPresenter;
import interface_adapter.signup.SignupViewModel;
import interface_adapter.login.LoginController;
import interface_adapter.login.LoginPresenter;
import interface_adapter.login.LoginViewModel;
import interface_adapter.logout.LogoutController;
import interface_adapter.logout.LogoutPresenter;
import use_case.equip_avatar.EquipAvatarInputBoundary;
import use_case.equip_avatar.EquipAvatarInteractor;
import use_case.equip_avatar.EquipAvatarOutputBoundary;
import use_case.equip_avatar.EquipAvatarUserDataAccessInterface;
import use_case.signup.SignupInputBoundary;
import use_case.signup.SignupInteractor;
import use_case.signup.SignupOutputBoundary;
import use_case.login.LoginInputBoundary;
import use_case.login.LoginInteractor;
import use_case.login.LoginOutputBoundary;
import use_case.logout.LogoutInputBoundary;
import use_case.logout.LogoutInteractor;
import use_case.logout.LogoutOutputBoundary;
import use_case.add_task.AddTaskInputBoundary;
import use_case.add_task.AddTaskInteractor;
import use_case.add_task.AddTaskOutputBoundary;
import use_case.complete_study_session.CompleteStudySessionInteractor;
import use_case.complete_task.CompleteTaskInputBoundary;
import use_case.complete_task.CompleteTaskInteractor;
import use_case.complete_task.CompleteTaskOutputBoundary;
import use_case.quit_study_session.QuitStudySessionInteractor;
import use_case.select_study_duration.SelectDurationInteractor;
import use_case.sort_tasks.SortTasksInputBoundary;
import use_case.sort_tasks.SortTasksInteractor;
import use_case.sort_tasks.SortTasksOutputBoundary;
import use_case.start_study_session.StartStudySessionInteractor;
import use_case.view_account.ViewAccountInputBoundary;
import use_case.view_account.ViewAccountInteractor;
import use_case.view_account.ViewAccountOutputBoundary;
import use_case.view_account.ViewAccountUserDataAccessInterface;
import interface_adapter.complete_study_session.CompleteSessionController;
import interface_adapter.complete_study_session.CompleteSessionPresenter;
import use_case.complete_study_session.CompleteStudySessionInteractor;
import interface_adapter.quit_study_session.QuitStudySessionController;
import interface_adapter.quit_study_session.QuitStudySessionPresenter;
import use_case.quit_study_session.QuitStudySessionInteractor;
import data_access.SpotifyDataAccessObject;

import interface_adapter.play_study_music.PlayStudyMusicController;
import interface_adapter.play_study_music.PlayStudyMusicPresenter;

import interface_adapter.stop_study_music.StopStudyMusicController;
import interface_adapter.stop_study_music.StopStudyMusicPresenter;

import use_case.play_study_music.PlayStudyMusicInteractor;
import use_case.stop_study_music.StopStudyMusicInteractor;
import view.SignupView;
import view.LoginView;
import view.AddTaskView;
import view.HomeView;
import view.ProfileView;
import view.StudyModeView;

import interface_adapter.view_shop.ShopViewModel;
import view.ShopView;

import interface_adapter.generate_affirmation.AffirmationViewModel;
import interface_adapter.generate_affirmation.GenerateAffirmationController;
import interface_adapter.generate_affirmation.GenerateAffirmationPresenter;
import use_case.generate_affirmation.GenerateAffirmationInputBoundary;
import use_case.generate_affirmation.GenerateAffirmationInteractor;
import use_case.generate_affirmation.GenerateAffirmationOutputBoundary;
import view.AffirmationView;

import java.nio.file.Path;
import interface_adapter.connect_spotify.ConnectSpotifyController;
import interface_adapter.connect_spotify.ConnectSpotifyPresenter;
import interface_adapter.connect_spotify.ConnectSpotifyViewModel;

import use_case.connect_spotify.ConnectSpotifyInputBoundary;
import use_case.connect_spotify.ConnectSpotifyOutputBoundary;
import use_case.connect_spotify.ConnectSpotifyInteractor;

import javax.swing.SwingUtilities;

public class AppBuilder {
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
//
//    private final InMemoryCharacterDataAccessObject characterDataAccessObject =
//            new InMemoryCharacterDataAccessObject(new StudyCharacter(0, new Wardrobe()));

    private HomeView homeView;
    private AddTaskViewModel addTaskViewModel;
    private StudyModeViewModel studyModeViewModel;
    private StudyModeView studyMode;
    private AddTaskView addTaskView;
    private ViewAccountViewModel viewAccountViewModel;
    private ProfileView profileView;
    private ConnectSpotifyViewModel connectSpotifyViewModel;
    private static final String STUDY_PLAYLIST_URI =
            "spotify:playlist:0G4agC55RqgTZTZ8ucPWCU";
    private ShopViewModel shopViewModel;
    private ShopView shopView;
    private SignupViewModel signupViewModel;
    private SignupView signupView;
    private LoginViewModel loginViewModel;
    private LoginView loginView;
    private AffirmationViewModel affirmationViewModel;
    private AffirmationView affirmationView;

    public AppBuilder() {
        cardPanel.setLayout(cardLayout);
    }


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

        cardPanel.add(homeView, HomeView.VIEW_NAME);

        return this;
    }


    public AppBuilder addAddTaskView() {
        addTaskViewModel = new AddTaskViewModel();
        addTaskView = new AddTaskView(addTaskViewModel);
        cardPanel.add(addTaskView, AddTaskViewModel.VIEW_NAME);
        return this;
    }

    public AppBuilder addProfileView() {
        viewAccountViewModel = new ViewAccountViewModel();
        profileView = new ProfileView(viewAccountViewModel);

        cardPanel.add(profileView, ViewAccountViewModel.VIEW_NAME);

        return this;
    }

    public AppBuilder addSignupView() {
        signupViewModel = new SignupViewModel();
        signupView = new SignupView(signupViewModel);

        cardPanel.add(signupView, SignupViewModel.VIEW_NAME);

        return this;
    }

    public AppBuilder addLoginView() {
        loginViewModel = new LoginViewModel();
        loginView = new LoginView(loginViewModel);

        cardPanel.add(loginView, LoginViewModel.VIEW_NAME);

        return this;
    }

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
                completeController,quitController, playMusicController,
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

    public AppBuilder addCompleteTaskUseCase() {
        final CompleteTaskOutputBoundary outputBoundary = new CompleteTaskPresenter(addTaskViewModel);
        final CompleteTaskInputBoundary interactor =
                new CompleteTaskInteractor(
                        userDataAccessObject,
                        userDataAccessObject,
                        outputBoundary);
        addTaskView.setCompleteTaskController(new CompleteTaskController(interactor));
        return this;
    }

    public AppBuilder addShopView() {
        shopViewModel = new ShopViewModel();
        shopView = new ShopView(shopViewModel);

        homeView.setShopAction(() -> {

            User currentUser = userDataAccessObject.getCurrentUser();

            if (currentUser == null) {
                return;
            }

            Avatar currentAvatar = currentUser.getCharacter().getWardrobe().getCurrentAvatar();
            List<Avatar> purchasedAvatars = currentUser.getCharacter().getWardrobe().getPurchasedAvatars();
            List<Avatar> unpurchasedAvatars = currentUser.getCharacter().getWardrobe().getUnpurchasedAvatars();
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

    public AppBuilder addEquipAvatarUseCase() {

        final EquipAvatarOutputBoundary outputBoundary =
                new EquipAvatarPresenter(shopViewModel);

        final EquipAvatarUserDataAccessInterface equipAvatarDAO =
                userDataAccessObject;

        final EquipAvatarInputBoundary interactor = new EquipAvatarInteractor(equipAvatarDAO, outputBoundary);

        final EquipAvatarController controller = new EquipAvatarController(interactor);

        shopView.setEquipAvatarController(controller);

        return this;
    }

    public AppBuilder addPurchaseAvatarUseCase() {

        final PurchaseAvatarOutputBoundary outputBoundary =
                new PurchaseAvatarPresenter(shopViewModel);

        final PurchaseAvatarUserDataAccessInterface purchaseAvatarDAO = userDataAccessObject;

        final PurchaseAvatarInputBoundary interactor = new PurchaseAvatarInteractor(purchaseAvatarDAO, outputBoundary);

        final PurchaseAvatarController controller = new PurchaseAvatarController(interactor);

        shopView.setPurchaseAvatarController(controller);

        return this;
    }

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

    public AppBuilder addSortTasksUseCase() {
        final SortTasksOutputBoundary outputBoundary = new SortTasksPresenter(addTaskViewModel);
        final SortTasksInputBoundary interactor =
                new SortTasksInteractor(
                        userDataAccessObject, outputBoundary);
        addTaskView.setSortTasksController(new SortTasksController(interactor));
        return this;
    }

    public JFrame build() {
        final JFrame application = new JFrame("StudyQuest");
        application.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        application.add(cardPanel);
//        cardLayout.show(cardPanel, HomeView.VIEW_NAME);
        cardLayout.show(cardPanel, LoginViewModel.VIEW_NAME);
        return application;
    }
}