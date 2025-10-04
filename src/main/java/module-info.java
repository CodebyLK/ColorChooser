module com.csc325.colorchooser {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.csc325.colorchooser to javafx.fxml;
    exports com.csc325.colorchooser;
}