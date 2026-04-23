package supermarket;

public class BeverageProduct extends InventoryManager {

    private int volumeMl;

    public BeverageProduct() {
        super();
        this.volumeMl = 0;
    }

    public BeverageProduct(String productId, String productName,
                           double price, int quantity,
                           String supplierName, String storageLocation,
                           int volumeMl) {
        super(productId, productName, price, quantity, "Beverage", supplierName, storageLocation);
        this.volumeMl = volumeMl;
    }

    public int  getVolumeMl()          { return volumeMl; }
    public void setVolumeMl(int vol)   { this.volumeMl = vol; }

    @Override
    public double calculateDiscount() {

        return getPrice() * 0.07;
    }

    @Override
    public boolean validateProduct() {
        return super.validateProduct() && volumeMl > 0;
    }

    @Override
    public String getCategoryDescription() {
        return "Beverage product. Volume: " + volumeMl + " ml";
    }

    @Override
    public String generateReport() {
        return super.generateReport() + "\n  Volume    : " + volumeMl + " ml";
    }

    @Override
    public String toString() {
        return super.toString() + "\n  Volume    : " + volumeMl + " ml";
    }
}
