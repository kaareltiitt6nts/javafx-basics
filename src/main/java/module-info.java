module com.kaareltiitt6nts.javafxbasic {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.kaareltiitt6nts.javafxbasic to javafx.fxml;
    exports com.kaareltiitt6nts.javafxbasic;
}