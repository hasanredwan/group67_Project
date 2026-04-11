package cse213.finalproject;

public class FoodOrder {
    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getItemList() {
        return itemList;
    }

    public void setItemList(String itemList) {
        this.itemList = itemList;
    }

    public String getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(String totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    private String orderId;
    private String itemList;
    private String totalPrice;
    private String orderStatus;

    @Override
    public String toString() {
        return "FoodOrder{" +
                "orderId='" + orderId + '\'' +
                ", itemList='" + itemList + '\'' +
                ", totalPrice='" + totalPrice + '\'' +
                ", orderStatus='" + orderStatus + '\'' +
                '}';
    }
}
