# 🍔 Restaurant Order & Billing System

A desktop application built with **Java Swing** that lets a restaurant cashier take customer orders, manage the menu, apply discounts and VAT, and generate printable or savable bills, all from a clean graphical interface.

The project follows a layered structure (`model`, `service`, `ui`, `main`) and demonstrates core **Object-Oriented Programming** principles.

---

## 📑 Table of Contents

- [Features](#-features)
- [Tech Stack](#-tech-stack)
- [Project Structure](#-project-structure)
- [OOP Concepts Used](#-oop-concepts-used)
- [Getting Started](#-getting-started)
- [How to Use](#-how-to-use)
- [Sample Bill](#-sample-bill)
- [Validation Rules](#-validation-rules)
- [Known Limitations](#-known-limitations)
- [Future Improvements](#-future-improvements)
- [Author](#-author)

---

## ✨ Features

- **Menu management**: browse a ready-made menu of 12 items, and add new items at runtime with an auto-generated ID (`M13`, `M14`, ...).
- **Category support**: pick an existing category from a dropdown or type a brand-new one.
- **Shopping cart**: add items with a chosen quantity; adding the same item again increases its quantity instead of creating a duplicate row.
- **Cart controls**: remove a selected item or clear the whole cart (with confirmation).
- **Live billing**: Subtotal, Discount, VAT and Grand Total update instantly as the cart or discount changes.
- **Discount options**: 0%, 5%, 10%, 15% or 20%.
- **VAT calculation**: a fixed 5% VAT applied after the discount.
- **Bill preview**: a formatted, receipt-style bill is shown before saving or printing.
- **Save to file**: each bill is saved as a `.txt` file inside a `bills/` folder.
- **Print support**: send the bill straight to a printer (or "Microsoft Print to PDF").
- **New order flow**: reset the cart, customer details and discount with a single click; each order gets a unique Order Number.
- **Input validation**: friendly messages for empty carts, missing names, invalid phone numbers and invalid prices.

---

## 🛠 Tech Stack

| Component | Details |
|---|---|
| Language | Java (JDK 17 or later) |
| GUI Toolkit | Java Swing / AWT |
| IDE | Eclipse IDE |
| Storage | Plain text files (`.txt`) for saved bills |
| Build | No external libraries or build tools required |

---

## 📂 Project Structure

```
RestaurantOrderSystem
└── src
    ├── main
    │   └── Main.java               # Application entry point
    ├── model
    │   ├── Person.java             # Abstract base class
    │   ├── Customer.java           # Extends Person
    │   ├── MenuItem.java           # A single food item
    │   ├── OrderItem.java          # Menu item + quantity
    │   ├── Billable.java           # Interface
    │   └── Order.java              # Cart, discount, VAT, totals
    ├── service
    │   ├── MenuService.java        # Menu data and add/search logic
    │   └── BillService.java        # Bill formatting and file saving
    └── ui
        └── RestaurantGUI.java      # Swing user interface
```

At runtime the app also creates:

```
bills/
└── Bill_1001.txt                   # Generated when a bill is saved
```

---

## 🧠 OOP Concepts Used

| Concept | Where it is used |
|---|---|
| **Abstraction** | `Person` is an abstract class with an abstract `displayDetails()` method |
| **Inheritance** | `Customer extends Person` |
| **Polymorphism** | `Customer` overrides `displayDetails()`; `Order` is treated as a `Billable` |
| **Interface** | `Billable` declares `calculateTotal()`, implemented by `Order` |
| **Encapsulation** | Private fields with public getters and setters in all model classes |
| **Separation of concerns** | Model (data), Service (business logic) and UI (presentation) are kept in separate packages |

---

## 🚀 Getting Started

### Prerequisites

- **JDK 17** or newer
- **Eclipse IDE** for Java Developers (or any Java IDE)

### Run in Eclipse

1. **Clone the repository**
   ```bash
   git clone https://github.com/mkrafiul13453/RestaurentOrderMangement.git
   ```
2. In Eclipse, go to **File → Import → General → Existing Projects into Workspace**.
3. Browse to the cloned folder and click **Finish**.
4. Make sure the project does **not** contain a `module-info.java` file. If it does, delete it, otherwise Swing classes may not be resolved.
5. Run **Project → Clean...** to rebuild the project.
6. Right-click `src/main/Main.java` → **Run As → Java Application**.

### Run from the command line

```bash
cd RestaurentOrderMangement
mkdir out
javac -d out src/model/*.java src/service/*.java src/ui/*.java src/main/*.java
java -cp out main.Main
```

---

## 📖 How to Use

1. **Select an item** from the Menu table on the left.
2. Choose a **quantity** and click **Add to Cart**.
3. Repeat for every item the customer orders.
4. Pick a **discount** from the dropdown if applicable. Totals update automatically.
5. Enter the **Customer Name** (required) and **Phone** (optional, 11 digits).
6. Click **Generate Bill** to preview the receipt, then choose:
   - **Save to File**: saves `bills/Bill_<OrderNo>.txt`
   - **Print**: opens the printer dialog
   - **Close**: dismisses the preview
7. Click **New Order** to start fresh for the next customer.

### Adding a new menu item

1. Click **+ Add New Menu Item** below the menu table.
2. Enter the item name, choose or type a category, and enter the price.
3. Click **OK**. The item appears at the end of the menu and is auto-selected, ready to add to the cart.

---

## 🧾 Sample Bill

```
================================================
           TASTY BITES RESTAURANT
        Customer Bill / Invoice
================================================
Order No : 1001
Date     : 14-12-2026 08:30 PM
Customer : Rafiul
Phone    : 01700000000
------------------------------------------------
Item                   Qty      Price      Total
------------------------------------------------
Chicken Burger           2     180.00     360.00
French Fries             1     120.00     120.00
Coca Cola                2      40.00      80.00
------------------------------------------------
Subtotal:                              560.00
Discount (10.0%):                      -56.00
VAT (5.0%):                             25.20
------------------------------------------------
GRAND TOTAL:                         529.20 Tk
================================================
      Thank you! Please visit again.
================================================
```

---

## ✅ Validation Rules

| Field | Rule |
|---|---|
| Cart | Must contain at least one item to generate a bill |
| Customer Name | Required |
| Phone | Optional, but must be exactly 11 digits if provided |
| New item name | Required and must be unique (case-insensitive) |
| New item category | Required |
| New item price | Must be a valid number greater than 0 |

---

## ⚠️ Known Limitations

- **No persistent storage**: menu items added at runtime and order history are lost when the application closes. Only saved bill files remain.
- **Order numbers restart at 1001** each time the program runs, so a new bill may overwrite an older file with the same name.
- Prices are shown in **Taka (Tk)**, and the restaurant name on the bill is hard-coded.

---

## 🔮 Future Improvements

- [ ] Save and load the menu from a file or database
- [ ] Edit and delete existing menu items
- [ ] Order History tab to review past orders
- [ ] Timestamp in bill file names to prevent overwriting
- [ ] Custom exceptions (e.g. `EmptyCartException`)
- [ ] Table number and Dine-in / Takeaway options
- [ ] Daily sales report
- [ ] Dark / Light theme toggle

---

## 👤 Author

**Md. Rafiul** ([@mkrafiul13453](https://github.com/mkrafiul13453))

Built as a Java OOP academic project.

---

## 📄 License

This project is created for educational purposes. Feel free to use it as a reference for learning.
