package jade;

import java.util.List;

public class PortfolioAnalytics {
    
    public static double calculateTotalPortfolioValue(List<Transaction> transactions, List<Asset> assets) {
        double totalValue = 0;
        for (Transaction transaction : transactions) {
            Asset asset = findAsset(assets, transaction.getAssetId());
            if (asset != null && transaction.getType().equals("BUY")) {
                totalValue += asset.getCurrentPrice() * transaction.getQuantity();
            }
        }
        return totalValue;
    }
    
    public static void generatePortfolioReport(List<Transaction> transactions, List<Asset> assets) {
        System.out.println("\n=== Portfolio Analysis Report ===");
        System.out.printf("Total Value: $%.2f%n", calculateTotalPortfolioValue(transactions, assets));
        System.out.println("Asset Distribution:");
        
        // Implementation for asset distribution analysis
    }
    
    private static Asset findAsset(List<Asset> assets, String assetId) {
        for (Asset asset : assets) {
            if (asset.getId().equals(assetId)) {
                return asset;
            }
        }
        return null;
    }
}