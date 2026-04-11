package oopfinal.fantasykingdom;

import javafx.event.ActionEvent;
import javafx.scene.control.TextField;

import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class SubmitBudgetReportController
{
    @javafx.fxml.FXML
    private TextField amounttextfield;
    @javafx.fxml.FXML
    private TextField detailstextfield;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void submitonAction(ActionEvent actionEvent) {

            Integer amount = Integer.valueOf(amounttextfield.getText());
            String details = detailstextfield.getText();


            budgetreport b = new budgetreport(amount,details);


        try{
            File f = new File("BudgetReport.bin");
            FileOutputStream fos;
            ObjectOutputStream oos;

            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);

            } else  {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(b);
            oos.close();
        }
        catch (Exception e) {
            e.printStackTrace();
        }

    }
}