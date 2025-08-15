package com.mycompany.fx;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.Statistic;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Map;

public class Statistics extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Statistics");

        // Tạo root pane (BorderPane)
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #2E2B28;");

        // Panel trên cùng (Tiêu đề)
        Label title = new Label("Statistics");
        title.setStyle("-fx-font-size: 30px; -fx-font-weight: bold; -fx-text-fill: white; -fx-font-family: 'Segoe UI', Tahoma;");
        BorderPane.setAlignment(title, javafx.geometry.Pos.CENTER);
        root.setTop(title);

        // Panel trung tâm (Panel thống kê theo lịch)
        GridPane calendarGrid = new GridPane();
        calendarGrid.setHgap(10);
        calendarGrid.setVgap(10);
        calendarGrid.setPadding(new Insets(20));
        calendarGrid.setStyle("-fx-background-color: #3E3B36; -fx-border-color: #756C60; -fx-border-width: 2px; -fx-border-radius: 10px; -fx-background-radius: 10px;");

        // Lấy dữ liệu từ lớp Statistic
        Map<LocalDate, Map<String, Map<String, Double>>> dailySales = Statistic.getDailySales();

        // Hiển thị dữ liệu theo ngày trong lịch
        int column = 0;
        int row = 0;
        double totalRevenue = 0.0; // Tổng doanh thu tích lũy
        for (Map.Entry<LocalDate, Map<String, Map<String, Double>>> entry : dailySales.entrySet()) {
            LocalDate date = entry.getKey();
            Map<String, Map<String, Double>> sales = entry.getValue();

            // Label hiển thị ngày
            Label dateLabel = new Label(date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            dateLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: white; -fx-font-family: 'Segoe UI', Tahoma;");

            // VBox chứa thông tin thống kê
            VBox salesBox = new VBox();
            salesBox.setSpacing(5);
            salesBox.setStyle("-fx-background-color: #55514F; -fx-background-radius: 10px;");

            // Hiển thị thông tin sản phẩm và doanh thu
            for (Map.Entry<String, Map<String, Double>> saleEntry : sales.entrySet()) {
                String productName = saleEntry.getKey();
                Map<String, Double> productData = saleEntry.getValue();
                double quantity = productData.get("quantity");
                double revenue = productData.get("revenue");
                totalRevenue += revenue; // Cộng dồn tổng doanh thu

                Label productLabel = new Label(productName + " - Quantity: " + String.format("%.0f", quantity) + ", Revenue: $" + String.format("%.2f", revenue));
                productLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: white; -fx-font-family: 'Segoe UI', Tahoma;");
                salesBox.getChildren().add(productLabel);
            }

            // Đưa label ngày và VBox vào GridPane
            calendarGrid.add(dateLabel, column, row);
            calendarGrid.add(salesBox, column, row + 1);

            // Di chuyển đến ô tiếp theo trong GridPane
            column++;
            if (column > 6) { // Nếu đã hết 7 cột (1 tuần) thì di chuyển xuống dòng mới
                column = 0;
                row += 2; // Di chuyển 2 dòng để làm đủ không gian cho mỗi ngày
            }
        }

        // Label hiển thị tổng doanh thu
        Label totalRevenueLabel = new Label("Total Revenue: $" + String.format("%.2f", totalRevenue));
        totalRevenueLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: white; -fx-font-family: 'Segoe UI', Tahoma;");
        VBox totalRevenueBox = new VBox(totalRevenueLabel);
        totalRevenueBox.setAlignment(javafx.geometry.Pos.CENTER);
        totalRevenueBox.setPadding(new Insets(10));
        totalRevenueBox.setStyle("-fx-background-color: #554D3E; -fx-background-radius: 10px;");

        // Đưa GridPane và totalRevenueBox vào root pane
        VBox centerBox = new VBox(calendarGrid, totalRevenueBox);
        centerBox.setSpacing(20);
        root.setCenter(centerBox);

        // Tạo scene và set nó cho stage
        Scene scene = new Scene(root, 800, 600);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
