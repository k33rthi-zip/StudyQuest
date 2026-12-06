package use_case.view_shop;

import entity.Avatar;

import java.util.List;

public class ViewShopOutputData {
    private final Avatar currentAvatar;
    private final List<Avatar> purchasedAvatars;
    private final List<Avatar> unpurchasedAvatars;

    public ViewShopOutputData(Avatar currentAvatar, List<Avatar> purchasedAvatars,
                              List<Avatar> unpurchasedAvatars) {
        this.currentAvatar = currentAvatar;
        this.purchasedAvatars = purchasedAvatars;
        this.unpurchasedAvatars = unpurchasedAvatars;
    }

    public Avatar getCurrentAvatar() {
        return currentAvatar;
    }

    public List<Avatar> getPurchasedAvatars() {
        return purchasedAvatars;
    }

    public List<Avatar> getUnpurchasedAvatars() {
        return unpurchasedAvatars;
    }
}
