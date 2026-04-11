module cse213.finalproject {
    requires javafx.controls;
    requires javafx.fxml;


    opens cse213.finalproject to javafx.fxml;
    exports cse213.finalproject;
}