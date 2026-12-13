
/*
 * Name: Roxanne Buenaventura
 * Course: CSD-420
 * Assignment: Module 10 Programming Assignment
 *
 * Program Description:
 * This program uses JavaFX and JDBC to display and update
 * fan information stored in a MySQL database. Users can
 * search for a fan by ID, modify their information, and
 * save the changes to the database.
 */

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BuenaventuraStoreData extends Application {

    // Database connection information
    private static final String URL =
        "jdbc:mysql://localhost:3306/databasedb";
    private static final String USER = "student1";
    private static final String PASSWORD = "pass";

    // Text fields for fan information
    private TextField idField = new TextField();
    private TextField firstNameField = new TextField();
    private TextField lastNameField = new TextField();
    private TextField favoriteTeamField = new TextField();

    private Label statusLabel = new Label();

    // Tracks the currently displayed record
    private Integer displayedId = null;

    // Launches the fan information application
    public static void storeData() {
        launch(BuenaventuraStoreData.class);
    }

    @Override
    public void start(Stage primaryStage) {

        // Create the layout
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(10);
        grid.setVgap(15);
        grid.setAlignment(Pos.CENTER);

        Label title = new Label("Fan Information Manager");
        title.setStyle(
            "-fx-font-size: 20px; -fx-font-weight: bold;"
        );

        grid.add(title, 0, 0, 2, 1);

        // Add labels and text fields
        grid.add(new Label("Fan ID:"), 0, 1);
        grid.add(idField, 1, 1);

        grid.add(new Label("First Name:"), 0, 2);
        grid.add(firstNameField, 1, 2);

        grid.add(new Label("Last Name:"), 0, 3);
        grid.add(lastNameField, 1, 3);

        grid.add(new Label("Favorite Team:"), 0, 4);
        grid.add(favoriteTeamField, 1, 4);

        // Create the Display and Update buttons
        Button displayButton = new Button("Display");
        Button updateButton = new Button("Update");

        HBox buttons = new HBox(10);
        buttons.setAlignment(Pos.CENTER);
        buttons.getChildren().addAll(
            displayButton, updateButton
        );

        grid.add(buttons, 0, 5, 2, 1);

        // Add a status message below the buttons
        statusLabel.setWrapText(true);
        statusLabel.setMaxWidth(350);
        grid.add(statusLabel, 0, 6, 2, 1);

        // Handle button events
        displayButton.setOnAction(e -> displayRecord());
        updateButton.setOnAction(e -> updateRecord());

        // Configure and display the window
        Scene scene = new Scene(grid, 450, 350);
        primaryStage.setTitle("Fan Information Manager");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // Establish a connection to the MySQL database
    private Connection connect() throws SQLException {
        return DriverManager.getConnection(
            URL, USER, PASSWORD
        );
    }

    // Retrieve and display a fan record by ID
    private void displayRecord() {

        String sql = "SELECT * FROM fans WHERE ID = ?";

        displayedId = null;

        // Clear previous information
        firstNameField.clear();
        lastNameField.clear();
        favoriteTeamField.clear();

        try {
            int id = Integer.parseInt(
                idField.getText().trim()
            );

            try (Connection conn = connect();
                 PreparedStatement stmt =
                     conn.prepareStatement(sql)) {

                stmt.setInt(1, id);

                try (ResultSet result = stmt.executeQuery()) {

                    if (result.next()) {

                        firstNameField.setText(
                            result.getString("firstname")
                        );

                        lastNameField.setText(
                            result.getString("lastname")
                        );

                        favoriteTeamField.setText(
                            result.getString("favoriteteam")
                        );

                        displayedId = id;

                        showStatus(
                            "Record displayed successfully.",
                            true
                        );

                    } else {
                        showStatus("Fan ID not found.", false);
                    }
                }
            }

        } catch (NumberFormatException e) {
            showStatus("Please enter a valid fan ID.", false);

        } catch (SQLException e) {
            showStatus("Database error: " + e.getMessage(),
                       false);
        }
    }

    // Update an existing fan record
    private void updateRecord() {

        String sql = "UPDATE fans SET firstname = ?, "
                   + "lastname = ?, favoriteteam = ? "
                   + "WHERE ID = ?";

        try {
            int id = Integer.parseInt(
                idField.getText().trim()
            );

            // Make sure the record was displayed first
            if (displayedId == null || displayedId != id) {
                showStatus(
                    "Please display the record before updating.",
                    false
                );
                return;
            }

            String firstName = firstNameField.getText().trim();
            String lastName = lastNameField.getText().trim();
            String favoriteTeam =
                favoriteTeamField.getText().trim();

            // Check for empty fields
            if (firstName.isEmpty() || lastName.isEmpty()
                    || favoriteTeam.isEmpty()) {

                showStatus("Please complete all fields.", false);
                return;
            }

            // Check the database character limits
            if (firstName.length() > 25
                    || lastName.length() > 25
                    || favoriteTeam.length() > 25) {

                showStatus(
                    "Each text field must be 25 characters or less.",
                    false
                );
                return;
            }

            try (Connection conn = connect();
                 PreparedStatement stmt =
                     conn.prepareStatement(sql)) {

                // Assign values to the SQL parameters
                stmt.setString(1, firstName);
                stmt.setString(2, lastName);
                stmt.setString(3, favoriteTeam);
                stmt.setInt(4, id);

                int rowsUpdated = stmt.executeUpdate();

                if (rowsUpdated > 0) {
                    showStatus(
                        "Record updated successfully.", true
                    );
                } else {
                    showStatus(
                        "No record was updated.", false
                    );
                }
            }

        } catch (NumberFormatException e) {
            showStatus("Please enter a valid fan ID.", false);

        } catch (SQLException e) {
            showStatus("Database error: " + e.getMessage(),
                       false);
        }
    }

    // Display success or error messages
    private void showStatus(String message, boolean success) {

        statusLabel.setText(message);

        if (success) {
            statusLabel.setStyle("-fx-text-fill: green;");
        } else {
            statusLabel.setStyle("-fx-text-fill: red;");
        }
    }

    // Call storeData to demonstrate the application
    public static void main(String[] args) {
        storeData();
    }
}
