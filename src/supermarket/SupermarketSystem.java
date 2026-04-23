package supermarket;

import java.util.Scanner;

public class SupermarketSystem {


    private static final Scanner scanner = new Scanner(System.in);


    public static void main(String[] args) {

        printWelcome();


        System.out.println("\n--- STEP 1: Enter Customer Details ---");

        String customerId   = promptValidCustomerId();
        String customerName = promptValidCustomerName();
        String phoneNumber  = promptValidPhone();

        Customer customer = new Customer(customerId, customerName, phoneNumber);
        System.out.println("\n  ✔ Customer created!");
        System.out.println(customer);


        System.out.println("\n--- STEP 2: Enter Product Details ---");

        String productId      = promptValidProductId();
        String productName    = promptValidProductName();
        double price          = promptValidPrice();
        int    stockQty       = promptValidQuantity("Enter stock quantity in store: ");
        String supplierName   = promptValidSupplierName();
        String storageLocation = promptValidStorageLocation();
        String category       = promptValidCategory();
        String extraInfo      = promptExtraInfo(category);


        InventoryManager product = ProductFactory.createProduct(
                category, productId, productName, price, stockQty,
                supplierName, storageLocation, extraInfo);

        System.out.println("\n  ✔ Product created!");
        System.out.println(product);


        if (!product.validateProduct()) {
            System.out.println("\n  [Error] Product validation failed. Please check your entries.");
            return;
        }

        System.out.println("\n  ✔ Product is valid.");
        System.out.println("  Category description: " + product.getCategoryDescription());


        if (!product.checkAvailability()) {
            System.out.println("\n  [Error] Product is out of stock. Cannot process a sale.");
            return;
        }


        System.out.println("\n--- STEP 3: Enter Order Details ---");
        System.out.println("  Available stock: " + product.getQuantity());
        int saleQty = promptSaleQuantity(product.getQuantity());


        String orderId = "ORD-" + productId + "-" + System.currentTimeMillis() % 10000;
        Order order = new Order(orderId, product, saleQty);


        System.out.println("\n--- Processing Sale ---");
        product.processSale(saleQty);


        System.out.println("\n--- FINAL SUMMARY ---");
        System.out.println(customer);
        System.out.println();
        System.out.println(product);
        System.out.println();
        System.out.println(order);


        product.printReceipt(customer, order);


        System.out.println(product.generateReport());

        System.out.println("\nProgram ended. Goodbye!");
        scanner.close();
    }



    private static void printWelcome() {
        System.out.println("========================================");
        System.out.println("   WELCOME TO SUPERMARKET MGMT SYSTEM  ");
        System.out.println("========================================");
        System.out.println("  This system demonstrates OOP in Java.");
        System.out.println("  All inputs are validated in real time.");
        System.out.println("========================================");
    }


    private static String promptValidCustomerId() {
        while (true) {
            System.out.print("\nEnter Customer ID (3-10 alphanumeric, e.g. C001): ");
            String input = scanner.nextLine();
            if (!InputValidator.isNotEmpty(input)) {
                System.out.println("  [Error] Customer ID cannot be empty. Please try again.");
            } else if (!InputValidator.isValidCustomerId(input)) {
                System.out.println("  [Error] Customer ID must be 3-10 alphanumeric characters (no spaces or special characters).");
            } else {
                return input.trim();
            }
        }
    }


    private static String promptValidCustomerName() {
        while (true) {
            System.out.print("Enter Customer Name (letters and spaces only): ");
            String input = scanner.nextLine();
            if (!InputValidator.isNotEmpty(input)) {
                System.out.println("  [Error] Name cannot be empty. Please try again.");
            } else if (!InputValidator.isValidName(input)) {
                System.out.println("  [Error] Name must contain letters only (no numbers or special characters).");
            } else {
                return input.trim();
            }
        }
    }


    private static String promptValidPhone() {
        while (true) {
            System.out.print("Enter Phone Number (10-15 digits, e.g. 0788123456): ");
            String input = scanner.nextLine();
            if (!InputValidator.isNotEmpty(input)) {
                System.out.println("  [Error] Phone number cannot be empty. Please try again.");
            } else if (!InputValidator.isValidPhone(input)) {
                System.out.println("  [Error] Phone number must be 10-15 digits. Example: 0788123456");
            } else {
                return input.trim();
            }
        }
    }


    private static String promptValidProductId() {
        while (true) {
            System.out.print("\nEnter Product ID (3-10 alphanumeric, e.g. PRD001): ");
            String input = scanner.nextLine();
            if (!InputValidator.isNotEmpty(input)) {
                System.out.println("  [Error] Product ID cannot be empty. Please try again.");
            } else if (!InputValidator.isValidProductId(input)) {
                System.out.println("  [Error] Product ID must be 3-10 alphanumeric characters.");
            } else {
                return input.trim();
            }
        }
    }


    private static String promptValidProductName() {
        while (true) {
            System.out.print("Enter Product Name: ");
            String input = scanner.nextLine();
            if (!InputValidator.isNotEmpty(input)) {
                System.out.println("  [Error] Product name cannot be empty. Please try again.");
            } else {
                return input.trim();
            }
        }
    }


    private static double promptValidPrice() {
        while (true) {
            System.out.print("Enter Price (positive number, max 1,000,000): ");
            String input = scanner.nextLine();
            if (!InputValidator.isNotEmpty(input)) {
                System.out.println("  [Error] Price cannot be empty.");
            } else if (!InputValidator.isPositiveDouble(input)) {
                System.out.println("  [Error] Price must be a positive number (e.g. 9.99). No letters or negative values.");
            } else if (!InputValidator.isReasonableDouble(input)) {
                System.out.println("  [Error] Price is too large. Maximum allowed is $1,000,000.");
            } else {
                return InputValidator.parseDouble(input);
            }
        }
    }


