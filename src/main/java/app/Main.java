package app;
// package for application entry point

import java.util.Scanner;
import logistics.*;             // imports for logistics classes
import orders.Order;            // order record
import ui.*;                    // ui interfaces
import ui.light.LightUIFactory; // light theme factory
import ui.dark.DarkUIFactory;   // dark theme factory

/**
 * Entry point of the program with Factory Method + Abstract Factory.
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Ask user for UI theme
        System.out.print("Choose theme (light/dark): ");
        String themeChoice = sc.nextLine().trim().toLowerCase();

        UIFactory uiFactory;
        if (themeChoice.equals("dark")) {
            uiFactory = new DarkUIFactory();
        } else {
            uiFactory = new LightUIFactory();
        }

        // 2. Ask user for logistics type
        System.out.print("Choose logistics (road/sea/air): ");
        String logChoice = sc.nextLine().trim().toLowerCase();

        Logistics logistics;
        switch (logChoice) {
            case "sea" -> logistics = new SeaLogistics();
            case "air" -> logistics = new AirLogistics();
            default -> logistics = new RoadLogistics(); // fallback
        }

        // 3. Ask user for order details
        System.out.print("Enter item name: ");
        String item = sc.nextLine();

        System.out.print("Enter distance (km): ");
        double distance = sc.nextDouble();

        System.out.print("Enter weight (kg): ");
        double weight = sc.nextDouble();

        Order order = new Order(item, distance, weight);

        // 4. Process order with chosen logistics
        String result = logistics.process(order);

        // 5. Render UI with chosen theme
        Button button = uiFactory.createButton();
        Checkbox checkbox = uiFactory.createCheckbox();

        // 6. Print result
        System.out.println("=== LOGISTICS APP ===");
        System.out.println(button.render());
        System.out.println(checkbox.render());
        System.out.println(result);
    }
}