package com.hotel.ui;

import com.hotel.factory.NotificationFactory;
import com.hotel.factory.NotificationSenderFactory;
import com.hotel.factory.PaymentProcessorFactory;
import com.hotel.model.NotificationResult;
import com.hotel.model.PaymentResult;
import com.hotel.model.Reservation;
import com.hotel.model.RoomType;
import com.hotel.service.ReservationService;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

/**
 * JavaFX-based graphical user interface for the Hotel Reservation System.
 *
 * Layout sections:
 * 1. Reservation details   — guest name, room type, nights, guests
 * 2. Payment processing    — provider selection
 * 3. Notification delivery  — type and channel selection
 * 4. Results panel          — TextArea showing operation results
 */
public class HotelReservationApp extends Application {

    // ── Service ────────────────────────────────────────────────────────
    private final ReservationService service = new ReservationService();

    // ── UI Controls ────────────────────────────────────────────────────
    private TextField          guestNameField;
    private ComboBox<RoomType> roomTypeCombo;
    private Spinner<Integer>   nightsSpinner;
    private Spinner<Integer>   guestsSpinner;

    private ComboBox<String>   paymentCombo;

    private ComboBox<String>   notifTypeCombo;
    private ComboBox<String>   notifChannelCombo;
    private TextField          recipientField;

    private TextArea           resultArea;

