package entity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A user's collection of avatars, split into purchased and unpurchased, with one equipped.
 */
public class Wardrobe {
  Avatar currentAvatar;
  List<Avatar> purchasedAvatars;
  List<Avatar> unpurchasedAvatars;

  /**
   * Constructs a Wardrobe with three purchased avatars and three unpurchased avatars.
   */
  public Wardrobe() {
    Avatar viv = new Avatar("Viv", "images/viv.jpg", 100);
    Avatar mike = new Avatar("Mike", "images/mike.jpg", 100);
    Avatar daisy = new Avatar("Daisy", "images/daisy.jpg", 100);

    Avatar otis = new Avatar("Otis", "images/otis.jpg", 100);
    Avatar june = new Avatar("June", "images/june.jpg", 100);
    Avatar rocco = new Avatar("Rocco", "images/rocco.jpg", 100);

    this.currentAvatar = viv;
    this.purchasedAvatars = new ArrayList<>(Arrays.asList(viv, mike, daisy));
    this.unpurchasedAvatars = new ArrayList<>(Arrays.asList(otis, june, rocco));
  }

  /**
   * Equips the given avatar.
   *
   * @param selectedAvatar the avatar to equip
   */
  public void equipAvatar(Avatar selectedAvatar) {
    this.currentAvatar = selectedAvatar;
  }

  public Avatar getCurrentAvatar() {
    return this.currentAvatar;
  }

  public List<Avatar> getPurchasedAvatars() {
    return this.purchasedAvatars;
  }

  public List<Avatar> getUnpurchasedAvatars() {
    return this.unpurchasedAvatars;
  }

  /**
   * Moves the avatar with the selected avatar's name from unpurchased to purchased.
   *
   * @param selectedAvatar the avatar to purchase
   */
  public void purchaseAvatar(Avatar selectedAvatar) {
    for (int i = 0; i < unpurchasedAvatars.size(); i++) {
      if (unpurchasedAvatars.get(i).getAvatarName() == selectedAvatar.getAvatarName()) {
        purchasedAvatars.add(unpurchasedAvatars.get(i));
        unpurchasedAvatars.remove(i);
      }
    }
  }

  /**
   * Finds a purchased avatar by name.
   *
   * @param avatarName the name of the avatar
   * @return the matching purchased avatar, or null if there is none
   */
  public Avatar getPurchasedAvatar(String avatarName) {
    for (Avatar avatar : purchasedAvatars) {
      if (avatar.getAvatarName().equals(avatarName)) {
        return avatar;
      }
    }

    return null;
  }

  /**
   * Finds an unpurchased avatar by name.
   *
   * @param avatarName the name of the avatar
   * @return the matching unpurchased avatar, or null if there is none
   */
  public Avatar getUnpurchasedAvatar(String avatarName) {
    for (Avatar avatar : unpurchasedAvatars) {
      if (avatar.getAvatarName().equals(avatarName)) {
        return avatar;
      }
    }

    return null;
  }

  /**
   * Rebuilds a Wardrobe from the stored avatar names.
   *
   * @param purchasedNames   the names of the purchased avatars
   * @param unpurchasedNames the names of the unpurchased avatars
   * @return the restored wardrobe
   * @throws IllegalArgumentException if an avatar is unknown, duplicated or missing
   */
  public static Wardrobe fromStoredState(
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

    Avatar currentAvatar = wardrobe.getCurrentAvatar();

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