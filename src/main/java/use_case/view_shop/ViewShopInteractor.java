package use_case.view_shop;

import entity.Avatar;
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
        Wardrobe wardrobe = viewShopDataAccess.getCurrentWardrobe();

        if (wardrobe == null) {
            // TODO: change what this failview tells the user
            outputBoundary.prepareFailView("Wardrobe not made.");
            return;
        }

        Avatar currentAvatar = wardrobe.getCurrentAvatar();
        List<Avatar> purchasedAvatars = wardrobe.getPurchasedAvatars();
        List<Avatar> unpurchasedAvatars = wardrobe.getUnpurchasedAvatars();

        ViewShopOutputData outputData = new ViewShopOutputData(currentAvatar, purchasedAvatars, unpurchasedAvatars);

        outputBoundary.prepareSuccessView(outputData);
    }
}

