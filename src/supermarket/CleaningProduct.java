package supermarket;

public class CleaningProduct extends InventoryManager {

    private boolean isHazardous;

    public CleaningProduct() {
        super();
        this.isHazardous = false;
    }

    public CleaningProduct(String productId, String productName,
                           double price, int quantity,
                           String supplierName, String storageLocation,
                           boolean isHazardous) {
        super(productId, productName, price, quantity, "Cleaning", supplierName, storageLocation);
        this.isHazardous = isHazardous;
    }

    public boolean isHazardous()              { return isHazardous; }
    public void    setHazardous(boolean flag) { this.isHazardous = flag; }

    @Override
    public double calculateDiscount() {

        return isHazardous ? 0.0 : getPrice() * 0.05;
    }

    @Override
    public boolean validateProduct() {
        return super.validateProduct();
    }

    @Override
    public String getCategoryDescription() {
        return "Cleaning product. Hazardous: " + (isHazardous ? "YES – handle with care" : "No");
    }

    @Override
    public String generateReport() {
        return super.generateReport() +
               "\n  Hazardous : " + (isHazardous ? "YES" : "No");
    }

    @Override
    public String toString() {
        return super.toString() +
               "\n  Hazardous : " + (isHazardous ? "YES" : "No");
    }
}
