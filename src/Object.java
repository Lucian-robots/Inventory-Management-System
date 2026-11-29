public class Object {
    public String owner;
    public String object;
    public int price;
    public String status;
    // this is for borrowing stuff
    public Object(String tempName, String tempObject, String status) {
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
    public String getStatus() {
        return status;
    }
    public void editStstus(String tempStatus) {
        this.status = tempStatus;
    }
    public void changePrice(int tempPrice) {
        this.price = tempPrice;
    }
    @Override
    public String toString() {
        if (!(price > 0)) {
            return "Owner is: " + owner + ", and they have the: " + object;
        }
        else {
            return "Price is: " + price + " and the product is: " + object;
        }
    }

}
