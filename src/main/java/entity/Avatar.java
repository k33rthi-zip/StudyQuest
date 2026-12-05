package entity;

public class Avatar {
    private String avatarName;
    private String imgPath;
    private int price;


    public Avatar(String avatarName, String imgPath, int price){
        // TODO: Create a database to store the corresponding image pathways and pricepoints for each avatar.
        this.avatarName = avatarName;
        this.imgPath = imgPath;
        this.price = price;
    }

    public String getAvatarName(){
        return avatarName;
    }

    public String getImgPath() { return imgPath;}

    public int getPrice(){
        return price;
    }
}
