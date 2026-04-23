package supermarket;

public class FoodProduct extends InventoryManager {

    private String expiryDate; // e.g. "2025-12-31"


    public FoodProduct() {
        super();
        this.expiryDate = "N/A";
    }


    public FoodProduct(String productId, String productName,
                       double price, int quantity,
                       String supplierName, String storageLocation,
                       String expiryDate) {
        super(productId, productName, price, quantity, "Food", supplierName, storageLocation);
        this.expiryDate = expiryDate;
    }


    public String getExpiryDate()            { return expiryDate; }
    public void   setExpiryDate(String date) { this.expiryDate = date; }



    @Override
    public double calculateDiscount() {

        return getPrice() * 0.10;
    }

    @Override
    public boolean validateProduct() {

        return super.validateProduct()
            && expiryDate != null
            && !expiryDate.isEmpty()
            && !expiryDate.equals("N/A");
    }

    @Override
    public String getCategoryDescription() {
        return "Food product. Expires on: " + expiryDate;
    }

    @Override
    public String generateReport() {
        return super.generateReport() + "\n  Expiry    : " + expiryDate;
    }

    @Override
    public String toString() {
        return super.toString() + "\n  Expiry    : " + expiryDate;
    }
}
