package view;

import controller.CompanySupervisorController;
import data.DataStore;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.CompanySupervisor;
import model.Placement;
import model.Student;
import model.User;

public class RoleSelection extends VBox {
    private final Label details = new Label();

    public RoleSelection() {
        super(16);
        setPadding(new Insets(36));
        getStylesheets().add(RoleSelection.class.getResource("role-selection.css").toExternalForm());

        Label title = new Label("Industrial Training Management System");
        title.getStyleClass().add("title");
        title.setWrapText(true);

        ComboBox<User> accounts = new ComboBox<>();
        accounts.getItems().setAll(DataStore.getInstance().users);
        accounts.getSelectionModel().selectFirst();
        accounts.setMaxWidth(Double.MAX_VALUE);
        Label prompt = new Label("Select a role and sample account");
        prompt.setLabelFor(accounts);

        Button open = new Button("Preview sample account");
        open.setDefaultButton(true);
        open.disableProperty().bind(accounts.valueProperty().isNull());
        open.setOnAction(event -> preview(accounts.getValue()));
        accounts.setOnAction(event -> details.setText(""));
        details.setWrapText(true);
        details.getStyleClass().add("details");
        getChildren().addAll(title, prompt, accounts, open, details);
    }

    // Replace the previews with each team member's dashboard.
    private void preview(User user) {
        if (user instanceof Student student) {
            Stage stage = new Stage();
            stage.setTitle("ITMS - Student Dashboard (" + student.getName() + ")");
            stage.setScene(new Scene(new StudentDashboard(student), 640, 520));
            stage.show();
            return;
        }
        String message = user.toString();
        if (user instanceof CompanySupervisor supervisor) {
            var placements = new CompanySupervisorController().getPlacements(supervisor);
            message += "\nAssigned interns: " + placements.size();
            for (Placement p : placements) message += "\n" + p.getStudent().getName();
        } else {
            message += "\nDashboard coming soon";
        }
        details.setText(message);
    }
}