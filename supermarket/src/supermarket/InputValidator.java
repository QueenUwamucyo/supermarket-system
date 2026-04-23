package supermarket;

public class InputValidator {


    public static boolean isNotEmpty(String input) {
        return input != null && !input.trim().isEmpty();
    }


    public static boolean isPositiveDouble(String input) {
        if (!isNotEmpty(input)) return false;
        try {
            double value = Double.parseDouble(input.trim());
            return value > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }


    public static boolean isPositiveInteger(String input) {
        if (!isNotEmpty(input)) return false;
        try {
            int value = Integer.parseInt(input.trim());
            return value > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }


    public static boolean isReasonableDouble(String input) {
        if (!isPositiveDouble(input)) return false;
        double value = Double.parseDouble(input.trim());
        return value <= 1_000_000.0; // max $1,000,000
    }


    public static boolean isReasonableInteger(String input) {
        if (!isPositiveInteger(input)) return false;
        int value = Integer.parseInt(input.trim());
        return value <= 100_000; // max 100,000 units
    }


    public static boolean isValidPhone(String input) {
        if (!isNotEmpty(input)) return false;

        String cleaned = input.trim().replaceAll("[\\s\\-\\+]", "");
        return cleaned.matches("\\d{10,15}");
    }


    public static boolean isValidProductId(String input) {
        if (!isNotEmpty(input)) return false;
        return input.trim().matches("[A-Za-z0-9]{3,10}");
    }


    public static boolean isValidCustomerId(String input) {
        if (!isNotEmpty(input)) return false;
        return input.trim().matches("[A-Za-z0-9]{3,10}");
    }


    public static boolean isValidName(String input) {
        if (!isNotEmpty(input)) return false;
        // Allow letters, spaces, hyphens, apostrophes
        return input.trim().matches("[A-Za-z\\s\\-']+");
    }


    public static boolean isValidCategory(String input) {
        if (!isNotEmpty(input)) return false;
        String[] validCategories = {"food", "beverage", "electronics", "clothing", "cleaning", "personalcare"};
        String lower = input.trim().toLowerCase().replaceAll("\\s", "");
        for (String cat : validCategories) {
            if (cat.equals(lower)) return true;
        }
        return false;
    }


    public static double parseDouble(String input) {
        return Double.parseDouble(input.trim());
    }


    public static int parseInt(String input) {
        return Integer.parseInt(input.trim());
    }
}