    private static int promptValidQuantity(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine();
            if (!InputValidator.isNotEmpty(input)) {
                System.out.println("  [Error] Quantity cannot be empty.");
            } else if (!InputValidator.isPositiveInteger(input)) {
                System.out.println("  [Error] Quantity must be a positive whole number (e.g. 50). No decimals or letters.");
            } else if (!InputValidator.isReasonableInteger(input)) {
                System.out.println("  [Error] Quantity is too large. Maximum allowed is 100,000.");
            } else {
                return InputValidator.parseInt(input);
            }
        }
    }


    private static String promptValidSupplierName() {
        while (true) {
            System.out.print("Enter Supplier Name: ");
            String input = scanner.nextLine();
            if (!InputValidator.isNotEmpty(input)) {
                System.out.println("  [Error] Supplier name cannot be empty. Please try again.");
            } else {
                return input.trim();
            }
        }
    }


    private static String promptValidStorageLocation() {
        while (true) {
            System.out.print("Enter Storage Location (e.g. Aisle 3, Warehouse B): ");
            String input = scanner.nextLine();
            if (!InputValidator.isNotEmpty(input)) {
                System.out.println("  [Error] Storage location cannot be empty. Please try again.");
            } else {
                return input.trim();
            }
        }
    }


    private static String promptValidCategory() {
        System.out.println("\nAvailable categories:");
        System.out.println("  1. Food");
        System.out.println("  2. Beverage");
        System.out.println("  3. Electronics");
        System.out.println("  4. Clothing");
        System.out.println("  5. Cleaning");
        System.out.println("  6. PersonalCare");

        while (true) {
            System.out.print("Enter Category (type exactly as shown above): ");
            String input = scanner.nextLine();
            if (!InputValidator.isNotEmpty(input)) {
                System.out.println("  [Error] Category cannot be empty.");
            } else if (!InputValidator.isValidCategory(input)) {
                System.out.println("  [Error] Invalid category. Choose from: Food, Beverage, Electronics, Clothing, Cleaning, PersonalCare");
            } else {
                return input.trim().toLowerCase().replaceAll("\\s", "");
            }
        }
    }


    private static String promptExtraInfo(String category) {
        switch (category) {
            case "food":
                while (true) {
                    System.out.print("Enter Expiry Date (format YYYY-MM-DD, e.g. 2025-12-31): ");
                    String input = scanner.nextLine();
                    if (!InputValidator.isNotEmpty(input)) {
                        System.out.println("  [Error] Expiry date cannot be empty.");
                    } else if (!input.trim().matches("\\d{4}-\\d{2}-\\d{2}")) {
                        System.out.println("  [Error] Invalid date format. Use YYYY-MM-DD (e.g. 2025-12-31).");
                    } else {
                        return input.trim();
                    }
                }

            case "beverage":
                while (true) {
                    System.out.print("Enter Volume in ml (e.g. 500): ");
                    String input = scanner.nextLine();
                    if (!InputValidator.isPositiveInteger(input)) {
                        System.out.println("  [Error] Volume must be a positive whole number.");
                    } else {
                        return input.trim();
                    }
                }

            case "electronics":
                while (true) {
                    System.out.print("Enter Warranty Period in years (e.g. 2): ");
                    String input = scanner.nextLine();
                    if (!InputValidator.isPositiveInteger(input)) {
                        System.out.println("  [Error] Warranty years must be a positive whole number.");
                    } else {
                        return input.trim();
                    }
                }

            case "clothing":
                while (true) {
                    System.out.print("Enter Size (e.g. S, M, L, XL): ");
                    String input = scanner.nextLine();
                    if (!InputValidator.isNotEmpty(input)) {
                        System.out.println("  [Error] Size cannot be empty.");
                    } else {
                        return input.trim();
                    }
                }

            case "cleaning":
                while (true) {
                    System.out.print("Is this product hazardous? (yes/no): ");
                    String input = scanner.nextLine().trim().toLowerCase();
                    if (input.equals("yes") || input.equals("no")) {
                        return input;
                    }
                    System.out.println("  [Error] Please type 'yes' or 'no'.");
                }

            case "personalcare":
                while (true) {
                    System.out.print("Enter Skin Type (e.g. All, Oily, Dry, Sensitive): ");
                    String input = scanner.nextLine();
                    if (!InputValidator.isNotEmpty(input)) {
                        System.out.println("  [Error] Skin type cannot be empty.");
                    } else {
                        return input.trim();
                    }
                }

            default:
                return "N/A";
        }
    }


    private static int promptSaleQuantity(int availableStock) {
        while (true) {
            System.out.print("How many units does the customer want to buy? (max " + availableStock + "): ");
            String input = scanner.nextLine();
            if (!InputValidator.isNotEmpty(input)) {
                System.out.println("  [Error] Quantity cannot be empty.");
            } else if (!InputValidator.isPositiveInteger(input)) {
                System.out.println("  [Error] Quantity must be a positive whole number.");
            } else {
                int qty = InputValidator.parseInt(input);
                if (qty > availableStock) {
                    System.out.println("  [Error] Not enough stock. Only " + availableStock + " unit(s) available.");
                } else {
                    return qty;
                }
            }
        }
    }
}
