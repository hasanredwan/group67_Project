package oopfinal.fantasykingdom;

import java.io.Serializable;

public class investmentreport implements Serializable {

    private String name;
    private String details;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public investmentreport(String name, String details) {
        this.name = name;
        this.details = details;
    }

    @Override
    public String toString() {
        return "Investment Report{" +
                "name='" + name + '\'' +
                ", details='" + details + '\'' +
                '}';
    }
}
