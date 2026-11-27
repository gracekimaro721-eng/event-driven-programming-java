
package com.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class UnidirectionalDemo extends Application {

    @Override
    public void start(Stage stage) {

        TextField nameField = new TextField();
        nameField.setPromptText("Enter your name");

        Label welcomeLabel = new Label();

        welcomeLabel.textProperty().bind(
            nameField.textProperty().concat(", welcome!")
        );

        VBox root = new VBox(15, nameField, welcomeLabel);
        root.setStyle("-fx-padding: 20;");

        stage.setTitle("Unidirectional Binding Demo");
        stage.setScene(new Scene(root, 350, 150));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

