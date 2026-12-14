package service;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import model.Order;
import model.OrderItem;

public class BillService {

    public String generateBill(Order order) {
        StringBuilder sb = new StringBuilder();
        String line = "=".repeat(48);
        String dash = "-".repeat(48);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm a");

        sb.append(line).append("\n");
        sb.append("           TASTY BITES RESTAURANT\n");
        sb.append("        Customer Bill / Invoice\n");
        sb.append(line).append("\n");
        sb.append("Order No : ").append(order.getOrderId()).append("\n");
        sb.append("Date     : ").append(order.getOrderTime().format(fmt)).append("\n");
        sb.append("Customer : ").append(order.getCustomer().getName()).append("\n");
        sb.append("Phone    : ").append(order.getCustomer().getPhone()).append("\n");
        sb.append(dash).append("\n");
        sb.append(String.format("%-20s %5s %10s %10s\n", "Item", "Qty", "Price", "Total"));
        sb.append(dash).append("\n");

        for (OrderItem oi : order.getItems()) {
            sb.append(String.format("%-20s %5d %10.2f %10.2f\n",
                    oi.getMenuItem().getName(),
                    oi.getQuantity(),
                    oi.getMenuItem().getPrice(),
                    oi.getTotal()));
        }

        sb.append(dash).append("\n");
        sb.append(String.format("%-28s %17.2f\n", "Subtotal:", order.getSubtotal()));
        sb.append(String.format("%-28s %17.2f\n",
                "Discount (" + order.getDiscountPercent() + "%):", -order.getDiscountAmount()));
        sb.append(String.format("%-28s %17.2f\n",
                "VAT (" + Order.VAT_RATE + "%):", order.getVatAmount()));
        sb.append(dash).append("\n");
        sb.append(String.format("%-28s %14.2f Tk\n", "GRAND TOTAL:", order.calculateTotal()));
        sb.append(line).append("\n");
        sb.append("      Thank you! Please visit again.\n");
        sb.append(line).append("\n");

        return sb.toString();
    }

    // সফল হলে ফাইলের path ফেরত দেয়, ব্যর্থ হলে null
    public String saveBill(Order order) {
        try {
            File dir = new File("bills");
            if (!dir.exists()) {
                dir.mkdirs();
            }
            File file = new File(dir, "Bill_" + order.getOrderId() + ".txt");
            try (FileWriter writer = new FileWriter(file)) {
                writer.write(generateBill(order));
            }
            return file.getAbsolutePath();
        } catch (IOException e) {
            return null;
        }
    }
}