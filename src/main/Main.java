package main;

import javax.swing.SwingUtilities;
import ui.RestaurantGUI;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new RestaurantGUI();
        });
    }
}