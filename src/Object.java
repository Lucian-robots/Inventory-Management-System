public class Object {
    public String owner;
    public String object;
    public int price;
    // this is for borrowing stuff
    public Object(String tempName, String tempObject) {
        this.owner = tempName;
        this.object = tempObject;
    }
    // this is for business stuff
    public Object(String tempName, int tempPrice) {
        this.object = tempName;
        this.price = tempPrice;
    }
    public String getOwner() {
        return owner;
    }
    public String getObject() {
        return object;
    }
    public void changePrice(int tempPrice) {
        this.price = tempPrice;
    }
    public String toString() {
        return "Owner is " + owner + ", and they have the " + object;
    }
}
