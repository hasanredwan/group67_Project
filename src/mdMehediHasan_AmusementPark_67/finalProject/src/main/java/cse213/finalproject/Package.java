package cse213.finalproject;

public class Package {
    private String packegeId;

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public String getPackegeId() {
        return packegeId;
    }

    public void setPackegeId(String packegeId) {
        this.packegeId = packegeId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    private String packageName;
    private String type;
    private String price;
    private String description;

    @Override
    public String toString() {
        return "Package{" +
                "packegeId='" + packegeId + '\'' +
                ", packageName='" + packageName + '\'' +
                ", type='" + type + '\'' +
                ", price='" + price + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
