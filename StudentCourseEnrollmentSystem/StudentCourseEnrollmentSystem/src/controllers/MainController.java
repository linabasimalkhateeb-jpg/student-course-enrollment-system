package controllers;

import dao.EnrollmentDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import models.Enrollment;

public class MainController {

    @FXML
    private TextField studentIdField;

    @FXML
    private TextField courseIdField;

    @FXML
    private DatePicker datePicker;

    @FXML
    private TableView<Enrollment> table;

    private EnrollmentDAO dao = new EnrollmentDAO();

    @FXML
    public void addEnrollment() {

        Enrollment enrollment = new Enrollment(
                Integer.parseInt(studentIdField.getText()),
                Integer.parseInt(courseIdField.getText()),
                datePicker.getValue()
        );

        dao.addEnrollment(enrollment);

        loadTable();
    }

    @FXML
    public void updateEnrollment() {

        Enrollment enrollment = new Enrollment(
                Integer.parseInt(studentIdField.getText()),
                Integer.parseInt(courseIdField.getText()),
                datePicker.getValue()
        );

        dao.updateEnrollment(enrollment);

        loadTable();
    }

    @FXML
    public void deleteEnrollment() {

        dao.deleteEnrollment(
                Integer.parseInt(studentIdField.getText()),
                Integer.parseInt(courseIdField.getText())
        );

        loadTable();
    }

    @FXML
    public void loadTable() {

        ObservableList<Enrollment> list =
                FXCollections.observableArrayList(dao.getAllEnrollments());

        table.setItems(list);
    }
}
