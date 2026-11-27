
package com.example;

import javafx.application.Application;
import javafx.concurrent.Task;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TaskDemo extends Application {

    @Override
    public void start(Stage stage) {
        Label statusLabel = new Label("Ready");
        Button startButton = new Button("Start Background Task");

        startButton.setOnAction(event -> {
            startButton.setDisable(true);
            statusLabel.setText("Processing in background...");

            Task<Void> task = new Task<>() {
                @Override
                protected Void call() throws Exception {
                    Thread.sleep(5000);
                    return null;
                }
            };

            task.setOnSucceeded(e -> {
                statusLabel.setText("Done!");
                startButton.setDisable(false);
            });

            task.setOnFailed(e -> {
                statusLabel.setText("Task failed!");
                startButton.setDisable(false);
            });

            Thread thread = new Thread(task);
            thread.setDaemon(true);
            thread.start();
        });

        VBox root = new VBox(15, statusLabel, startButton);
        Scene scene = new Scene(root, 350, 150);

        stage.setTitle("JavaFX Task Demo");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
