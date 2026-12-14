package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import model.Customer;
import model.MenuItem;
import model.Order;
import model.OrderItem;
import service.BillService;
import service.MenuService;

public class RestaurantGUI extends JFrame {

    private MenuService menuService = new MenuService();
    private BillService billService = new BillService();
    private Order currentOrder = new Order();

    private JTextField txtCustomerName;
    private JTextField txtPhone;
    private JComboBox<String> cmbDiscount;
    private JSpinner spnQty;

    private JTable menuTable;
    private JTable cartTable;
    private DefaultTableModel menuModel;
    private DefaultTableModel cartModel;

    private JLabel lblSubtotal;
    private JLabel lblDiscount;
    private JLabel lblVat;
    private JLabel lblTotal;

    private JButton btnAdd;
    private JButton btnRemove;
    private JButton btnClearCart;
    private JButton btnBill;
    private JButton btnNewOrder;
    private JButton btnAddMenuItem;

    public RestaurantGUI() {
        setTitle("Restaurant Order & Billing System");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel heading = new JLabel("RESTAURANT ORDER & BILLING SYSTEM", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 25));
        mainPanel.add(heading, BorderLayout.NORTH);

        // ---------- Left: Menu ----------
        menuModel = new DefaultTableModel(
                new String[]{"ID", "Item", "Category", "Price (Tk)"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        menuTable = new JTable(menuModel);
        menuTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        menuTable.setRowHeight(24);
        JScrollPane menuScroll = new JScrollPane(menuTable);
        menuScroll.setBorder(BorderFactory.createTitledBorder("Menu"));

        spnQty = new JSpinner(new SpinnerNumberModel(1, 1, 50, 1));
        btnAdd = new JButton("Add to Cart");
        JPanel addPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        addPanel.add(new JLabel("Quantity:"));
        addPanel.add(spnQty);
        addPanel.add(btnAdd);

        btnAddMenuItem = new JButton("+ Add New Menu Item");
        JPanel menuButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        menuButtons.add(btnAddMenuItem);

        JPanel leftBottom = new JPanel(new GridLayout(2, 1));
        leftBottom.add(addPanel);
        leftBottom.add(menuButtons);

        JPanel leftPanel = new JPanel(new BorderLayout(5, 5));
        leftPanel.add(menuScroll, BorderLayout.CENTER);
        leftPanel.add(leftBottom, BorderLayout.SOUTH);

        // ---------- Right: Customer + Cart + Summary ----------
        JPanel customerPanel = new JPanel(new GridLayout(2, 2, 10, 8));
        customerPanel.setBorder(BorderFactory.createTitledBorder("Customer Information"));
        customerPanel.add(new JLabel("Customer Name:"));
        txtCustomerName = new JTextField();
        customerPanel.add(txtCustomerName);
        customerPanel.add(new JLabel("Phone:"));
        txtPhone = new JTextField();
        customerPanel.add(txtPhone);

        cartModel = new DefaultTableModel(
                new String[]{"Item", "Price", "Qty", "Total"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        cartTable = new JTable(cartModel);
        cartTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        cartTable.setRowHeight(24);
        JScrollPane cartScroll = new JScrollPane(cartTable);
        cartScroll.setBorder(BorderFactory.createTitledBorder("Cart"));

        cmbDiscount = new JComboBox<>(new String[]{"0%", "5%", "10%", "15%", "20%"});
        lblSubtotal = new JLabel("0.00 Tk");
        lblDiscount = new JLabel("0.00 Tk");
        lblVat = new JLabel("0.00 Tk");
        lblTotal = new JLabel("0.00 Tk");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 18));

        JPanel summaryPanel = new JPanel(new GridLayout(5, 2, 10, 6));
        summaryPanel.setBorder(BorderFactory.createTitledBorder("Bill Summary"));
        summaryPanel.add(new JLabel("Discount:"));
        summaryPanel.add(cmbDiscount);
        summaryPanel.add(new JLabel("Subtotal:"));
        summaryPanel.add(lblSubtotal);
        summaryPanel.add(new JLabel("Discount Amount:"));
        summaryPanel.add(lblDiscount);
        summaryPanel.add(new JLabel("VAT (" + Order.VAT_RATE + "%):"));
        summaryPanel.add(lblVat);
        summaryPanel.add(new JLabel("GRAND TOTAL:"));
        summaryPanel.add(lblTotal);

        btnRemove = new JButton("Remove Selected");
        btnClearCart = new JButton("Clear Cart");
        JPanel cartButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        cartButtons.add(btnRemove);
        cartButtons.add(btnClearCart);

        JPanel cartBottom = new JPanel(new BorderLayout(5, 5));
        cartBottom.add(cartButtons, BorderLayout.NORTH);
        cartBottom.add(summaryPanel, BorderLayout.CENTER);

        JPanel rightPanel = new JPanel(new BorderLayout(5, 5));
        rightPanel.add(customerPanel, BorderLayout.NORTH);
        rightPanel.add(cartScroll, BorderLayout.CENTER);
        rightPanel.add(cartBottom, BorderLayout.SOUTH);

        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 15, 15));
        centerPanel.add(leftPanel);
        centerPanel.add(rightPanel);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // ---------- Bottom buttons ----------
        btnBill = new JButton("Generate Bill");
        btnNewOrder = new JButton("New Order");
        JPanel bottomPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        bottomPanel.add(btnBill);
        bottomPanel.add(btnNewOrder);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // ---------- Events ----------
        btnAdd.addActionListener(e -> addToCart());
        btnRemove.addActionListener(e -> removeFromCart());
        btnClearCart.addActionListener(e -> clearCart());
        btnBill.addActionListener(e -> generateBill());
        btnNewOrder.addActionListener(e -> newOrder());
        cmbDiscount.addActionListener(e -> updateTotals());
        btnAddMenuItem.addActionListener(e -> addMenuItem());

