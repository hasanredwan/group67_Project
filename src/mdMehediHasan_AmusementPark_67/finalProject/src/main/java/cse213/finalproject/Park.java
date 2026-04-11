package cse213.finalproject;

public class Park {
    private Integer userId;
   private Integer pak;
   private Integer price;
   private Integer type;

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getPak() {
        return pak;
    }

    public void setPak(Integer pak) {
        this.pak = pak;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "Park{" +
                "userId=" + userId +
                ", pak=" + pak +
                ", price=" + price +
                ", type=" + type +
                '}';
    }
}
