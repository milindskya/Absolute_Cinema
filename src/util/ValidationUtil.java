package util;


public class ValidationUtil {

    // method to check if a text field is empty or null
    public static boolean isEmptyField(String value) {
        // check if value is null or empty
        if (value == null || value.trim().equals("")) {
            return true; // field is empty (invalid)
        }
        return false; // field has value (valid)
    }

    // method to check if a string can be converted to a valid number
    public static boolean isValidNumber(String value) {
        try {
            Double.parseDouble(value);
            return true; // conversion successful, valid number
        } catch (NumberFormatException e) {
            return false; // conversion failed, not a valid number
        }
    }

    // method to check if a double number is positive
    public static boolean isPositiveNumber(double number) {
        if (number > 0) {
            return true; // positive number
        }
        return false; // zero or negative
    }

    // method to check if an integer is non-negative or zero
    public static boolean isPositiveInteger(int number) {
        if (number > 0) {
            return true; // non-negative/zero integer
        }
        return false; // negative integer
    }

    // method to validate year
    public static boolean isValidYear(int year) {
        if (year >= 1900 && year <= 2030) {
            return true; // valid year range
        }
        return false; // year out of range
    }

}
