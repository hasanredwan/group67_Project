package oopfinal.fantasykingdom;

import javafx.event.ActionEvent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class ViewVendorContractReportController
{
    @javafx.fxml.FXML
    private TableColumn<vendorContractReport,String> vendornameCol;
    @javafx.fxml.FXML
    private TableColumn<vendorContractReport,String> vendordetailsCol;
    @javafx.fxml.FXML
    private TableView<vendorContractReport> tableview;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void viewonaction(ActionEvent actionEvent) {


        FileInputStream fis = null;
        ObjectInputStream ois = null;

        try{
            File f = new File("vendorreport.bin");
            if(f.exists()) {
                fis = new FileInputStream(f);
            }
            else {

            }
            if (fis != null) ois =new ObjectInputStream(fis);

            tableview.getItems().clear();

            while (true) {
                tableview.getItems().add((vendorContractReport) ois.readObject());

            }


        }
        catch (Exception e) {
            try {
                if (ois != null) ois.close();
            }catch (Exception e2){

            }
        }



    }
}