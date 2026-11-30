package entity;

public class Avatar {
    String avatarName;
    String shopImg;
    int price;


    public Avatar(String avatarName, String shopImg, int price){
        // TODO: Create a database to store the corresponding image pathways and pricepoints for each avatar.
        this.avatarName = avatarName;
        this.shopImg = shopImg;
        this.price = price;
    }

    public String getAvatarName(){
        return avatarName;
    }
}
