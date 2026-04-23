package supermarket;

public class ClothingProduct extends InventoryManager {

    private String size;

    public ClothingProduct() {
        super();
        this.size = "One Size";
    }

    public ClothingProduct(String productId, String productName,
                           double price, int quantity,
                           String supplierName, String storageLocation,
                           String size) {
        super(productId, productName, price, quantity, "Clothing", supplierName, storageLocation);
        this.size = size;
    }

    public String getSize()           { return size; }
    public void   setSize(String size){ this.size = size; }

    @Override
    public double calculateDiscount() {

        return getPrice() * 0.12;
    }

    @Override
    public boolean validateProduct() {
        return super.validateProduct()
            && size != null && !size.isEmpty();
    }

    @Override
    public String getCategoryDescription() {
        return "Clothing item. Size: " + size;
    }

    @Override
    public String generateReport() {
        return super.generateReport() + "\n  Size      : " + size;
    }

    @Override
    public String toString() {
        return super.toString() + "\n  Size      : " + size;
    }
}
