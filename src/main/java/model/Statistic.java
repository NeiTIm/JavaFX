package model;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import javafx.collections.ObservableList;

public class Statistic {

    // Phương thức thống kê số lượng sản phẩm trong giỏ hàng
    public static int countProducts() {
        List<Product> products = DatabaseUtil.getProducts();
        return products.size();
    }

    // Phương thức thống kê doanh thu tổng cộng
    public static double totalRevenue() {
        List<Payment> payments = DatabaseUtil2.getPayments();
        double totalRevenue = 0;
        for (Payment payment : payments) {
            totalRevenue += payment.getTotalPrice();
        }
        return totalRevenue;
    }

    // Phương thức thống kê doanh thu trong ngày hôm nay
    public static double todayRevenue() {
        List<Payment> payments = DatabaseUtil2.getPayments();
        double todayRevenue = 0;
        for (Payment payment : payments) {
            if (payment.getPaymentDate().equals(LocalDate.now())) {
                todayRevenue += payment.getTotalPrice();
            }
        }
        return todayRevenue;
    }

    // Phương thức thống kê số lượng quản trị viên
    public static int countAdmins() {
        List<Admin> admins = DatabaseUtil.getAdmins();
        return admins.size();
    }

    // Phương thức lấy danh sách các thanh toán
    public static ObservableList<Payment> getAllPayments() {
        return DatabaseUtil2.getPayments();
    }


    // Phương thức thống kê doanh thu và sản phẩm bán được theo ngày
public static Map<LocalDate, Map<String, Map<String, Double>>> getDailySales() {
    List<Payment> payments = DatabaseUtil2.getPayments();
    Map<LocalDate, Map<String, Map<String, Double>>> dailySales = new HashMap<>();

    for (Payment payment : payments) {
        LocalDate date = payment.getPaymentDate();
        String productName = payment.getProductName(); // Giả sử có phương thức này
        double productPrice = payment.getTotalPrice(); // Tổng giá trị của sản phẩm (cần đảm bảo đúng)

        dailySales.putIfAbsent(date, new HashMap<>());
        Map<String, Map<String, Double>> dateSales = dailySales.get(date);
        dateSales.putIfAbsent(productName, new HashMap<>());

        Map<String, Double> productSales = dateSales.get(productName);
        productSales.put("quantity", productSales.getOrDefault("quantity", 0.0) + 1); // Giả sử mỗi mục thanh toán là 1 sản phẩm
        productSales.put("revenue", productPrice);
    }

    return dailySales;
}

    
}
