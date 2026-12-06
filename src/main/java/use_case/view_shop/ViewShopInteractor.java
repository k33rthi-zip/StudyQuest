package use_case.view_shop;

import entity.Avatar;
import entity.StudyCharacter;
import entity.User;
import entity.Wardrobe;

import java.util.List;

public class ViewShopInteractor implements ViewShopInputBoundary {

    private final ViewShopUserDataAccessInterface viewShopDataAccess;
    private final ViewShopOutputBoundary outputBoundary;

    public ViewShopInteractor(
            ViewShopUserDataAccessInterface userDataAccess,
            ViewShopOutputBoundary outputBoundary) {
        this.viewShopDataAccess = userDataAccess;
        this.outputBoundary = outputBoundary;
    }

    @Override
    public void execute() {
        StudyCharacter character = viewShopDataAccess.getCharacter();

        if (character == null) {
            outputBoundary.prepareFailView("No character found.");
            return;
        }

        Wardrobe wardrobe = character.getWardrobe();

        ViewShopOutputData outputData =
                new ViewShopOutputData(
                        wardrobe.getCurrentAvatar(),
                        wardrobe.getPurchasedAvatars(),
                        wardrobe.getUnpurchasedAvatars()
                );

        outputBoundary.prepareSuccessView(outputData);

    }
}

