
package com.university;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class StudentController {

    @FXML private TextField regField;
    @FXML private TextField firstNameField;
    @FXML private TextField lastNameField;
    @FXML private TableView<Student> studentTable;
    @FXML private TableColumn<Student, String> colReg;
    @FXML private TableColumn<Student, String> colFirst;
    @FXML private TableColumn<Student, String> colLast;
    @FXML private Label statusLabel;
    @FXML private Button saveButton;

    private final ObservableList<Student> studentList =
            FXCollections.observableArrayList();

    private final BooleanProperty saving =
            new SimpleBooleanProperty(false);

    @FXML
    public void initialize() {
        colReg.setCellValueFactory(
                data -> data.getValue().regNumberProperty());
        colFirst.setCellValueFactory(
                data -> data.getValue().firstNameProperty());
        colLast.setCellValueFactory(
                data -> data.getValue().lastNameProperty());

        studentTable.setItems(studentList);

        saveButton.disableProperty().bind(
                regField.textProperty().isEmpty()
                .or(firstNameField.textProperty().isEmpty())
                .or(lastNameField.textProperty().isEmpty())
                .or(saving)
        );

        loadStudents();
    }

    @FXML
    private void handleSaveStudent() {
        String reg = regField.getText().trim();
        String first = firstNameField.getText().trim();
        String last = lastNameField.getText().trim();

        if (reg.isEmpty() || first.isEmpty() || last.isEmpty()) {
            return;
        }

        Task<Void> saveTask = new Task<>() {
            @Override
            protected Void call() throws Exception {
                String sql = "INSERT INTO students "
                        + "(registration_number, first_name, last_name, email) "
                        + "VALUES (?, ?, ?, ?)";

                try (Connection conn = DatabaseUtil.getConnection();
                     PreparedStatement stmt = conn.prepareStatement(sql)) {

                    stmt.setString(1, reg);
                    stmt.setString(2, first);
                    stmt.setString(3, last);
                    stmt.setString(4, reg + "@university.edu");

                    stmt.executeUpdate();
                }

                return null;
            }
        };

        saving.set(true);

        saveTask.setOnSucceeded(e -> {
            statusLabel.setText("Student saved successfully!");
            regField.clear();
            firstNameField.clear();
            lastNameField.clear();
            saving.set(false);
            loadStudents();
        });

        saveTask.setOnFailed(e -> {
            statusLabel.setText(
                    "Save failed: " + saveTask.getException().getMessage());
            saving.set(false);
        });

        Thread thread = new Thread(saveTask);
        thread.setDaemon(true);
        thread.start();
    }

    private void loadStudents() {
        LoadStudentsTask task = new LoadStudentsTask();

        task.setOnSucceeded(e -> {
            studentList.setAll(task.getValue());
            statusLabel.setText(
                    "Loaded " + studentList.size() + " students.");
        });

        task.setOnFailed(e ->
                statusLabel.setText(
                        "Load failed: " + task.getException().getMessage()));

        Thread thread = new Thread(task);
        thread.setDaemon(true);
        thread.start();
    }
}
