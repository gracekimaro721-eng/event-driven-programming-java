
package com.example;

import javafx.application.Application;
import javafx.concurrent.Service;
import javafx.concurrent.Task;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ServiceDemo extends Application {

    private class DataSyncService extends Service<String> {

        @Override
        protected Task<String> createTask() {
            return new Task<>() {
                @Override
                protected String call() throws Exception {
                    for (int i = 0; i <= 10; i++) {
                        if (isCancelled()) {
                            break;
                        }

                        Thread.sleep(500);
                        updateProgress(i, 10);
                    }

                    return "Data Synced Successfully!";
                }
            };
        }
    }

    @Override
    public void start(Stage stage) {
        DataSyncService syncService = new DataSyncService();

        Label statusLabel = new Label("Ready to sync");
        ProgressIndicator spinner = new ProgressIndicator();
        Button syncButton = new Button("Start Sync");
        Button cancelButton = new Button("Cancel");

        spinner.setVisible(false);
        cancelButton.setDisable(true);

        syncButton.setOnAction(event -> {
            statusLabel.setText("Syncing...");
            spinner.setVisible(true);
            syncButton.setDisable(true);
            cancelButton.setDisable(false);
            syncService.restart();
        });

        cancelButton.setOnAction(event -> {
            syncService.cancel();
            statusLabel.setText("Sync Cancelled");
            spinner.setVisible(false);
            syncButton.setDisable(false);
            cancelButton.setDisable(true);
        });

        syncService.setOnSucceeded(event -> {
            statusLabel.setText(syncService.getValue());
            spinner.setVisible(false);
            syncButton.setDisable(false);
            cancelButton.setDisable(true);
        });

        syncService.setOnFailed(event -> {
            statusLabel.setText("Sync Failed");
            spinner.setVisible(false);
            syncButton.setDisable(false);
            cancelButton.setDisable(true);
        });

        syncService.setOnCancelled(event -> {
            spinner.setVisible(false);
            syncButton.setDisable(false);
            cancelButton.setDisable(true);
        });

        VBox root = new VBox(15, statusLabel, spinner, syncButton, cancelButton);
        Scene scene = new Scene(root, 350, 250);

        stage.setTitle("JavaFX Service Demo");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

