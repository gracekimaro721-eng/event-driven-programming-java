
package com.example;

import javafx.application.Application;
import javafx.concurrent.Task;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ProgressDemo extends Application {

    @Override
    public void start(Stage stage) {
        Label statusLabel = new Label("Ready");
        ProgressBar progressBar = new ProgressBar(0);
        Button startButton = new Button("Start Download");

        progressBar.setPrefWidth(250);

        startButton.setOnAction(event -> {
            startButton.setDisable(true);

            Task<Void> task = new Task<>() {
                @Override
                protected Void call() throws Exception {
                    for (int i = 0; i <= 100; i++) {
                        if (isCancelled()) {
                            break;
                        }

                        updateProgress(i, 100);
                        updateMessage("Downloading... " + i + "%");
                        Thread.sleep(50);
                    }
                    return null;
                }
            };

            progressBar.progressProperty().bind(task.progressProperty());
            statusLabel.textProperty().bind(task.messageProperty());

            task.setOnSucceeded(e -> {
                statusLabel.textProperty().unbind();
                statusLabel.setText("Download Complete!");
                startButton.setDisable(false);
            });

            task.setOnFailed(e -> {
                statusLabel.textProperty().unbind();
                statusLabel.setText("Download Failed!");
                startButton.setDisable(false);
            });

            Thread thread = new Thread(task);
            thread.setDaemon(true);
            thread.start();
        });

        VBox root = new VBox(15, statusLabel, progressBar, startButton);
        Scene scene = new Scene(root, 350, 180);

        stage.setTitle("Progress Demo");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

