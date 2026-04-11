package oopfinal.fantasykingdom;

import java.io.Serializable;

public class vendorContractReport implements Serializable {


    private  String vendorname;
    private  String details;


    public vendorContractReport(String vendorname, String details) {
        this.vendorname = vendorname;
        this.details = details;
    }

    public String getVendorname() {
        return vendorname;
    }

    public void setVendorname(String vendorname) {
        this.vendorname = vendorname;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }


    @Override
    public String toString() {
        return "Vendor Contact Report{" +
                "Vendor Name='" + vendorname + '\'' +
                ", details='" + details + '\'' +
                '}';
    }
}
