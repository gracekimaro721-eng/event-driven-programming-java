
package com.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class FreezeDemo extends Application {

    @Override
    public void start(Stage stage) {
        Label statusLabel = new Label("Ready");
        Button startButton = new Button("Start Heavy Task");

        startButton.setOnAction(event -> {
            statusLabel.setText("Processing...");

            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            statusLabel.setText("Done!");
        });

        VBox root = new VBox(15, statusLabel, startButton);
        Scene scene = new Scene(root, 300, 150);

        stage.setTitle("UI Freeze Demo");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
