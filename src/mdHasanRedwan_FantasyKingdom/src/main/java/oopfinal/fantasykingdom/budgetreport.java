package oopfinal.fantasykingdom;

import java.io.Serializable;

public class budgetreport implements Serializable {
    private Integer amount;
    private String details;

    public budgetreport(Integer amount, String details) {
        this.amount = amount;
        this.details = details;
    }


    public Integer getAmount() {
        return amount;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    @Override
    public String toString() {
        return "Budget Report{" +
                "amount=" + amount +
                ", details='" + details + '\'' +
                '}';
    }
}
