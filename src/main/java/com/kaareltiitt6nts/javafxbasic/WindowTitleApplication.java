package com.kaareltiitt6nts.javafxbasic;

import javafx.application.Application;
import javafx.stage.Stage;

public class WindowTitleApplication extends Application {
    public void start(Stage stage) throws Exception {
        Parameters params = getParameters();
        String windowTitle = params.getNamed().get("title");

        stage.setTitle(windowTitle);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
