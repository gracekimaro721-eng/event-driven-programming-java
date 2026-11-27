
package com.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CustomEventDemo extends Application {

    @Override
    public void start(Stage stage) {
        TextField username = new TextField();
        username.setPromptText("Enter username");

        Button login = new Button("Login");
        Label status = new Label("Please log in.");

        VBox root = new VBox(15, username, login, status);
        root.setStyle("-fx-padding: 20; -fx-alignment: center;");

        login.setOnAction(e -> {
            String name = username.getText().trim();

            if (!name.isEmpty()) {
                root.fireEvent(new LoginSuccessEvent(name));
            } else {
                status.setText("Username cannot be empty.");
            }
        });

        root.addEventHandler(LoginSuccessEvent.LOGIN_SUCCESS, event -> {
            System.out.println("Custom Event Received! User logged in: "
                    + event.getUsername());

            status.setText("Welcome back, " + event.getUsername() + "!");
            username.clear();
        });

        stage.setTitle("Custom Event Demo");
        stage.setScene(new Scene(root, 400, 300));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
