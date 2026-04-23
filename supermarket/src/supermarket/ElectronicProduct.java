package supermarket;

public class ElectronicProduct extends InventoryManager {

    private int warrantyYears;

    public ElectronicProduct() {
        super();
        this.warrantyYears = 0;
    }

    public ElectronicProduct(String productId, String productName,
                             double price, int quantity,
                             String supplierName, String storageLocation,
                             int warrantyYears) {
        super(productId, productName, price, quantity, "Electronics", supplierName, storageLocation);
        this.warrantyYears = warrantyYears;
    }

    public int  getWarrantyYears()           { return warrantyYears; }
    public void setWarrantyYears(int years)  { this.warrantyYears = years; }

    @Override
    public double calculateDiscount() {

        return getPrice() * 0.03;
    }

    @Override
    public double applyTax() {

        return getPrice() * 1.18;
    }

    @Override
    public boolean validateProduct() {
        return super.validateProduct() && warrantyYears >= 0;
    }

    @Override
    public String getCategoryDescription() {
        return "Electronic product. Warranty: " + warrantyYears + " year(s)";
    }

    @Override
    public String generateReport() {
        return super.generateReport() + "\n  Warranty  : " + warrantyYears + " yr(s)";
    }

    @Override
    public String toString() {
        return super.toString() + "\n  Warranty  : " + warrantyYears + " yr(s)";
    }
}
