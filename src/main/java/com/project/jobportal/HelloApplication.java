package com.project.jobportal;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.StringConverter;

import java.time.LocalDate;
import java.util.List;

public class HelloApplication extends Application {
    private final PortalManager portal = new PortalManager();

    private final ObservableList<JobOpportunity> jobRows = FXCollections.observableArrayList();
    private final ObservableList<com.project.jobportal.Application> appRows = FXCollections.observableArrayList();
    private final ObservableList<Payment> paymentRows = FXCollections.observableArrayList();

    private boolean showingRemoteOnly = false;
    private int nextSuggestedJobId = 6;

    @Override
    public void start(Stage stage) {
        seedSampleData();
        refreshTables();

        // Header
        Label titleLabel = new Label("Online Job Portal");
        titleLabel.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: white;");
        Label subLabel = new Label("CSE 331/339  |  Polymorphism • Generic Sort • RemoteEligible • Exception Handling");
        subLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #CBD5E1;");
        VBox header = new VBox(3, titleLabel, subLabel);
        header.setPadding(new Insets(14, 20, 14, 20));
        header.setStyle("-fx-background-color: #1E293B;");

        // Tabs
        TabPane tabPane = new TabPane();
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        Tab jobsTab = new Tab("Jobs", buildJobsPane());
        Tab appsTab = new Tab("Applications", buildApplicationsPane());
        Tab paymentsTab = new Tab("Payments", buildPaymentsPane());
        tabPane.getTabs().addAll(jobsTab, appsTab, paymentsTab);

        BorderPane root = new BorderPane();
        root.setTop(header);
        root.setCenter(tabPane);

        Scene scene = new Scene(root, 1140, 660);
        stage.setTitle("Online Job Portal");
        stage.setScene(scene);
        stage.show();
    }

    private void seedSampleData() {
        Company c1 = new Company(1, "TechNova", "Software", "hr@technova.com");
        Company c2 = new Company(2, "CloudPeak", "Cloud Computing", "jobs@cloudpeak.com");
        portal.addCompany(c1);
        portal.addCompany(c2);

        portal.addUser(new User(101, "Baraah", "baraah@example.com", "Java, JavaFX, SQL"));
        portal.addUser(new User(102, "Omar", "omar@example.com", "Python, Data Analysis"));

        portal.addJob(new FullTimeJob(1, "Java Developer", c1, 60000, LocalDate.of(2027, 1, 15),
                10000, "Health Insurance", true, "EET"));
        portal.addJob(new FreelanceJob(2, "UI Designer", c2, LocalDate.of(2027, 1, 10),
                15000, 6, "UTC"));
        portal.addJob(new PartTimeJob(3, "QA Tester", c1, LocalDate.of(2027, 2, 1),
                20, 25));
        portal.addJob(new Internship(4, "Backend Intern", c2, 3000, LocalDate.of(2027, 1, 25),
                3, true));
        portal.addJob(new FullTimeJob(5, "On-site Support", c1, 40000, LocalDate.of(2027, 1, 30),
                2000, "Transport", false, "EET"));

        Payment p1 = portal.recordPayment(1, 5000);
        p1.markPaid();
    }

    private BorderPane buildJobsPane() {
        TableView<JobOpportunity> table = createJobsTable();

        // Action Buttons Bar
        Button sortBtn = new Button("Sort by Salary (Generic)");
        sortBtn.setOnAction(e -> {
            portal.sortJobs();
            refreshJobsTable();
        });

        Button remoteBtn = new Button("Show Remote Only");
        remoteBtn.setOnAction(e -> {
            showingRemoteOnly = !showingRemoteOnly;
            remoteBtn.setText(showingRemoteOnly ? "Show All Jobs" : "Show Remote Only");
            refreshJobsTable();
        });

        Button deleteBtn = new Button("Delete Selected");
        deleteBtn.setOnAction(e -> {
            JobOpportunity selected = table.getSelectionModel().getSelectedItem();
            if (selected == null) {
                showAlert(Alert.AlertType.WARNING, "No Job Selected", "Please select a job to delete.");
                return;
            }
            portal.removeJob(selected.getId());
            refreshJobsTable();
        });

        // Apply controls
        ComboBox<User> userBox = createUserComboBox();
        Button applyBtn = new Button("Apply to Selected Job");
        applyBtn.setStyle("-fx-background-color: #2563EB; -fx-text-fill: white; -fx-font-weight: bold;");
        applyBtn.setOnAction(e -> {
            User user = userBox.getValue();
            JobOpportunity selected = table.getSelectionModel().getSelectedItem();
            if (user == null || selected == null) {
                showAlert(Alert.AlertType.WARNING, "Missing Selection", "Select a user and a job first.");
                return;
            }
            try {
                com.project.jobportal.Application app = portal.applyForJob(user.getUserId(), selected.getId());
                refreshApplicationsTable();
                showAlert(Alert.AlertType.INFORMATION, "Application Submitted", app.toString());
            } catch (DuplicateApplicationException | IllegalArgumentException | IllegalStateException ex) {
                showAlert(Alert.AlertType.ERROR, "Application Error", ex.getMessage());
            }
        });

        HBox topActions = new HBox(10, sortBtn, remoteBtn, deleteBtn);
        topActions.setAlignment(Pos.CENTER_LEFT);

        HBox applyBar = new HBox(10, new Label("Applicant:"), userBox, applyBtn);
        applyBar.setAlignment(Pos.CENTER_LEFT);

        VBox centerBox = new VBox(10, topActions, table, applyBar);
        centerBox.setPadding(new Insets(14));
        VBox.setVgrow(table, Priority.ALWAYS);

        VBox formBox = buildAddJobForm();

        BorderPane pane = new BorderPane();
        pane.setCenter(centerBox);
        pane.setRight(formBox);
        return pane;
    }

