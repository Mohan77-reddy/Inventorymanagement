import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

// Class representing an Item in the Inventory
class Product {
    String id;
    String name;
    int quantity;
    double price;

    public Product(String id, String name, int quantity, double price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }
}

public class Main {
    public static void main(String[] args) {
        // Using BufferedReader and StringTokenizer for Fast I/O
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer tokenizer = null;

        // Inventory mapping: Product ID -> Product Object
        Map<String, Product> inventory = new HashMap<>();

        System.out.println("=== CodeChef Inventory Management System ===");
        boolean running = true;

        while (running) {
            System.out.println("\nSelect Menu:");
            System.out.println("1. Add/Update Product");
            System.out.println("2. Remove Product");
            System.out.println("3. Check Stock/View Product");
            System.out.println("4. Display Full Inventory");
            System.out.println("5. Exit");
            System.out.print("Enter command choice (1-5): ");

            try {
                String line = reader.readLine();
                if (line == null) break;
                tokenizer = new StringTokenizer(line);
                
                if (!tokenizer.hasMoreTokens()) continue;
                int choice = Integer.parseInt(tokenizer.nextToken());

                switch (choice) {
                    case 1:
                        // Add or Update Product
                        System.out.println("\nEnter Details (Format: ID Name Quantity Price):");
                        System.out.print("Input: ");
                        String detailsLine = reader.readLine();
                        if (detailsLine == null) break;
                        
                        tokenizer = new StringTokenizer(detailsLine);
                        if (tokenizer.countTokens() < 4) {
                            System.out.println("Error: Missing parameters. Please provide ID, Name, Quantity, and Price.");
                            break;
                        }
                        
                        String id = tokenizer.nextToken().trim();
                        String name = tokenizer.nextToken().trim();
                        int quantity = Integer.parseInt(tokenizer.nextToken());
                        double price = Double.parseDouble(tokenizer.nextToken());

                        // If product already exists, update it; otherwise, add new
                        if (inventory.containsKey(id)) {
                            Product existing = inventory.get(id);
                            existing.name = name;
                            existing.quantity = quantity;
                            existing.price = price;
                            System.out.println("Product ID " + id + " updated successfully!");
                        } else {
                            inventory.put(id, new Product(id, name, quantity, price));
                            System.out.println("Product added to inventory successfully!");
                        }
                        break;

                    case 2:
                        // Remove Product
                        System.out.print("\nEnter Product ID to remove: ");
                        String removeId = reader.readLine().trim();
                        
                        if (inventory.containsKey(removeId)) {
                            inventory.remove(removeId);
                            System.out.println("Product removed successfully.");
                        } else {
                            System.out.println("Error: Product ID not found.");
                        }
                        break;

                    case 3:
                        // Check Stock / Search
                        System.out.print("\nEnter Product ID to search: ");
                        String searchId = reader.readLine().trim();
                        
                        if (inventory.containsKey(searchId)) {
                            Product p = inventory.get(searchId);
                            System.out.println("\n--- Product Found ---");
                            System.out.println("ID: " + p.id);
                            System.out.println("Name: " + p.name);
                            System.out.println("Stock Quantity: " + p.quantity);
                            System.out.println("Price per Unit: $" + p.price);
                            System.out.println("Total Inventory Value: $" + (p.quantity * p.price));
                        } else {
                            System.out.println("Error: Product ID not found.");
                        }
                        break;

                    case 4:
                        // Display Full Inventory
                        System.out.println("\n--- Current Inventory Status ---");
                        if (inventory.isEmpty()) {
                            System.out.println("Inventory is currently empty.");
                        } else {
                            double totalWarehouseValue = 0;
                            System.out.printf("%-10s %-20s %-10s %-10s %-10s\n", "ID", "Name", "Qty", "Price", "Total");
                            System.out.println("------------------------------------------------------------------");
                            for (Product p : inventory.values()) {
                                double totalVal = p.quantity * p.price;
                                totalWarehouseValue += totalVal;
                                System.out.printf("%-10s %-20s %-10d $%-9.2f $%-9.2f\n", p.id, p.name, p.quantity, p.price, totalVal);
                            }
                            System.out.println("------------------------------------------------------------------");
                            System.out.printf("Total Cumulative Inventory Value: $%.2f\n", totalWarehouseValue);
                        }
                        break;

                    case 5:
                        // Exit
                        running = false;
                        System.out.println("Exiting System. Evaluation completed.");
                        break;

                    default:
                        System.out.println("Invalid execution token. Pick a number from 1 to 5.");
                }
            } catch (IOException | NumberFormatException e) {
                System.out.println("Input parsing error. Please check your data format.");
            }
        }
    }
}