import javafx.application.Application;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;

/*
 * Name: [Your Name]
 * Student Number: [Your Admission Number]
 * Date: 06/07/2026
 *
 * Question 4: JavaFX client. Looks up the remote StudentService,
 * calls getAllStudents(), and displays the results in a TableView.
 *
 * Run with: java --module-path <javafx-lib> --add-modules javafx.controls StudentClientApp <serverHost>
 */
public class StudentClientApp extends Application {

    // A small view-model wrapper so JavaFX's PropertyValueFactory (which expects
    // JavaFX-style properties/getters) can bind cleanly to each Student's fields.
    public static class StudentRow {
        private final SimpleIntegerProperty id;
        private final SimpleStringProperty name;
        private final SimpleStringProperty course;
        private final SimpleIntegerProperty score;
        private final SimpleStringProperty email;

        StudentRow(Student s) {
            this.id = new SimpleIntegerProperty(s.getId());
            this.name = new SimpleStringProperty(s.getName());
            this.course = new SimpleStringProperty(s.getCourse());
            this.score = new SimpleIntegerProperty(s.getScore());
            this.email = new SimpleStringProperty(s.getEmail());
        }

        public int getId() { return id.get(); }
        public String getName() { return name.get(); }
        public String getCourse() { return course.get(); }
        public int getScore() { return score.get(); }
        public String getEmail() { return email.get(); }
    }

    @Override
    public void start(Stage stage) {
        String serverHost = getParameters().getRaw().isEmpty()
                ? "localhost" : getParameters().getRaw().get(0);

        TableView<StudentRow> table = new TableView<>();

        TableColumn<StudentRow, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<StudentRow, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<StudentRow, String> courseCol = new TableColumn<>("Course");
        courseCol.setCellValueFactory(new PropertyValueFactory<>("course"));

        TableColumn<StudentRow, Integer> scoreCol = new TableColumn<>("Score");
        scoreCol.setCellValueFactory(new PropertyValueFactory<>("score"));

        TableColumn<StudentRow, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));

        table.getColumns().addAll(idCol, nameCol, courseCol, scoreCol, emailCol);

        Label statusLabel = new Label("Not loaded yet.");
        Button loadButton = new Button("Load Students");

        loadButton.setOnAction(e -> loadStudents(serverHost, table, statusLabel));

        VBox root = new VBox(10, loadButton, table, statusLabel);
        root.setPadding(new Insets(10));
        VBox.setVgrow(table, javafx.scene.layout.Priority.ALWAYS);

        Scene scene = new Scene(new BorderPane(root), 620, 420);
        stage.setTitle("Student Records (via RMI + MySQL)");
        stage.setScene(scene);
        stage.show();

        // Load automatically on startup as well as on button click.
        loadStudents(serverHost, table, statusLabel);
    }

private void loadStudents(String serverHost, TableView<StudentRow> table, Label statusLabel) {
    try {
        Registry registry = LocateRegistry.getRegistry("10.55.20.143", 1099);
StudentService service =
    (StudentService) registry.lookup("StudentService");

        List<Student> students = service.getAllStudents();

        ObservableList<StudentRow> rows = FXCollections.observableArrayList();

        for (Student s : students) {
            rows.add(new StudentRow(s));
        }

        table.setItems(rows);

        statusLabel.setText("Loaded " + students.size() + " student record(s).");

    } catch (Exception e) {
        statusLabel.setText("Failed: " + e.getMessage());
    }
}

    public static void main(String[] args) {
        launch(args);
    }
}
