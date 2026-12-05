package interface_adapter.view_shop;

import entity.Avatar;
import entity.Wardrobe;

import java.util.List;

/**
 * The State information representing the logged-in user.
 */
public class ShopState {
    private Avatar currentAvatar;
    private Avatar purchasedAvatar;
    private List<Avatar> purchasedAvatars;
    private List<Avatar> unpurchasedAvatars;
    private String error = "";
    private String equipAvatarError;
    private int coins;

    public ShopState(ShopState copy) {
        currentAvatar = copy.currentAvatar;
        purchasedAvatar = copy.purchasedAvatar;
        purchasedAvatars = copy.purchasedAvatars;
        unpurchasedAvatars = copy.unpurchasedAvatars;
        error = copy.error;
        equipAvatarError = copy.equipAvatarError;
        coins = copy.coins;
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

    public List<Avatar> getPurchasedAvatars(){
        return purchasedAvatars;
    }

    public void setUnpurchasedAvatars(List<Avatar> unpurchasedAvatars){
        this.unpurchasedAvatars = unpurchasedAvatars;
    }

    public List<Avatar> getUnpurchasedAvatars(){
        return unpurchasedAvatars;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getError() {
        return error;
    }

    public void setCoins(int coins){
        this.coins = coins;
    }

    public int getCoins(){
        return coins;
    }
}