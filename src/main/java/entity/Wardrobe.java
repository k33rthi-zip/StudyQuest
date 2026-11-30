package entity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Wardrobe {
    Avatar currentAvatar;
    List<Avatar> purchasedAvatars;
    List<Avatar> unpurchasedAvatars;

    public Wardrobe(){
        Avatar avatarA = new Avatar("avatarA", "../../../images/avatarA.png", 1);
        Avatar avatarB = new Avatar("avatarB", "../../../images/avatarB.png", 1);
        Avatar avatarC = new Avatar("avatarC", "../../../images/avatarC.png", 1);
        this.currentAvatar = avatarA;
        this.purchasedAvatars = Arrays.asList(avatarA, avatarB, avatarC);
        this.unpurchasedAvatars = new ArrayList<>();
    }

    public void equipAvatar(Avatar selectedAvatar){
        this.currentAvatar = selectedAvatar;
    }

    public Avatar getCurrentAvatar(){
        return this.currentAvatar;
    }

    public List<Avatar> getPurchasedAvatars(){
        return this.purchasedAvatars;
    }

    public List<Avatar> getUnpurchasedAvatars(){
        return this.unpurchasedAvatars;
    }

    public Avatar getAvatar(String avatarName) {
        for (Avatar avatar : purchasedAvatars) {
            if (avatar.getAvatarName().equals(avatarName)) {
                return avatar;
            }
        }

        return null;
    }

}