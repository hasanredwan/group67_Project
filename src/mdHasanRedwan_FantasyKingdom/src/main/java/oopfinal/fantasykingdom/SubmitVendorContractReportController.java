package oopfinal.fantasykingdom;

import javafx.event.ActionEvent;
import javafx.scene.control.TextField;

import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class SubmitVendorContractReportController
{

    @javafx.fxml.FXML
    private TextField vendordetailstextfield;
    @javafx.fxml.FXML
    private TextField vendornametextfield;

    @javafx.fxml.FXML
    public void initialize() {
    }




    @javafx.fxml.FXML
    public void submitonAction(ActionEvent actionEvent) {

        String vendordetails = vendordetailstextfield.getText();
        String vendorname = vendornametextfield.getText();

        vendorContractReport v = new vendorContractReport(vendorname,vendordetails);







        try{
            File f = new File("vendorreport.bin");
            FileOutputStream fos;
            ObjectOutputStream oos;

            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);

            } else  {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(v);
            oos.close();


        } catch (Exception e) {
            e.printStackTrace();
        }




    }


}