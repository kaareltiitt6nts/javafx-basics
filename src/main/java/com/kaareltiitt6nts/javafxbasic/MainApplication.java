package com.kaareltiitt6nts.javafxbasic;

import javafx.application.Application;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class MainApplication extends Application {

    public void start(Stage stage) throws Exception {
        int totalItems = 10;
        int colCount = 10;

        GridPane pane = new GridPane();
        pane.setVgap(12);
        pane.setHgap(12);
        pane.setAlignment(Pos.CENTER);

        for (int i = 0; i < 3; i++) {
            ColumnConstraints cc = new ColumnConstraints();
            cc.setPercentWidth(100.0 / 3); // ~33.3333%
            pane.getColumnConstraints().add(cc);
        }

        for (int i = 0; i < totalItems; i++) {
            Button button = new Button();
            button.setText(Integer.toString(i + 1));
            button.setOnAction(event -> {});
            button.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);

            int row = i % 3;
            int col = i / 3;

            if (i == totalItems - 1 && col != colCount - 1) {
                col = colCount / 2;
            }

            pane.add(button, row, col);
        }

        Scene scene = new Scene(pane, 512, 512);
        stage.setScene(scene);

        stage.setTitle("Hello World");
        stage.setResizable(true);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
