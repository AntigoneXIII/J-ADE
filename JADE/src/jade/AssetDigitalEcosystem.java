package jade;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AssetDigitalEcosystem {
    
    private static List<User> users = new ArrayList<>();
    private static List<Asset> assets = new ArrayList<>();
    private static List<Transaction> transactions = new ArrayList<>();
    private static User currentUser = null;
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        initializeSampleData();
        showMainMenu();
    }
    
    private static void initializeSampleData() {
        // Create sample users
        users.add(new User("admin", "admin123", "admin@asseteco.com", "System Administrator"));
        users.add(new User("tblomfield", "password123", "thomasdavidblomfield@icloud.com", "Tom Blomfield"));
        
        // Create sample assets
        assets.add(new Asset("AST001", "Apple Stock", "STOCK", 150.50, 100));
        assets.add(new Asset("AST002", "Google Stock", "STOCK", 2750.80, 50));
        assets.add(new Asset("AST003", "Real Estate Property", "REAL_ESTATE", 500000.00, 1));
        assets.add(new Asset("AST004", "Gold ETF", "COMMODITY", 1800.25, 200));
        assets.add(new Asset("AST005", "Bitcoin", "CRYPTO", 111353.40, 1));
    }
    
    private static void showMainMenu() {
        while (true) {
            System.out.println("\n=== Asset Digital Ecosystem ===");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1 -> login();
                case 2 -> register();
                case 3 -> {
                    System.out.println("Thank you for using Asset Digital Ecosystem!");
                    return;
                }
                default -> System.out.println("Invalid option!");
            }
        }
    }
    
    private static void login() {
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                currentUser = user;
                showDashboard();
                return;
            }
        }
        System.out.println("Invalid credentials!");
    }
    
    private static void register() {
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Full Name: ");
        String fullName = scanner.nextLine();
        
        users.add(new User(username, password, email, fullName));
        System.out.println("Registration successful!");
    }
    
    private static void showDashboard() {
        while (currentUser != null) {
            System.out.println("\n=== Dashboard - Welcome " + currentUser.getFullName() + " ===");
            System.out.println("1. View Portfolio");
            System.out.println("2. Buy Asset");
            System.out.println("3. Sell Asset");
            System.out.println("4. View Transactions");
            System.out.println("5. Asset Analytics");
            System.out.println("6. Logout");
            System.out.print("Choose option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1 -> viewPortfolio();
                case 2 -> buyAsset();
                case 3 -> sellAsset();
                case 4 -> viewTransactions();
                case 5 -> showAnalytics();
                case 6 -> {
                    currentUser = null;
                    System.out.println("Logged out successfully!");
                }
                default -> System.out.println("Invalid option!");
            }
        }
    }
    
    private static void viewPortfolio() {
        System.out.println("\n=== Your Portfolio ===");
        double totalValue = 0;
        
        for (Transaction transaction : transactions) {
            if (transaction.getUserId().equals(currentUser.getUsername())) {
                Asset asset = findAssetById(transaction.getAssetId());
                if (asset != null) {
                    double value = asset.getCurrentPrice() * transaction.getQuantity();
                    totalValue += value;
                    System.out.printf("%s: %d units @ $%.2f = $%.2f%n",
                            asset.getName(), transaction.getQuantity(),
                            asset.getCurrentPrice(), value);
                }
            }
        }
        System.out.printf("Total Portfolio Value: $%.2f%n", totalValue);
    }
    
    private static void buyAsset() {
        System.out.println("\n=== Available Assets ===");
        for (Asset asset : assets) {
            System.out.printf("%s - %s: $%.2f%n",
                    asset.getId(), asset.getName(), asset.getCurrentPrice());
        }
        
        System.out.print("Enter Asset ID to buy: ");
        String assetId = scanner.nextLine();
        System.out.print("Quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();
        
        Asset asset = findAssetById(assetId);
        if (asset != null) {
            double totalCost = asset.getCurrentPrice() * quantity;
            Transaction transaction = new Transaction(
                "TXN" + System.currentTimeMillis(),
                currentUser.getUsername(),
                assetId,
                "BUY",
                quantity,
                asset.getCurrentPrice(),
                totalCost
            );
            transactions.add(transaction);
            System.out.printf("Purchase successful! Total: $%.2f%n", totalCost);
        } else {
            System.out.println("Asset not found!");
        }
    }
    
    private static void sellAsset() {
        // Implementation similar to buyAsset
        System.out.println("Sell functionality to be implemented");
    }
    
    private static void viewTransactions() {
        System.out.println("\n=== Your Transactions ===");
        for (Transaction transaction : transactions) {
            if (transaction.getUserId().equals(currentUser.getUsername())) {
                System.out.println(transaction);
            }
        }
    }
    
    private static void showAnalytics() {
        System.out.println("\n=== Portfolio Analytics ===");
        // Basic analytics implementation
        System.out.println("Analytics dashboard to be implemented");
    }
    
    private static Asset findAssetById(String id) {
        for (Asset asset : assets) {
            if (asset.getId().equals(id)) {
                return asset;
            }
        }
        return null;
    }
}