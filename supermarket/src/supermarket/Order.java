package supermarket;

public class Order {

    private String  orderId;
    private InventoryManager product;
    private int     quantityPurchased;
    private double  totalPrice;


    public Order() {
        this.orderId           = "ORD000";
        this.product           = null;
        this.quantityPurchased = 0;
        this.totalPrice        = 0.0;
    }


    public Order(String orderId, InventoryManager product, int quantityPurchased) {
        this.orderId           = orderId;
        this.product           = product;
        this.quantityPurchased = quantityPurchased;
        this.totalPrice        = calculateTotalPrice();
    }


    public String           getOrderId()           { return orderId; }
    public InventoryManager getProduct()           { return product; }
    public int              getQuantityPurchased() { return quantityPurchased; }
    public double           getTotalPrice()        { return totalPrice; }


    public void setOrderId(String orderId)                   { this.orderId = orderId; }
    public void setProduct(InventoryManager product)         { this.product = product; }
    public void setQuantityPurchased(int quantityPurchased)  {
        this.quantityPurchased = quantityPurchased;
        this.totalPrice = calculateTotalPrice(); // recalculate when qty changes
    }


    public double calculateTotalPrice() {
        if (product == null) return 0.0;
        // Final price per unit (after discount and tax) x quantity
        return product.calculateFinalPrice() * quantityPurchased;
    }


    @Override
    public String toString() {
        String productName = (product != null) ? product.getProductName() : "N/A";
        return "=== Order Summary ===" +
               "\n  Order ID  : " + orderId +
               "\n  Product   : " + productName +
               "\n  Qty Bought: " + quantityPurchased +
               "\n  Total     : $" + String.format("%.2f", totalPrice);
    }
}
