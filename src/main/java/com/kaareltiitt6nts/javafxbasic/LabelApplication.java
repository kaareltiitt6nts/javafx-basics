package com.kaareltiitt6nts.javafxbasic;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class LabelApplication extends Application {

    public Pane ButtonAndLabel() {
        Button button = new Button("hello world button.");
        Label label = new Label("Hello World!");

        FlowPane flowPane = new FlowPane(Orientation.HORIZONTAL);
        flowPane.setPadding(new Insets(15f));
        flowPane.setHgap(10f);

        flowPane.getChildren().add(button);
        flowPane.getChildren().add(label);

        return flowPane;
    }

    public Pane TextInputField() {
        TextField textField = new TextField();
        textField.setPromptText("Enter your name");

        Button button = new Button("Submit");

        FlowPane flowPane = new FlowPane(Orientation.HORIZONTAL);
        flowPane.setPadding(new Insets(15f));
        flowPane.setHgap(10f);

        flowPane.getChildren().add(textField);
        flowPane.getChildren().add(button);

        return flowPane;
    }

    public void start(Stage stage) throws Exception {
        FlowPane flowPane = new FlowPane(Orientation.VERTICAL);
        flowPane.setPadding(new Insets(15f));
        flowPane.setVgap(10f);

        flowPane.getChildren().add(ButtonAndLabel());
        flowPane.getChildren().add(TextInputField());

        Scene scene = new Scene(flowPane);

        stage.setScene(scene);
        stage.setTitle("Hello World");
        stage.setResizable(true);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
