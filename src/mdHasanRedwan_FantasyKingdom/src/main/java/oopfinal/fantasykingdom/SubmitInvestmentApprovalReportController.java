package oopfinal.fantasykingdom;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class SubmitInvestmentApprovalReportController
{
    @javafx.fxml.FXML
    private TextField investmentnametextfield;
    @javafx.fxml.FXML
    private TextField detailstextfield;
    @javafx.fxml.FXML
    private Label investmentnametext;
    @javafx.fxml.FXML
    private Label investmentdetailstext;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void submitonAction(ActionEvent actionEvent) {

        String investmentname = investmentdetailstext.getText();
        String details = detailstextfield.getText();

        investmentreport i = new investmentreport(investmentname,details);







        try{
            File f = new File("InvestmentReport.bin");
            FileOutputStream fos;
            ObjectOutputStream oos;

            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);

            } else  {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(i);
            oos.close();


        } catch (Exception e) {
            e.printStackTrace();
        }


    }
}