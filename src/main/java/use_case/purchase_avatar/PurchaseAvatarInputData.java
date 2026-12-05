package use_case.purchase_avatar;


/**
 * The Input Data for the PurchaseAvatar Use Case.
 */
public class PurchaseAvatarInputData {

    private final String avatarName;

    public PurchaseAvatarInputData(String avatarName) {
        this.avatarName = avatarName;
    }

    public String getAvatarName() {
        return avatarName;
    }

}
