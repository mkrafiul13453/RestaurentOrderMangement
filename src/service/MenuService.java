package service;

import java.util.ArrayList;
import model.MenuItem;

public class MenuService {
    private ArrayList<MenuItem> menu = new ArrayList<>();

    public MenuService() {
        loadDefaultMenu();
    }

    private void loadDefaultMenu() {
        menu.add(new MenuItem("M01", "Chicken Burger", "Fast Food", 180));
        menu.add(new MenuItem("M02", "Beef Burger", "Fast Food", 220));
        menu.add(new MenuItem("M03", "French Fries", "Fast Food", 120));
        menu.add(new MenuItem("M04", "Chicken Pizza (8\")", "Pizza", 450));
        menu.add(new MenuItem("M05", "Beef Pizza (8\")", "Pizza", 520));
        menu.add(new MenuItem("M06", "Chicken Biryani", "Rice", 250));
        menu.add(new MenuItem("M07", "Kacchi Biryani", "Rice", 350));
        menu.add(new MenuItem("M08", "Grilled Chicken", "Main Course", 380));
        menu.add(new MenuItem("M09", "Coca Cola", "Drinks", 40));
        menu.add(new MenuItem("M10", "Mango Juice", "Drinks", 80));
        menu.add(new MenuItem("M11", "Borhani", "Drinks", 60));
        menu.add(new MenuItem("M12", "Chocolate Ice Cream", "Dessert", 100));
    }

    public ArrayList<MenuItem> getAllItems() {
        return menu;
    }

    public MenuItem findById(String id) {
        for (MenuItem m : menu) {
            if (m.getId().equalsIgnoreCase(id)) {
                return m;
            }
        }
        return null;
    }
    // নতুন আইটেম যোগ করে। একই নামের আইটেম থাকলে false ফেরত দেয়
    public boolean addItem(String name, String category, double price) {
        if (findByName(name) != null) {
            return false;
        }
        menu.add(new MenuItem(generateNextId(), name, category, price));
        return true;
    }

    public MenuItem findByName(String name) {
        for (MenuItem m : menu) {
            if (m.getName().equalsIgnoreCase(name)) {
                return m;
            }
        }
        return null;
    }

    private String generateNextId() {
        int max = 0;
        for (MenuItem m : menu) {
            try {
                int n = Integer.parseInt(m.getId().substring(1));
                if (n > max) {
                    max = n;
                }
            } catch (NumberFormatException e) {
                // ignore
            }
        }
        return String.format("M%02d", max + 1);
    }

    public String[] getCategories() {
        ArrayList<String> cats = new ArrayList<>();
        for (MenuItem m : menu) {
            if (!cats.contains(m.getCategory())) {
                cats.add(m.getCategory());
            }
        }
        return cats.toArray(new String[0]);
    }
}
