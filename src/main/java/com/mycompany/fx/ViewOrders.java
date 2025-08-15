package com.mycompany.fx;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import model.Payment;

public class ViewOrders extends Application {

    private TextField paymentIdSearchField;
    private TextField customerNameSearchField;
    private TextField productIdSearchField;
    private TextField productNameSearchField;
    private TextField totalPriceSearchField;
    private TextField paymentDateSearchField;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("View Payments");

        // Create TableView
        TableView<Payment> tableView = new TableView<>();
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        // Create columns
        TableColumn<Payment, Integer> paymentIdCol = new TableColumn<>("Payment ID");
        paymentIdCol.setCellValueFactory(new PropertyValueFactory<>("paymentId"));

        TableColumn<Payment, String> customerNameCol = new TableColumn<>("Customer Name");
        customerNameCol.setCellValueFactory(new PropertyValueFactory<>("customerName"));

        TableColumn<Payment, Integer> productIdCol = new TableColumn<>("Product ID");
        productIdCol.setCellValueFactory(new PropertyValueFactory<>("productId"));

        TableColumn<Payment, String> productNameCol = new TableColumn<>("Product Name");
        productNameCol.setCellValueFactory(new PropertyValueFactory<>("productName"));

        TableColumn<Payment, Double> totalPriceCol = new TableColumn<>("Total Price");
        totalPriceCol.setCellValueFactory(new PropertyValueFactory<>("totalPrice"));

        TableColumn<Payment, String> paymentDateCol = new TableColumn<>("Payment Date");
        paymentDateCol.setCellValueFactory(new PropertyValueFactory<>("paymentDate"));

        // Add columns to TableView
        tableView.getColumns().addAll(paymentIdCol, customerNameCol, productIdCol, productNameCol, totalPriceCol, paymentDateCol);

        // Create TextFields for search
        paymentIdSearchField = new TextField();
        paymentIdSearchField.setPromptText("Search by Payment ID");

        customerNameSearchField = new TextField();
        customerNameSearchField.setPromptText("Search by Customer Name");

        productIdSearchField = new TextField();
        productIdSearchField.setPromptText("Search by Product ID");

        productNameSearchField = new TextField();
        productNameSearchField.setPromptText("Search by Product Name");

        totalPriceSearchField = new TextField();
        totalPriceSearchField.setPromptText("Search by Total Price");

        paymentDateSearchField = new TextField();
        paymentDateSearchField.setPromptText("Search by Payment Date");

        Button searchButton = new Button("Search");
        searchButton.setOnAction(e -> handleSearch(tableView));

        // Create GridPane for search fields
        GridPane searchGrid = new GridPane();
        searchGrid.setPadding(new Insets(10));
        searchGrid.setHgap(10);
        searchGrid.setVgap(10);
        searchGrid.add(new Label("Payment ID:"), 0, 0);
        searchGrid.add(paymentIdSearchField, 1, 0);
        searchGrid.add(new Label("Customer Name:"), 0, 1);
        searchGrid.add(customerNameSearchField, 1, 1);
        searchGrid.add(new Label("Product ID:"), 0, 2);
        searchGrid.add(productIdSearchField, 1, 2);
        searchGrid.add(new Label("Product Name:"), 0, 3);
        searchGrid.add(productNameSearchField, 1, 3);
        searchGrid.add(new Label("Total Price:"), 0, 4);
        searchGrid.add(totalPriceSearchField, 1, 4);
        searchGrid.add(new Label("Payment Date:"), 0, 5);
        searchGrid.add(paymentDateSearchField, 1, 5);
        searchGrid.add(searchButton, 1, 6);

        // Create root pane (BorderPane)
        BorderPane root = new BorderPane();
        root.setTop(searchGrid);
        root.setCenter(tableView);

        // Create scene and set it to stage
        Scene scene = new Scene(root, 900, 650);
        primaryStage.setScene(scene);
        primaryStage.show();

        // Populate TableView with data from database
        ObservableList<Payment> payments = Payment.getPayments();
        tableView.setItems(payments);
    }

    private void handleSearch(TableView<Payment> tableView) {
        ObservableList<Payment> payments = Payment.getPayments();
        ObservableList<Payment> filteredPayments = FXCollections.observableArrayList();

        String paymentIdText = paymentIdSearchField.getText().trim();
        String customerNameText = customerNameSearchField.getText().trim().toLowerCase();
        String productIdText = productIdSearchField.getText().trim();
        String productNameText = productNameSearchField.getText().trim().toLowerCase();
        String totalPriceText = totalPriceSearchField.getText().trim();
        String paymentDateText = paymentDateSearchField.getText().trim().toLowerCase();

        for (Payment payment : payments) {
            boolean matches = true;

            if (!paymentIdText.isEmpty() && !String.valueOf(payment.getPaymentId()).contains(paymentIdText)) {
                matches = false;
            }
            if (!customerNameText.isEmpty() && !payment.getCustomerName().toLowerCase().contains(customerNameText)) {
                matches = false;
            }
            if (!productIdText.isEmpty() && !String.valueOf(payment.getProductId()).contains(productIdText)) {
                matches = false;
            }
            if (!productNameText.isEmpty() && !payment.getProductName().toLowerCase().contains(productNameText)) {
                matches = false;
            }
            if (!totalPriceText.isEmpty() && !String.valueOf(payment.getTotalPrice()).contains(totalPriceText)) {
                matches = false;
            }
            String paymentDateStr = payment.getPaymentDate() != null ? payment.getPaymentDate().toString().toLowerCase() : "";
            if (!paymentDateText.isEmpty() && !paymentDateStr.contains(paymentDateText)) {
                matches = false;
            }

            if (matches) {
                filteredPayments.add(payment);
            }
        }

        tableView.setItems(filteredPayments);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
