package jade;


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private String id;
    private String userId;
    private String assetId;
    private String type;
    private int quantity;
    private double pricePerUnit;
    private double totalAmount;
    private LocalDateTime timestamp;
    
    public Transaction(String id, String userId, String assetId, String type, 
                      int quantity, double pricePerUnit, double totalAmount) {
        this.id = id;
        this.userId = userId;
        this.assetId = assetId;
        this.type = type;
        this.quantity = quantity;
        this.pricePerUnit = pricePerUnit;
        this.totalAmount = totalAmount;
        this.timestamp = LocalDateTime.now();
    }
    
    // Getters
    public String getId() { return id; }
    public String getUserId() { return userId; }
    public String getAssetId() { return assetId; }
    public String getType() { return type; }
    public int getQuantity() { return quantity; }
    public double getPricePerUnit() { return pricePerUnit; }
    public double getTotalAmount() { return totalAmount; }
    public LocalDateTime getTimestamp() { return timestamp; }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format("Transaction{id=%s, type=%s, asset=%s, quantity=%d, amount=%.2f, time=%s}",
                id, type, assetId, quantity, totalAmount, timestamp.format(formatter));
    }
}