    // ── Application entry point ────────────────────────────────────────

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Hotel Reservation System — Design Patterns Workshop");

        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.TOP_CENTER);
        root.setStyle("-fx-background-color: #f4f6f9;");

        root.getChildren().addAll(
                createTitle(),
                createReservationSection(),
                createPaymentSection(),
                createNotificationSection(),
                createResultSection()
        );

        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: #f4f6f9;");

        Scene scene = new Scene(scrollPane, 700, 820);
        primaryStage.setScene(scene);
        primaryStage.setMinWidth(600);
        primaryStage.setMinHeight(700);
        primaryStage.show();
    }

    // ── Section builders ───────────────────────────────────────────────

    private Label createTitle() {
        Label title = new Label("Hotel Reservation System");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        title.setStyle("-fx-text-fill: #2c3e50;");
        return title;
    }

    /**
     * Section 1: Reservation details and cost calculation.
     */
    private VBox createReservationSection() {
        VBox section = createSectionBox("1. Reservation Details");

        // Guest name
        guestNameField = new TextField();
        guestNameField.setPromptText("Enter guest full name");

        // Room type
        roomTypeCombo = new ComboBox<>();
        roomTypeCombo.getItems().addAll(RoomType.values());
        roomTypeCombo.setValue(RoomType.STANDARD);

        // Number of nights
        nightsSpinner = new Spinner<>(1, 30, 1);
        nightsSpinner.setEditable(true);
        nightsSpinner.setPrefWidth(100);

        // Number of guests
        guestsSpinner = new Spinner<>(1, 10, 1);
        guestsSpinner.setEditable(true);
        guestsSpinner.setPrefWidth(100);

        // Calculate button
        Button calcButton = new Button("Calculate Reservation Total");
        calcButton.setStyle(buttonStyle("#27ae60"));
        calcButton.setMaxWidth(Double.MAX_VALUE);
        calcButton.setOnAction(e -> onCalculateReservation());

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(8);

        grid.add(new Label("Guest Name:"),      0, 0);
        grid.add(guestNameField,                1, 0);
        grid.add(new Label("Room Type:"),        0, 1);
        grid.add(roomTypeCombo,                  1, 1);
        grid.add(new Label("Number of Nights:"), 0, 2);
        grid.add(nightsSpinner,                  1, 2);
        grid.add(new Label("Number of Guests:"), 0, 3);
        grid.add(guestsSpinner,                  1, 3);

        // Make the second column grow
        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPrefWidth(140);
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setHgrow(Priority.ALWAYS);
        grid.getColumnConstraints().addAll(col1, col2);

        section.getChildren().addAll(grid, calcButton);
        return section;
    }

    /**
     * Section 2: Payment processing.
     */
    private VBox createPaymentSection() {
        VBox section = createSectionBox("2. Payment Processing (Adapter Pattern)");

        paymentCombo = new ComboBox<>();
        paymentCombo.getItems().addAll(PaymentProcessorFactory.getAvailableProviders());
        paymentCombo.setValue("PayPal");

        Button payButton = new Button("Process Payment");
        payButton.setStyle(buttonStyle("#2980b9"));
        payButton.setMaxWidth(Double.MAX_VALUE);
        payButton.setOnAction(e -> onProcessPayment());

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(8);
        grid.add(new Label("Payment Method:"), 0, 0);
        grid.add(paymentCombo,                 1, 0);

        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPrefWidth(140);
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setHgrow(Priority.ALWAYS);
        grid.getColumnConstraints().addAll(col1, col2);

        section.getChildren().addAll(grid, payButton);
        return section;
    }

    /**
     * Section 3: Notification delivery.
     */
    private VBox createNotificationSection() {
        VBox section = createSectionBox("3. Notification Delivery (Bridge Pattern)");

        notifTypeCombo = new ComboBox<>();
        notifTypeCombo.getItems().addAll(NotificationFactory.getAvailableTypes());
        notifTypeCombo.setValue("Basic");

        notifChannelCombo = new ComboBox<>();
        notifChannelCombo.getItems().addAll(NotificationSenderFactory.getAvailableChannels());
        notifChannelCombo.setValue("Email");

        recipientField = new TextField();
        recipientField.setPromptText("e.g. guest@email.com / +1234567890 / user_id");

        Button notifButton = new Button("Send Confirmation");
        notifButton.setStyle(buttonStyle("#8e44ad"));
        notifButton.setMaxWidth(Double.MAX_VALUE);
        notifButton.setOnAction(e -> onSendConfirmation());

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(8);
        grid.add(new Label("Notification Type:"),    0, 0);
        grid.add(notifTypeCombo,                     1, 0);
        grid.add(new Label("Notification Channel:"), 0, 1);
        grid.add(notifChannelCombo,                  1, 1);
        grid.add(new Label("Recipient:"),            0, 2);
        grid.add(recipientField,                     1, 2);

        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPrefWidth(140);
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setHgrow(Priority.ALWAYS);
        grid.getColumnConstraints().addAll(col1, col2);

        section.getChildren().addAll(grid, notifButton);
        return section;
    }

    /**
     * Section 4: Results / status panel.
     */
    private VBox createResultSection() {
        VBox section = createSectionBox("Results");

        resultArea = new TextArea();
        resultArea.setEditable(false);
        resultArea.setPrefRowCount(14);
        resultArea.setFont(Font.font("Consolas", 13));
        resultArea.setStyle("-fx-control-inner-background: #2c3e50; "
                          + "-fx-text-fill: #ecf0f1; "
                          + "-fx-highlight-fill: #3498db;");
        resultArea.setText("Welcome to the Hotel Reservation System.\n"
                         + "Fill in the reservation details and click 'Calculate Reservation Total' to begin.\n");

        section.getChildren().add(resultArea);
        return section;
    }

    // ── Event handlers ─────────────────────────────────────────────────

    /**
     * Handles the "Calculate Reservation Total" button click.
     */
    private void onCalculateReservation() {
        try {
            String   name   = guestNameField.getText();
            RoomType type   = roomTypeCombo.getValue();
            int      nights = nightsSpinner.getValue();
            int      guests = guestsSpinner.getValue();

            Reservation reservation = service.createReservation(name, type, nights, guests);

            appendResult(reservation.getSummary());
        } catch (Exception ex) {
            appendResult("ERROR: " + ex.getMessage() + "\n");
        }
    }

    /**
     * Handles the "Process Payment" button click.
     */
    private void onProcessPayment() {
        try {
            String provider = paymentCombo.getValue();
            PaymentResult result = service.processPayment(provider);

            appendResult(result.getSummary());
        } catch (Exception ex) {
            appendResult("ERROR: " + ex.getMessage() + "\n");
        }
    }

    /**
     * Handles the "Send Confirmation" button click.
     */
    private void onSendConfirmation() {
        try {
            String type      = notifTypeCombo.getValue();
            String channel   = notifChannelCombo.getValue();
            String recipient = recipientField.getText();

            NotificationResult result = service.sendConfirmation(type, channel, recipient);

            appendResult(result.getSummary());
        } catch (Exception ex) {
            appendResult("ERROR: " + ex.getMessage() + "\n");
        }
    }

    // ── Helpers ────────────────────────────────────────────────────────

    /**
     * Appends text to the result area with a separator.
     */
    private void appendResult(String text) {
        resultArea.appendText("\n" + text + "\n");
        resultArea.setScrollTop(Double.MAX_VALUE);
    }

    /**
     * Creates a styled section VBox with a header label.
     */
    private VBox createSectionBox(String title) {
        Label header = new Label(title);
        header.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 15));
        header.setStyle("-fx-text-fill: #2c3e50;");

        VBox box = new VBox(10);
        box.setPadding(new Insets(15));
        box.setStyle("-fx-background-color: white; "
                   + "-fx-background-radius: 8; "
                   + "-fx-border-color: #dce1e8; "
                   + "-fx-border-radius: 8; "
                   + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 6, 0, 0, 2);");
        box.getChildren().add(header);
        return box;
    }

    /**
     * Returns a CSS style string for a colored button.
     */
    private String buttonStyle(String color) {
        return "-fx-background-color: " + color + "; "
             + "-fx-text-fill: white; "
             + "-fx-font-size: 14px; "
             + "-fx-font-weight: bold; "
             + "-fx-padding: 10 20; "
             + "-fx-background-radius: 6; "
             + "-fx-cursor: hand;";
    }
}
