
package com.example;

import javafx.application.Application;
import javafx.beans.InvalidationListener;
import javafx.beans.value.ChangeListener;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ListenerDemo extends Application {

    @Override
    public void start(Stage stage) {

        Person person = new Person();

        person.nameProperty().addListener(
            (InvalidationListener) observable ->
                System.out.println("Name property invalidated")
        );

        person.nameProperty().addListener(
            (ChangeListener<String>) (observable, oldValue, newValue) ->
                System.out.println("Name changed from " + oldValue + " to " + newValue)
        );

        person.setName("Alice");
        person.setName("Bob");
        person.setName("Bob");

        Label label = new Label("Check the terminal for listener output.");

        VBox root = new VBox(10, label);
        root.setStyle("-fx-padding: 20;");

        stage.setScene(new Scene(root, 350, 120));
        stage.setTitle("JavaFX Listener Demo");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

