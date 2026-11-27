
package com.example;

import javafx.application.Application;
import javafx.beans.binding.Bindings;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class ReactiveFormApp extends Application {

    @Override
    public void start(Stage stage) {

        TextField nameField = new TextField();
        TextField emailField = new TextField();
        TextArea bioArea = new TextArea();
        bioArea.setPrefRowCount(3);

        Label charCount = new Label();
        Label preview = new Label();

        charCount.textProperty().bind(
            Bindings.concat("Characters: ", bioArea.textProperty().length(), "/150")
        );

        preview.textProperty().bind(
            Bindings.concat("Name: ", nameField.textProperty(),
                "\nEmail: ", emailField.textProperty(),
                "\nBio: ", bioArea.textProperty())
        );

        Button submitButton = new Button("Register");

        
submitButton.disableProperty().bind(
    nameField.textProperty().isEmpty()
        .or(emailField.textProperty().isEmpty())
        .or(Bindings.createBooleanBinding(
            () -> !emailField.getText().contains("@"),
            emailField.textProperty()
        ))
        .or(bioArea.textProperty().length().greaterThan(150))
);

        submitButton.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Registration");
            alert.setHeaderText("Registration Successful");
            alert.setContentText("Welcome, " + nameField.getText() + "!");
            alert.showAndWait();
        });

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(10);
        grid.setVgap(10);

        grid.add(new Label("Name:"), 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(new Label("Email:"), 0, 1);
        grid.add(emailField, 1, 1);
        grid.add(new Label("Bio:"), 0, 2);
        grid.add(bioArea, 1, 2);
        grid.add(charCount, 1, 3);
        grid.add(preview, 1, 4);
        grid.add(submitButton, 1, 5);

        stage.setTitle("Reactive Registration Form");
        stage.setScene(new Scene(grid, 500, 400));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

