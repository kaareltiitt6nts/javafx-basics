package com.kaareltiitt6nts.javafxbasic;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class BorderPaneApplication extends Application {
    public TextArea CreateTextArea() {
        TextArea textArea = new TextArea();
        textArea.setPromptText("Tekstiala...");

        return textArea;
    }

    public HBox CreateBottomBar() {
        HBox hBox = new HBox();
        hBox.setSpacing(10);
        hBox.setPadding(new Insets(10));

        Label label1 = new Label("Letters: 0");
        label1.setId("lettersLabel");
        Label label2 = new Label("Words: 0");
        label2.setId("wordsLabel");
        Label label3 = new Label("Longest word:");
        label3.setId("longestWordLabel");

        hBox.getChildren().addAll(label1, label2, label3);

        return hBox;
    }

    public void start(Stage stage) throws Exception {
        BorderPane borderPane = new BorderPane();

        borderPane.setBottom(CreateBottomBar());
        borderPane.setCenter(CreateTextArea());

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
