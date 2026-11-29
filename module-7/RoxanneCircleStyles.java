/*
Name: Roxanne Buenaventura
Course: CSD420
Date: 29 November 2026
Program Description: This program demonstrates the use of an external CSS stylesheet in JavaFX by displaying four circles with different fill colors and black outlines. Test code verifies that the CSS styles are applied correctly.
*/

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class RoxanneCircleStyles extends Application {

    @Override
    public void start(Stage primaryStage) {

        // Create four circles with equal radii
        Circle circle1 = new Circle(30);
        Circle circle2 = new Circle(30);
        Circle circle3 = new Circle(30);
        Circle circle4 = new Circle(30);

        // Apply the shared CSS style class
        circle1.getStyleClass().add("plaincircle");
        circle2.getStyleClass().add("plaincircle");
        circle3.getStyleClass().add("plaincircle");
        circle4.getStyleClass().add("plaincircle");

        // Apply individual CSS IDs
        circle3.setId("redcircle");
        circle4.setId("greencircle");

        // Create containers for each circle
        StackPane pane1 = createCirclePane(circle1);
        StackPane pane2 = createCirclePane(circle2);
        StackPane pane3 = createCirclePane(circle3);
        StackPane pane4 = createCirclePane(circle4);

        // Apply rectangular borders to the first
        // and fourth circle containers
        pane1.getStyleClass().add("border");
        pane4.getStyleClass().add("border");

        // Arrange the four circles horizontally
        HBox root = new HBox(10);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(15));

        root.getChildren().addAll(
            pane1, pane2, pane3, pane4
        );

        // Create the scene and load the external CSS file
        Scene scene = new Scene(root, 400, 120);

        scene.getStylesheets().add(
            getClass().getResource("mystyle.css")
                .toExternalForm()
        );

        // Configure and display the application window
        primaryStage.setTitle("JavaFX Circle Styles");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Apply CSS before running the tests
        root.applyCss();

        // Test circle fill and stroke colors
        System.out.println("--- Circle Style Tests ---");

        testCircle(circle1, Color.WHITE, Color.BLACK,
            "Circle 1");

        testCircle(circle2, Color.WHITE, Color.BLACK,
            "Circle 2");

        testCircle(circle3, Color.RED, Color.RED,
            "Circle 3");

        testCircle(circle4, Color.GREEN, Color.GREEN,
            "Circle 4");

        // Test the rectangular borders
        System.out.println("\n--- Border Tests ---");

        testBorder(pane1, true, "Pane 1");
        testBorder(pane2, false, "Pane 2");
        testBorder(pane3, false, "Pane 3");
        testBorder(pane4, true, "Pane 4");

        // Verify that exactly four circle containers exist
        boolean correctCount =
            root.getChildren().size() == 4
            && pane1.getChildren().size() == 1
            && pane2.getChildren().size() == 1
            && pane3.getChildren().size() == 1
            && pane4.getChildren().size() == 1;

        System.out.println("\n--- Circle Count Test ---");

        System.out.println("Circle count: " +
            (correctCount ? "PASSED" : "FAILED"));
    }

    // Create a centered container for each circle
    private StackPane createCirclePane(Circle circle) {

        StackPane pane = new StackPane(circle);
        pane.setAlignment(Pos.CENTER);
        pane.setPrefSize(80, 80);
        pane.setMinSize(80, 80);
        pane.setMaxSize(80, 80);

        return pane;
    }

    // Verify that a circle has the expected colors
    public static void testCircle(
            Circle circle,
            Color expectedFill,
            Color expectedStroke,
            String name) {

        boolean correctFill =
            expectedFill.equals(circle.getFill());

        boolean correctStroke =
            expectedStroke.equals(circle.getStroke());

        if (correctFill && correctStroke) {
            System.out.println(name + ": PASSED");
        } else {
            System.out.println(name + ": FAILED");
        }
    }

    // Verify that a container has the expected border
    public static void testBorder(
            StackPane pane,
            boolean expectedBorder,
            String name) {

        boolean hasBorder =
            pane.getBorder() != null
            && !pane.getBorder().getStrokes().isEmpty();

        boolean passed = hasBorder == expectedBorder;

        // Verify the color and width of visible borders
        if (expectedBorder && hasBorder) {
            var stroke = pane.getBorder().getStrokes().get(0);

            passed = Color.BLACK.equals(stroke.getTopStroke())
                && stroke.getWidths().getTop() == 5;
        }

        System.out.println(name + ": " +
            (passed ? "PASSED" : "FAILED"));
    }

    public static void main(String[] args) {
        launch(args);
    }
}