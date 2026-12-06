package use_case.purchase_avatar;

import entity.Avatar;

import java.util.List;

/**
 * Output Data for the Purchase Avatar Use Case.
 */
public class PurchaseAvatarOutputData {

    private final List<Avatar> purchasedAvatars;
    private final List<Avatar> unpurchasedAvatars;
    private final int coins;

    public PurchaseAvatarOutputData(List<Avatar> purchasedAvatars, List<Avatar> unpurchasedAvatars, int coins) {
        this.purchasedAvatars = purchasedAvatars;
        this.unpurchasedAvatars = unpurchasedAvatars;
        this.coins = coins;
    }

    public List<Avatar> getPurchasedAvatars() {
        return purchasedAvatars;
    }

    public List<Avatar> getUnpurchasedAvatars() {
        return unpurchasedAvatars;
    }

    public int getCoins() { return coins;}
}
