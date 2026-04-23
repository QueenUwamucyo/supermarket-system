package supermarket;

public class InventoryManager extends Product implements Sellable {


    private String supplierName;
    private String storageLocation;


    protected static final double TAX_RATE      = 0.16; // 16%
    protected static final double DISCOUNT_RATE = 0.05; // 5%


    public InventoryManager() {
        super();
        this.supplierName    = "Unknown Supplier";
        this.storageLocation = "Warehouse A";
    }


    public InventoryManager(String productId, String productName,
                            double price, int quantity, String category,
                            String supplierName, String storageLocation) {
        super(productId, productName, price, quantity, category);
        this.supplierName    = supplierName;
        this.storageLocation = storageLocation;
    }


    public String getSupplierName()    { return supplierName; }
    public String getStorageLocation() { return storageLocation; }

    public void setSupplierName(String supplierName)       { this.supplierName = supplierName; }
    public void setStorageLocation(String storageLocation) { this.storageLocation = storageLocation; }



    @Override
    public double calculateDiscount() {
        // 5% discount on the price
        return getPrice() * DISCOUNT_RATE;
    }

    @Override
    public double applyTax() {
        // Price + 16% tax
        return getPrice() * (1 + TAX_RATE);
    }

    @Override
    public boolean checkAvailability() {
        return getQuantity() > 0;
    }

    @Override
    public double calculateTotalValue() {
        // Total value = price * quantity in stock
        return getPrice() * getQuantity();
    }

    @Override
    public void updateStock(int amount) {
        // amount can be positive (restock) or negative (sold)
        int newQty = getQuantity() + amount;
        if (newQty < 0) {
            System.out.println("  [Warning] Not enough stock! Current: " + getQuantity());
        } else {
            setQuantity(newQty);
            System.out.println("  Stock updated. New quantity: " + newQty);
        }
    }

    @Override
    public boolean validateProduct() {
        // A product is valid if it has an ID, a name, and a positive price
        return getProductId() != null && !getProductId().isEmpty()
            && getProductName() != null && !getProductName().isEmpty()
            && getPrice() > 0;
    }

    @Override
    public String generateReport() {
        return "--- Inventory Report ---" +
               "\n  Product   : " + getProductName() +
               "\n  ID        : " + getProductId() +
               "\n  Category  : " + getCategory() +
               "\n  Price     : $" + String.format("%.2f", getPrice()) +
               "\n  Quantity  : " + getQuantity() +
               "\n  Total Val : $" + String.format("%.2f", calculateTotalValue()) +
               "\n  Supplier  : " + supplierName +
               "\n  Location  : " + storageLocation;
    }

    @Override
    public String getCategoryDescription() {
        return "General inventory item in category: " + getCategory();
    }



    @Override
    public void processSale(int quantitySold) {
        if (quantitySold <= 0) {
            System.out.println("  [Error] Quantity sold must be greater than zero.");
            return;
        }
        if (quantitySold > getQuantity()) {
            System.out.println("  [Error] Not enough stock. Available: " + getQuantity());
            return;
        }
        updateStock(-quantitySold);
        System.out.println("  Sale processed: " + quantitySold + " unit(s) of " + getProductName());
    }

    @Override
    public double calculateFinalPrice() {
        // Final price = (price - discount) + tax
        double discounted = getPrice() - calculateDiscount();
        return discounted * (1 + TAX_RATE);
    }

    @Override
    public void printReceipt(Customer customer, Order order) {
        System.out.println("\n========================================");
        System.out.println("           SUPERMARKET RECEIPT          ");
        System.out.println("========================================");
        System.out.println("  Customer  : " + customer.getCustomerName());
        System.out.println("  Phone     : " + customer.getPhoneNumber());
        System.out.println("  Product   : " + getProductName());
        System.out.println("  Unit Price: $" + String.format("%.2f", getPrice()));
        System.out.println("  Discount  : $" + String.format("%.2f", calculateDiscount()));
        System.out.println("  Tax (16%) : $" + String.format("%.2f", getPrice() * TAX_RATE));
        System.out.println("  Qty Bought: " + order.getQuantityPurchased());
        System.out.println("  TOTAL     : $" + String.format("%.2f", order.getTotalPrice()));
        System.out.println("========================================");
        System.out.println("       Thank you for shopping with us!  ");
        System.out.println("========================================\n");
    }


    @Override
    public String toString() {
        return super.toString() +
               "\n  Supplier : " + supplierName +
               "\n  Location : " + storageLocation;
    }
}
