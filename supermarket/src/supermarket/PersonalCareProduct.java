package supermarket;

public class PersonalCareProduct extends InventoryManager {

    private String skinType;

    public PersonalCareProduct() {
        super();
        this.skinType = "All";
    }

    public PersonalCareProduct(String productId, String productName,
                               double price, int quantity,
                               String supplierName, String storageLocation,
                               String skinType) {
        super(productId, productName, price, quantity, "Personal Care", supplierName, storageLocation);
        this.skinType = skinType;
    }

    public String getSkinType()             { return skinType; }
    public void   setSkinType(String type)  { this.skinType = type; }

    @Override
    public double calculateDiscount() {

        return getPrice() * 0.08;
    }

    @Override
    public boolean validateProduct() {
        return super.validateProduct()
            && skinType != null && !skinType.isEmpty();
    }

    @Override
    public String getCategoryDescription() {
        return "Personal care product. Suitable for: " + skinType + " skin type";
    }

    @Override
    public String generateReport() {
        return super.generateReport() + "\n  Skin Type : " + skinType;
    }

    @Override
    public String toString() {
        return super.toString() + "\n  Skin Type : " + skinType;
    }
}