        refreshMenuTable();
        setVisible(true);
    }

    private void refreshMenuTable() {
        menuModel.setRowCount(0);
        for (MenuItem m : menuService.getAllItems()) {
            menuModel.addRow(new Object[]{
                    m.getId(), m.getName(), m.getCategory(), m.getPrice()
            });
        }
    }

    private void addMenuItem() {
        JTextField txtItemName = new JTextField();
        JComboBox<String> cmbCategory = new JComboBox<>(menuService.getCategories());
        cmbCategory.setEditable(true);
        JTextField txtPrice = new JTextField();

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.add(new JLabel("Item Name:"));
        panel.add(txtItemName);
        panel.add(new JLabel("Category:"));
        panel.add(cmbCategory);
        panel.add(new JLabel("Price (Tk):"));
        panel.add(txtPrice);

        int result = JOptionPane.showConfirmDialog(
                this, panel, "Add New Menu Item",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String name = txtItemName.getText().trim();
        Object selected = cmbCategory.getSelectedItem();
        String category = (selected == null) ? "" : selected.toString().trim();
        String priceText = txtPrice.getText().trim();

        if (name.isEmpty() || category.isEmpty() || priceText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return;
        }

        double price;
        try {
            price = Double.parseDouble(priceText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid price.");
            return;
        }
        if (price <= 0) {
            JOptionPane.showMessageDialog(this, "Price must be greater than 0.");
            return;
        }

        if (menuService.addItem(name, category, price)) {
            refreshMenuTable();
            int last = menuModel.getRowCount() - 1;
            menuTable.setRowSelectionInterval(last, last);
            menuTable.scrollRectToVisible(menuTable.getCellRect(last, 0, true));
            JOptionPane.showMessageDialog(this, "Menu item added successfully!");
        } else {
            JOptionPane.showMessageDialog(this, "This item already exists in the menu!");
        }
    }

    private void refreshCart() {
        cartModel.setRowCount(0);
        for (OrderItem oi : currentOrder.getItems()) {
            cartModel.addRow(new Object[]{
                    oi.getMenuItem().getName(),
                    oi.getMenuItem().getPrice(),
                    oi.getQuantity(),
                    oi.getTotal()
            });
        }
        updateTotals();
    }

    private void updateTotals() {
        String selected = cmbDiscount.getSelectedItem().toString().replace("%", "");
        currentOrder.setDiscountPercent(Double.parseDouble(selected));

        lblSubtotal.setText(String.format("%.2f Tk", currentOrder.getSubtotal()));
        lblDiscount.setText(String.format("%.2f Tk", currentOrder.getDiscountAmount()));
        lblVat.setText(String.format("%.2f Tk", currentOrder.getVatAmount()));
        lblTotal.setText(String.format("%.2f Tk", currentOrder.calculateTotal()));
    }

    private void addToCart() {
        int row = menuTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select an item from the menu.");
            return;
        }
        String id = menuModel.getValueAt(row, 0).toString();
        MenuItem item = menuService.findById(id);
        int qty = (int) spnQty.getValue();

        currentOrder.addItem(item, qty);
        refreshCart();
        spnQty.setValue(1);
    }

    private void removeFromCart() {
        int row = cartTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select an item from the cart.");
            return;
        }
        currentOrder.removeItem(row);
        refreshCart();
    }

    private void clearCart() {
        if (currentOrder.getItems().isEmpty()) {
            return;
        }
        int choice = JOptionPane.showConfirmDialog(
                this, "Remove all items from the cart?",
                "Clear Cart", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            currentOrder.getItems().clear();
            refreshCart();
        }
    }

    private void generateBill() {
        if (currentOrder.getItems().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Cart is empty! Please add items first.");
            return;
        }
        String name = txtCustomerName.getText().trim();
        String phone = txtPhone.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter customer name.");
            return;
        }
        if (!phone.isEmpty() && !phone.matches("\\d{11}")) {
            JOptionPane.showMessageDialog(this, "Phone number must be 11 digits.");
            return;
        }

        currentOrder.setCustomer(new Customer("C" + currentOrder.getOrderId(), name,
                phone.isEmpty() ? "N/A" : phone));

        String bill = billService.generateBill(currentOrder);

        JTextArea area = new JTextArea(bill, 25, 48);
        area.setFont(new Font("Monospaced", Font.PLAIN, 13));
        area.setEditable(false);

        Object[] options = {"Save to File", "Print", "Close"};
        int choice = JOptionPane.showOptionDialog(
                this, new JScrollPane(area),
                "Bill - Order #" + currentOrder.getOrderId(),
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
                null, options, options[0]);

        if (choice == 0) {
            String path = billService.saveBill(currentOrder);
            if (path != null) {
                JOptionPane.showMessageDialog(this, "Bill saved successfully!\n" + path);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to save the bill!");
            }
        } else if (choice == 1) {
            try {
                area.print();
            } catch (java.awt.print.PrinterException ex) {
                JOptionPane.showMessageDialog(this, "Printing failed: " + ex.getMessage());
            }
        }
    }

    private void newOrder() {
        currentOrder = new Order();
        txtCustomerName.setText("");
        txtPhone.setText("");
        cmbDiscount.setSelectedIndex(0);
        spnQty.setValue(1);
        refreshCart();
    }
}