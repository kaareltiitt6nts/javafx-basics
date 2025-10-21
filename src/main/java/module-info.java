module com.kaareltiitt6nts.javafxbasic {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.kaareltiitt6nts.javafxbasic to javafx.fxml;
    exports com.kaareltiitt6nts.javafxbasic;
}