package entity;

/**
 * An avatar that a character can wear, with its image and its price in coins.
 */
public class Avatar {
  private String avatarName;
  private String imgPath;
  private int price;

  /**
   * Constructs an Avatar.
   *
   * @param avatarName the name of the avatar
   * @param imgPath    the path of the avatar's image
   * @param price      the price of the avatar in coins
   */
  public Avatar(String avatarName, String imgPath, int price) {
    this.avatarName = avatarName;
    this.imgPath = imgPath;
    this.price = price;
  }

  public String getAvatarName() {
    return avatarName;
  }

  public String getImgPath() {
    return imgPath;
  }

  public int getPrice() {
    return price;
  }
}