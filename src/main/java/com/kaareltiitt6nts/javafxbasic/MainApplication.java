package com.kaareltiitt6nts.javafxbasic;

import javafx.application.Application;
import javafx.stage.Stage;

public class MainApplication extends Application {

    public void start(Stage stage) throws Exception {
        stage.setTitle("Hello World");
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
