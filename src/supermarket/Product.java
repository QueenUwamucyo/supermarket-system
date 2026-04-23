package supermarket;

public abstract class Product {


    private String productId;
    private String productName;
    private double price;
    private int quantity;
    private String category;


    public Product() {
        this.productId   = "N/A";
        this.productName = "Unknown";
        this.price       = 0.0;
        this.quantity    = 0;
        this.category    = "General";
    }


    public Product(String productId, String productName,
                   double price, int quantity, String category) {
        this.productId   = productId;
        this.productName = productName;
        this.price       = price;
        this.quantity    = quantity;
        this.category    = category;
    }


    public String getProductId()   { return productId; }
    public String getProductName() { return productName; }
    public double getPrice()       { return price; }
    public int    getQuantity()    { return quantity; }
    public String getCategory()    { return category; }


    public void setProductId(String productId)     { this.productId = productId; }
    public void setProductName(String productName) { this.productName = productName; }
    public void setPrice(double price)             { this.price = price; }
    public void setQuantity(int quantity)          { this.quantity = quantity; }
    public void setCategory(String category)       { this.category = category; }


    public abstract double calculateDiscount();
    public abstract double applyTax();
    public abstract boolean checkAvailability();
    public abstract double calculateTotalValue();
    public abstract void updateStock(int amount);
    public abstract boolean validateProduct();
    public abstract String generateReport();
    public abstract String getCategoryDescription();


    @Override
    public String toString() {
        return "=== Product Details ===" +
               "\n  ID       : " + productId +
               "\n  Name     : " + productName +
               "\n  Price    : $" + String.format("%.2f", price) +
               "\n  Quantity : " + quantity +
               "\n  Category : " + category;
    }
}