    private TableView<JobOpportunity> createJobsTable() {
        TableView<JobOpportunity> table = new TableView<>(jobRows);
        table.setPlaceholder(new Label("No matching jobs."));

        TableColumn<JobOpportunity, String> idCol = new TableColumn<>("ID");
        idCol.setPrefWidth(48);
        idCol.setCellValueFactory(d -> new SimpleStringProperty(String.valueOf(d.getValue().getId())));

        TableColumn<JobOpportunity, String> titleCol = new TableColumn<>("Title");
        titleCol.setPrefWidth(145);
        titleCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getTitle()));

        TableColumn<JobOpportunity, String> typeCol = new TableColumn<>("Type");
        typeCol.setPrefWidth(95);
        typeCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getClass().getSimpleName()));

        TableColumn<JobOpportunity, String> compCol = new TableColumn<>("Company");
        compCol.setPrefWidth(105);
        compCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCompany().getName()));

        TableColumn<JobOpportunity, String> salaryCol = new TableColumn<>("Base Salary");
        salaryCol.setPrefWidth(92);
        salaryCol.setCellValueFactory(d -> new SimpleStringProperty(String.format("%.0f", d.getValue().getSalary())));

        TableColumn<JobOpportunity, String> totalCol = new TableColumn<>("Total Comp");
        totalCol.setPrefWidth(92);
        totalCol.setCellValueFactory(d -> new SimpleStringProperty(String.format("%.0f", d.getValue().calculateCompensation())));

        TableColumn<JobOpportunity, String> remoteCol = new TableColumn<>("Remote");
        remoteCol.setPrefWidth(90);
        remoteCol.setCellValueFactory(d -> {
            JobOpportunity j = d.getValue();
            if (j instanceof RemoteEligible) {
                RemoteEligible r = (RemoteEligible) j;
                return new SimpleStringProperty(r.canWorkRemotely() ? "Yes (" + r.getTimeZone() + ")" : "No");
            }
            return new SimpleStringProperty("N/A");
        });

        TableColumn<JobOpportunity, String> deadlineCol = new TableColumn<>("Deadline");
        deadlineCol.setPrefWidth(98);
        deadlineCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getDeadline().toString()));

        table.getColumns().addAll(idCol, titleCol, typeCol, compCol, salaryCol, totalCol, remoteCol, deadlineCol);
        return table;
    }

    private VBox buildAddJobForm() {
        Label heading = new Label("Add New Job");
        heading.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        ComboBox<String> typeBox = new ComboBox<>(FXCollections.observableArrayList(
                "Full-Time", "Freelance", "Part-Time", "Internship"
        ));
        typeBox.setValue("Full-Time");
        typeBox.setMaxWidth(Double.MAX_VALUE);

        ComboBox<Company> companyBox = createCompanyComboBox();
        TextField idField = new TextField(String.valueOf(nextSuggestedJobId));
        TextField titleField = new TextField();
        titleField.setPromptText("e.g. Mobile Developer");

        Label primaryLabel = new Label("Base Salary:");
        TextField primaryField = new TextField();
        primaryField.setPromptText("e.g. 50000");

        Label extraLabel = new Label("Annual Bonus:");
        TextField extraField = new TextField();
        extraField.setPromptText("e.g. 5000");

        CheckBox flagCheck = new CheckBox("Remote Allowed");
        flagCheck.setSelected(true);

        DatePicker deadlinePicker = new DatePicker(LocalDate.now().plusDays(30));
        deadlinePicker.setMaxWidth(Double.MAX_VALUE);

        typeBox.setOnAction(e -> {
            String type = typeBox.getValue();
            if ("Full-Time".equals(type)) {
                primaryLabel.setText("Base Salary:");
                primaryField.setPromptText("e.g. 50000");
                extraLabel.setText("Annual Bonus:");
                extraField.setPromptText("e.g. 5000");
                flagCheck.setText("Remote Allowed");
                flagCheck.setDisable(false);
                flagCheck.setSelected(true);
            } else if ("Freelance".equals(type)) {
                primaryLabel.setText("Project Budget:");
                primaryField.setPromptText("e.g. 12000");
                extraLabel.setText("Duration (Weeks):");
                extraField.setPromptText("e.g. 6");
                flagCheck.setText("Remote Allowed (Always Yes)");
                flagCheck.setSelected(true);
                flagCheck.setDisable(true);
            } else if ("Part-Time".equals(type)) {
                primaryLabel.setText("Hourly Rate:");
                primaryField.setPromptText("e.g. 30");
                extraLabel.setText("Hours / Week:");
                extraField.setPromptText("e.g. 20");
                flagCheck.setText("Remote Allowed (N/A)");
                flagCheck.setSelected(false);
                flagCheck.setDisable(true);
            } else {
                primaryLabel.setText("Monthly Stipend:");
                primaryField.setPromptText("e.g. 3500");
                extraLabel.setText("Duration (Months):");
                extraField.setPromptText("e.g. 3");
                flagCheck.setText("Paid Internship");
                flagCheck.setDisable(false);
                flagCheck.setSelected(true);
            }
        });

        Button addBtn = new Button("Add Job");
        addBtn.setMaxWidth(Double.MAX_VALUE);
        addBtn.setStyle("-fx-background-color: #16A34A; -fx-text-fill: white; -fx-font-weight: bold;");
        addBtn.setOnAction(e -> {
            try {
                int id = Integer.parseInt(idField.getText().trim());
                String title = titleField.getText().trim();
                if (title.isEmpty()) {
                    throw new IllegalArgumentException("Title cannot be empty.");
                }
                Company company = companyBox.getValue();
                if (company == null) {
                    throw new IllegalArgumentException("Please select a company.");
                }
                LocalDate deadline = (deadlinePicker.getValue() != null)
                        ? deadlinePicker.getValue()
                        : LocalDate.now().plusDays(30);

                String type = typeBox.getValue();
                String primaryText = primaryField.getText().trim();
                String extraText = extraField.getText().trim();
                JobOpportunity job;

                if ("Full-Time".equals(type)) {
                    double salary = Double.parseDouble(primaryText);
                    double bonus = extraText.isEmpty() ? 0 : Double.parseDouble(extraText);
                    job = new FullTimeJob(id, title, company, salary, deadline, bonus, "Standard Benefits",
                            flagCheck.isSelected(), "EET");
                } else if ("Freelance".equals(type)) {
                    double budget = Double.parseDouble(primaryText);
                    int weeks = Integer.parseInt(extraText);
                    job = new FreelanceJob(id, title, company, deadline, budget, weeks, "UTC");
                } else if ("Part-Time".equals(type)) {
                    double rate = Double.parseDouble(primaryText);
                    int hours = Integer.parseInt(extraText);
                    job = new PartTimeJob(id, title, company, deadline, hours, rate);
                } else {
                    double stipend = (!flagCheck.isSelected() && primaryText.isEmpty())
                            ? 0 : Double.parseDouble(primaryText);
                    int months = Integer.parseInt(extraText);
                    job = new Internship(id, title, company, stipend, deadline, months, flagCheck.isSelected());
                }

                portal.addJob(job);
                refreshJobsTable();
                nextSuggestedJobId = Math.max(nextSuggestedJobId, id + 1);
                idField.setText(String.valueOf(nextSuggestedJobId));
                titleField.clear();
                primaryField.clear();
                extraField.clear();
                showAlert(Alert.AlertType.INFORMATION, "Success", "Added job: " + title);
            } catch (NumberFormatException ex) {
                showAlert(Alert.AlertType.ERROR, "Invalid Number", "Please enter valid numeric values.");
            } catch (IllegalArgumentException ex) {
                showAlert(Alert.AlertType.ERROR, "Validation Error", ex.getMessage());
            }
        });

        VBox form = new VBox(8,
                heading,
                new Label("Job Type:"), typeBox,
                new Label("Company:"), companyBox,
                new Label("Job ID:"), idField,
                new Label("Title:"), titleField,
                primaryLabel, primaryField,
                extraLabel, extraField,
                new Label("Deadline:"), deadlinePicker,
                flagCheck,
                addBtn
        );
        form.setPadding(new Insets(14));
        form.setPrefWidth(290);
        form.setStyle("-fx-background-color: #F8FAFC; -fx-border-color: #CBD5E1; -fx-border-width: 0 0 0 1;");
        return form;
    }

    private VBox buildApplicationsPane() {
        ListView<com.project.jobportal.Application> listView = new ListView<>(appRows);
        listView.setPlaceholder(new Label("No applications submitted yet."));

        Button approveBtn = new Button("Approve Selected");
        approveBtn.setStyle("-fx-background-color: #16A34A; -fx-text-fill: white; -fx-font-weight: bold;");
        approveBtn.setOnAction(e -> {
            com.project.jobportal.Application selected = listView.getSelectionModel().getSelectedItem();
            if (selected == null) {
                showAlert(Alert.AlertType.WARNING, "No Selection", "Select an application first.");
                return;
            }
            selected.updateStatus("Approved");
            listView.refresh();
        });

        Button rejectBtn = new Button("Reject Selected");
        rejectBtn.setStyle("-fx-background-color: #DC2626; -fx-text-fill: white; -fx-font-weight: bold;");
        rejectBtn.setOnAction(e -> {
            com.project.jobportal.Application selected = listView.getSelectionModel().getSelectedItem();
            if (selected == null) {
                showAlert(Alert.AlertType.WARNING, "No Selection", "Select an application first.");
                return;
            }
            selected.updateStatus("Rejected");
            listView.refresh();
        });

        HBox actions = new HBox(10, approveBtn, rejectBtn);
        actions.setAlignment(Pos.CENTER_LEFT);

        VBox box = new VBox(10, new Label("Submitted Applications:"), listView, actions);
        box.setPadding(new Insets(14));
        VBox.setVgrow(listView, Priority.ALWAYS);
        return box;
    }
    private VBox buildPaymentsPane() {
        ListView<Payment> listView = new ListView<>(paymentRows);
        listView.setPlaceholder(new Label("No payments recorded yet."));

        ComboBox<Company> companyBox = createCompanyComboBox();
        TextField amountField = new TextField();
        amountField.setPromptText("Amount (e.g. 2500)");

        Button recordBtn = new Button("Record Payment");
        recordBtn.setOnAction(e -> {
            try {
                double amt = Double.parseDouble(amountField.getText().trim());
                portal.recordPayment(companyBox.getValue().getCompanyId(), amt);
                amountField.clear();
                refreshPaymentsTable();
            } catch (NumberFormatException ex) {
                showAlert(Alert.AlertType.ERROR, "Invalid Amount", "Please enter a valid number.");
            } catch (IllegalArgumentException ex) {
                showAlert(Alert.AlertType.ERROR, "Payment Error", ex.getMessage());
            }
        });

        Button markPaidBtn = new Button("Mark Selected Paid");
        markPaidBtn.setOnAction(e -> {
            Payment p = listView.getSelectionModel().getSelectedItem();
            if (p == null) {
                showAlert(Alert.AlertType.WARNING, "No Selection", "Select a payment first.");
                return;
            }
            p.markPaid();
            listView.refresh();
        });

        HBox bar = new HBox(10, new Label("Company:"), companyBox, amountField, recordBtn, markPaidBtn);
        bar.setAlignment(Pos.CENTER_LEFT);

        VBox box = new VBox(10, bar, listView);
        box.setPadding(new Insets(14));
        VBox.setVgrow(listView, Priority.ALWAYS);
        return box;
    }

    private ComboBox<Company> createCompanyComboBox() {
        ComboBox<Company> box = new ComboBox<>(FXCollections.observableArrayList(portal.getCompanies()));
        box.setConverter(new StringConverter<>() {
            @Override
            public String toString(Company c) {
                return c == null ? "" : c.getName();
            }

            @Override
            public Company fromString(String s) {
                return null;
            }
        });
        if (!portal.getCompanies().isEmpty()) {
            box.setValue(portal.getCompanies().get(0));
        }
        box.setMaxWidth(Double.MAX_VALUE);
        return box;
    }

    private ComboBox<User> createUserComboBox() {
        ComboBox<User> box = new ComboBox<>(FXCollections.observableArrayList(portal.getUsers()));
        box.setConverter(new StringConverter<>() {
            @Override
            public String toString(User u) {
                return u == null ? "" : u.getName() + " (ID: " + u.getUserId() + ")";
            }

            @Override
            public User fromString(String s) {
                return null;
            }
        });
        if (!portal.getUsers().isEmpty()) {
            box.setValue(portal.getUsers().get(0));
        }
        return box;
    }

    private void refreshTables() {
        refreshJobsTable();
        refreshApplicationsTable();
        refreshPaymentsTable();
    }

    private void refreshJobsTable() {
        List<JobOpportunity> source = showingRemoteOnly ? portal.getRemoteJobs() : portal.getJobs();
        jobRows.setAll(source);
    }

    private void refreshApplicationsTable() {
        appRows.setAll(portal.getApplications());
    }

    private void refreshPaymentsTable() {
        paymentRows.setAll(portal.getPayments());
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}