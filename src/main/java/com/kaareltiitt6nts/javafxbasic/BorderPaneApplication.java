package com.kaareltiitt6nts.javafxbasic;

import javafx.application.Application;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;

public class BorderPaneApplication extends Application {

    public void start(Stage stage) throws Exception {
        BorderPane borderPane = new BorderPane();

        HBox bottomBar = new HBox();
        bottomBar.setSpacing(10);
        bottomBar.setPadding(new Insets(10));

        Label label1 = new Label("Letters: 0");
        Label label2 = new Label("Words: 0");
        Label label3 = new Label("Longest word:");

        bottomBar.getChildren().addAll(label1, label2, label3);

        TextArea textArea = new TextArea();
        textArea.setPromptText("Enter text...");

        textArea.setOnKeyReleased((KeyEvent keyEvent) -> {
            label1.setText("Letters: " + textArea.getLength());
            label2.setText("Words: " + textArea.getText().split(" ").length);
            label3.setText("Longest word: " + Arrays.stream(textArea.getText().split(" ")).sorted(new Comparator<String>() {
                public int compare(String a, String b) {
                    return a.length() + b.length();
                }
            }).toArray()[0]);
        });

        borderPane.setBottom(bottomBar);
        borderPane.setCenter(textArea);

        Scene scene = new Scene(borderPane, 512, 512);

        stage.setScene(scene);
        stage.setTitle("Hello World");
        stage.setResizable(true);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
