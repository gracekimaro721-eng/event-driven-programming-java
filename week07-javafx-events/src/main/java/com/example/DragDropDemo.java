
package com.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class DragDropDemo extends Application {

    @Override
    public void start(Stage stage) {
        Label item = new Label("Drag Me");
        item.setStyle("-fx-background-color: orange; -fx-padding: 10;");

        Rectangle dropZone = new Rectangle(200, 100, Color.LIGHTGRAY);
        dropZone.setStroke(Color.GRAY);

        Label result = new Label("Drop Here!");

        item.setOnDragDetected(e -> {
            Dragboard db = item.startDragAndDrop(TransferMode.MOVE);
            ClipboardContent content = new ClipboardContent();
            content.putString(item.getText());
            db.setContent(content);
            e.consume();
        });

        dropZone.setOnDragOver(e -> {
            if (e.getGestureSource() != dropZone
                    && e.getDragboard().hasString()) {
                e.acceptTransferModes(TransferMode.MOVE);
            }
            e.consume();
        });

        dropZone.setOnDragEntered(e -> {
            if (e.getDragboard().hasString()) {
                dropZone.setFill(Color.LIGHTGREEN);
            }
        });

        dropZone.setOnDragExited(e -> dropZone.setFill(Color.LIGHTGRAY));

        dropZone.setOnDragDropped(e -> {
            Dragboard db = e.getDragboard();
            boolean success = false;

            if (db.hasString()) {
                result.setText("Dropped: " + db.getString());
                item.setDisable(true);
                success = true;
            }

            e.setDropCompleted(success);
            e.consume();
        });

        VBox root = new VBox(25, item, dropZone, result);
        root.setStyle("-fx-padding: 30; -fx-alignment: center;");

        stage.setTitle("Drag and Drop Demo");
        stage.setScene(new Scene(root, 400, 300));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

