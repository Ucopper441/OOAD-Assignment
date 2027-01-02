package view;

import java.util.Optional;

import controller.StudentController;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import model.Application;
import model.Opportunity;
import model.Placement;
import model.Student;
import model.WeeklyReport;

public class StudentDashboard extends VBox {
    private final Student student;
    private final StudentController controller = new StudentController();

    private final ListView<Opportunity> opportunityList = new ListView<>();
    private final ListView<String> applicationList = new ListView<>();
    private final ListView<String> reportList = new ListView<>();
    private final Label feedbackLabel = new Label();

    public StudentDashboard(Student student) {
        super(16);
        this.student = student;
        setPadding(new Insets(24));
        getStylesheets().add(RoleSelection.class.getResource("role-selection.css").toExternalForm());

        Label title = new Label("Student Dashboard — " + student.getName());
        title.getStyleClass().add("title");

        TabPane tabs = new TabPane();
        tabs.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        tabs.getTabs().addAll(
                new Tab("Opportunities & Apply", buildOpportunitiesPane()),
                new Tab("Application Status", buildStatusPane()),
                new Tab("Weekly Reports", buildReportsPane())
        );

        feedbackLabel.setWrapText(true);
        feedbackLabel.getStyleClass().add("details");

        getChildren().addAll(title, tabs, feedbackLabel);
        refreshAll();
    }

    private VBox buildOpportunitiesPane() {
        VBox box = new VBox(10);
        box.setPadding(new Insets(12));

        Button applyBtn = new Button("Apply for Selected Opportunity");
        applyBtn.disableProperty().bind(opportunityList.getSelectionModel().selectedItemProperty().isNull());
        applyBtn.setOnAction(e -> {
            Opportunity selected = opportunityList.getSelectionModel().getSelectedItem();
            try {
                Application app = controller.apply(student, selected);
                feedbackLabel.setText("Applied for " + selected + " — Status: " + app.getStatus());
                refreshAll();
            } catch (Exception ex) {
                feedbackLabel.setText("Error: " + ex.getMessage());
            }
        });

        box.getChildren().addAll(new Label("Available Opportunities:"), opportunityList, applyBtn);
        return box;
    }

    private VBox buildStatusPane() {
        VBox box = new VBox(10);
        box.setPadding(new Insets(12));

        Button refreshBtn = new Button("Refresh Status");
        refreshBtn.setOnAction(e -> refreshAll());

        box.getChildren().addAll(new Label("Your Applications:"), applicationList, refreshBtn);
        return box;
    }

    private VBox buildReportsPane() {
        VBox box = new VBox(10);
        box.setPadding(new Insets(12));

        TextField weekField = new TextField();
        weekField.setPromptText("Week # (e.g. 1)");
        weekField.setPrefWidth(120);

        TextArea summaryArea = new TextArea();
        summaryArea.setPromptText("Enter your weekly progress summary...");
        summaryArea.setPrefRowCount(3);
        summaryArea.setWrapText(true);

        Button submitBtn = new Button("Submit / Revise Report");
        submitBtn.setOnAction(e -> {
            try {
                int week = Integer.parseInt(weekField.getText().trim());
                WeeklyReport report = controller.submitWeeklyReport(student, week, summaryArea.getText());
                feedbackLabel.setText("Week " + report.week() + " report submitted — Status: " + report.status());
                weekField.clear();
                summaryArea.clear();
                refreshAll();
            } catch (NumberFormatException ex) {
                feedbackLabel.setText("Error: Please enter a valid integer week number.");
            } catch (Exception ex) {
                feedbackLabel.setText("Error: " + ex.getMessage());
            }
        });

        HBox weekRow = new HBox(10, new Label("Week:"), weekField);
        box.getChildren().addAll(
                new Label("Submitted Weekly Reports:"),
                reportList,
                weekRow,
                summaryArea,
                submitBtn
        );
        return box;
    }

    private void refreshAll() {
        opportunityList.getItems().setAll(controller.getOpportunities());

        applicationList.getItems().setAll(
                controller.getApplicationsFor(student).stream()
                        .map(a -> a.getOpportunity() + "  —  " + a.getStatus())
                        .toList()
        );

        Optional<Placement> placement = controller.getPlacementFor(student);
        if (placement.isPresent()) {
            reportList.getItems().setAll(
                    placement.get().getReports().stream()
                            .map(r -> "Week " + r.week() + " [" + r.status() + "]: " + r.summary()
                                    + (r.feedback() != null && !r.feedback().isBlank()
                                       ? " (Feedback: " + r.feedback() + ")" : ""))
                            .toList()
            );
        } else {
            reportList.getItems().setAll("No approved placement yet. Weekly reports unlock after approval.");
        }
    }
}