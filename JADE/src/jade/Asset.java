package jade;

public class Asset {
    private String id;
    private String name;
    private String type;
    private double currentPrice;
    private int availableQuantity;
    
    public Asset(String id, String name, String type, double currentPrice, int availableQuantity) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.currentPrice = currentPrice;
        this.availableQuantity = availableQuantity;
    }
    
    // Getters and setters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public double getCurrentPrice() { return currentPrice; }
    public int getAvailableQuantity() { return availableQuantity; }
    
    public void setCurrentPrice(double currentPrice) { this.currentPrice = currentPrice; }
    public void setAvailableQuantity(int availableQuantity) { this.availableQuantity = availableQuantity; }
    
    @Override
    public String toString() {
        return String.format("Asset{id=%s, name=%s, type=%s, price=%.2f, quantity=%d}",
                id, name, type, currentPrice, availableQuantity);
    }
}