package interface_adapter.view_shop;

import entity.Avatar;
import entity.Wardrobe;

import java.util.List;

/**
 * The State information representing the logged-in user.
 */
public class ShopState {
    private Avatar currentAvatar;
    private List<Avatar> purchasedAvatars;
    private List<Avatar> unpurchasedAvatars;
    private String error = "";
    private String equipAvatarError;

    public ShopState(ShopState copy) {
        currentAvatar = copy.currentAvatar;
        purchasedAvatars = copy.purchasedAvatars;
        unpurchasedAvatars = copy.unpurchasedAvatars;
        error = copy.error;
        equipAvatarError = copy.equipAvatarError;
    }

    public ShopState() {}

    public void setCurrentAvatar(Avatar currentAvatar){
        this.currentAvatar = currentAvatar;
    }

    public Avatar getCurrentAvatar(){
        return currentAvatar;
    }

    public void setPurchasedAvatars(List<Avatar> purchasedAvatars){
        this.purchasedAvatars = purchasedAvatars;
    }

    public void setUnpurchasedAvatars(List<Avatar> unpurchasedAvatars){
        this.unpurchasedAvatars = unpurchasedAvatars;
    }


    public void setError(String error) {
        this.error = error;
    }

    public String getError() {
        return error;
    }

    public void setEquipAvatarError(String equipAvatarError) {
        this.equipAvatarError = equipAvatarError;
    }

    public String getEquipAvatarError() {
        return equipAvatarError;
    }
}