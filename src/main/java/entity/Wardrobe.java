package entity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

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

    public static Wardrobe fromStoredState(
            String currentAvatarName,
            List<String> purchasedNames,
            List<String> unpurchasedNames) {

        Wardrobe wardrobe = new Wardrobe();

        Map<String, Avatar> availableAvatars = new HashMap<>();

        for (Avatar avatar : wardrobe.getPurchasedAvatars()) {
            availableAvatars.put(avatar.getAvatarName(), avatar);
        }

        for (Avatar avatar : wardrobe.getUnpurchasedAvatars()) {
            availableAvatars.put(avatar.getAvatarName(), avatar);
        }

        wardrobe.purchasedAvatars = restoreAvatars(
                purchasedNames, availableAvatars);

        wardrobe.unpurchasedAvatars = restoreAvatars(
                unpurchasedNames, availableAvatars);

        if (!availableAvatars.isEmpty()) {
            throw new IllegalArgumentException(
                    "Missing avatars in stored wardrobe.");
        }

        Avatar currentAvatar =
                wardrobe.getAvatar(currentAvatarName);

        if (currentAvatar == null) {
            throw new IllegalArgumentException(
                    "Current avatar is not owned by the user.");
        }

        wardrobe.equipAvatar(currentAvatar);

        return wardrobe;
    }

    private static List<Avatar> restoreAvatars(
            List<String> avatarNames,
            Map<String, Avatar> availableAvatars) {

        List<Avatar> avatars = new ArrayList<>();

        for (String name : avatarNames) {
            Avatar avatar = availableAvatars.remove(name);

            if (avatar == null) {
                throw new IllegalArgumentException(
                        "Unknown or duplicate avatar: " + name);
            }

            avatars.add(avatar);
        }

        return avatars;
    }

}