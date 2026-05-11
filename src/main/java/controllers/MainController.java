package controllers;

import dao.EnrollmentDAO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import models.Enrollment;

import java.time.LocalDate;

public class MainController {

    @FXML
    private TextField studentIdField;

    @FXML
    private TextField courseIdField;

    @FXML
    private DatePicker datePicker;

    @FXML
    private TableView<Enrollment> table;

    @FXML
    private TableColumn<Enrollment, Integer> studentIdColumn;

    @FXML
    private TableColumn<Enrollment, Integer> courseIdColumn;

    @FXML
    private TableColumn<Enrollment, LocalDate> dateColumn;

    private final EnrollmentDAO dao = new EnrollmentDAO();

    @FXML
    public void initialize() {
        studentIdColumn.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        courseIdColumn.setCellValueFactory(new PropertyValueFactory<>("courseId"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("enrollmentDate"));
        loadTable();
    }

    @FXML
    public void addEnrollment() {
        Enrollment enrollment = readEnrollmentFromForm();
        if (enrollment == null) return;

        boolean added = dao.addEnrollment(enrollment);

        if (added) {
            showAlert(Alert.AlertType.INFORMATION, "Success", "Enrollment added successfully.");
            clearFields();
        } else {
            showAlert(Alert.AlertType.WARNING, "Duplicate", "This student is already enrolled in this course.");
        }

        loadTable();
    }

    @FXML
    public void updateEnrollment() {
        Enrollment enrollment = readEnrollmentFromForm();
        if (enrollment == null) return;

        boolean updated = dao.updateEnrollment(enrollment);

        if (updated) {
            showAlert(Alert.AlertType.INFORMATION, "Success", "Enrollment updated successfully.");
            clearFields();
        } else {
            showAlert(Alert.AlertType.WARNING, "Not Found", "Enrollment was not found.");
        }

        loadTable();
    }

    @FXML
    public void deleteEnrollment() {
        try {
            int studentId = Integer.parseInt(studentIdField.getText().trim());
            int courseId = Integer.parseInt(courseIdField.getText().trim());

            boolean deleted = dao.deleteEnrollment(studentId, courseId);

            if (deleted) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "Enrollment deleted successfully.");
                clearFields();
            } else {
                showAlert(Alert.AlertType.WARNING, "Not Found", "Enrollment was not found.");
            }

            loadTable();
        } catch (NumberFormatException ex) {
            showAlert(Alert.AlertType.ERROR, "Invalid Input", "Student ID and Course ID must be numbers.");
        }
    }

    @FXML
    public void loadTable() {
        table.setItems(FXCollections.observableArrayList(dao.getAllEnrollments()));
    }

    private Enrollment readEnrollmentFromForm() {
        try {
            int studentId = Integer.parseInt(studentIdField.getText().trim());
            int courseId = Integer.parseInt(courseIdField.getText().trim());
            LocalDate date = datePicker.getValue();

            if (date == null) {
                showAlert(Alert.AlertType.ERROR, "Invalid Input", "Please choose enrollment date.");
                return null;
            }

            return new Enrollment(studentId, courseId, date);
        } catch (NumberFormatException ex) {
            showAlert(Alert.AlertType.ERROR, "Invalid Input", "Student ID and Course ID must be numbers.");
            return null;
        }
    }

    private void clearFields() {
        studentIdField.clear();
        courseIdField.clear();
        datePicker.setValue(null);
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
