package model;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Order implements Billable {
    public static final double VAT_RATE = 5.0; // 5%
    private static int counter = 1000;

    private int orderId;
    private Customer customer;
    private ArrayList<OrderItem> items = new ArrayList<>();
    private double discountPercent;
    private LocalDateTime orderTime;

    public Order() {
        this.orderId = ++counter;
        this.orderTime = LocalDateTime.now();
    }

    public int getOrderId() { return orderId; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public ArrayList<OrderItem> getItems() { return items; }
    public double getDiscountPercent() { return discountPercent; }
    public void setDiscountPercent(double discountPercent) { this.discountPercent = discountPercent; }
    public LocalDateTime getOrderTime() { return orderTime; }

    public void addItem(MenuItem item, int qty) {
        for (OrderItem oi : items) {
            if (oi.getMenuItem().getId().equals(item.getId())) {
                oi.setQuantity(oi.getQuantity() + qty);
                return;
            }
        }
        items.add(new OrderItem(item, qty));
    }

    public void removeItem(int index) {
        if (index >= 0 && index < items.size()) {
            items.remove(index);
        }
    }

    public double getSubtotal() {
        double sum = 0;
        for (OrderItem oi : items) {
            sum += oi.getTotal();
        }
        return sum;
    }

    public double getDiscountAmount() {
        return getSubtotal() * discountPercent / 100;
    }

    public double getVatAmount() {
        return (getSubtotal() - getDiscountAmount()) * VAT_RATE / 100;
    }

    @Override
    public double calculateTotal() {
        return getSubtotal() - getDiscountAmount() + getVatAmount();
    }
}
