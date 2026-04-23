package supermarket;


public class ProductFactory {
    public static InventoryManager createProduct(
            String category,
            String productId,
            String productName,
            double price,
            int    quantity,
            String supplierName,
            String storageLocation,
            String extraInfo) {


        String cat = category.trim().toLowerCase().replaceAll("\\s", "");

        switch (cat) {

            case "food":

                return new FoodProduct(productId, productName, price, quantity,
                                       supplierName, storageLocation, extraInfo);

            case "beverage":

                int volumeMl = 500;
                try { volumeMl = Integer.parseInt(extraInfo.trim()); } catch (Exception ignored) {}
                return new BeverageProduct(productId, productName, price, quantity,
                                           supplierName, storageLocation, volumeMl);

            case "electronics":

                int warranty = 1;
                try { warranty = Integer.parseInt(extraInfo.trim()); } catch (Exception ignored) {}
                return new ElectronicProduct(productId, productName, price, quantity,
                                             supplierName, storageLocation, warranty);

            case "clothing":

                return new ClothingProduct(productId, productName, price, quantity,
                                           supplierName, storageLocation, extraInfo);

            case "cleaning":

                boolean hazardous = extraInfo.trim().equalsIgnoreCase("yes");
                return new CleaningProduct(productId, productName, price, quantity,
                                           supplierName, storageLocation, hazardous);

            case "personalcare":

                return new PersonalCareProduct(productId, productName, price, quantity,
                                               supplierName, storageLocation, extraInfo);

            default:

                System.out.println("  [Factory] Unknown category. Creating generic InventoryManager.");
                return new InventoryManager(productId, productName, price, quantity,
                                            category, supplierName, storageLocation);
        }
    }
}
