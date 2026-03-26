package src;

import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Validate {

    // ZIP code validation: exactly 5 digits
    public static boolean zip(String input) {
        if (input == null) return false;
        return Pattern.matches("^[0-9]{5}$", input);
    }

    // Minor check: age <= 17
    public static boolean minor(Object ageInput) {
        try {
            int age;
            if (ageInput instanceof String) {
                age = Integer.parseInt((String) ageInput);
            } else if (ageInput instanceof Number) {
                age = ((Number) ageInput).intValue();
            } else {
                return false;
            }
            return age <= 17;
        } catch (Exception e) {
            return false;
        }
    }

    // Email validation using stricter regex
    public static boolean email(String input) {
        if (input == null) return false;
        return Pattern.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$", input);
    }

    // Latitude validation
    public static boolean isLat(Object latInput) {
        try {
            double lat = Double.parseDouble(latInput.toString());
            return lat >= -90 && lat <= 90;
        } catch (Exception e) {
            return false;
        }
    }

    // Longitude validation
    public static boolean isLng(Object lngInput) {
        try {
            double lng = Double.parseDouble(lngInput.toString());
            return lng >= -180 && lng <= 180;
        } catch (Exception e) {
            return false;
        }
    }

    // Domain validation
    public static boolean isDomain(String input) {
        if (input == null) return false;
        return Pattern.matches("^[a-zA-Z0-9-]{2,253}\\.[a-zA-Z]{1}[a-zA-Z0-9]{1,}$", input);
    }

    // URL validation
    public static boolean isUrl(String input) {
        if (input == null) return false;
        String regex = "^https?:\\/\\/(?:www\\.)?[-a-zA-Z0-9@:%._\\+~#=]{1,256}\\.[a-zA-Z0-9()]{1,6}\\b(?:[-a-zA-Z0-9()@:%_\\+.~#?&/=]*)$";
        return Pattern.matches(regex, input);
    }

    // Grade calculation
    public static Character grade(Object valueInput) {
        try {
            String str = valueInput.toString().trim();
            if (!str.matches("^\\d+(\\.\\d{1,2})?$")) {
                return null; // not a valid number
            }
            double value = Double.parseDouble(str);
            if (value < 0 || value > 100) {
                throw new IllegalArgumentException("Value must be between 0 and 100");
            }
            if (value <= 59.99) return 'F';
            else if (value <= 69.99) return 'D';
            else if (value <= 79.99) return 'C';
            else if (value <= 89.99) return 'B';
            else return 'A';
        } catch (Exception e) {
            return null;
        }
    }

    // Simple SQL sanitization (allow SELECT only, block comments)
    public static boolean sanitize(String sql) {
        if (sql == null) return false;
        sql = sql.trim();
        if (!sql.toUpperCase().startsWith("SELECT")) return false;
        if (Pattern.compile("--|#|/\\*").matcher(sql).find()) return false;
        return true;
    }

    // Basic no SQL injection check
    public static boolean noSqlInjection(String input) {
        if (input == null) return false;
        if (!input.matches("^[a-zA-Z0-9 ]+$")) return false;
        if (Pattern.compile("SELECT|INSERT|UPDATE|DELETE|DROP|ALTER|CREATE", Pattern.CASE_INSENSITIVE)
                .matcher(input).find()) {
            return false;
        }
        return true;
    }

    // Strip null values and null bytes
    public static String stripNull(Object input) {
        if (input == null) return "";
        String str;
        if (input instanceof byte[]) {
            str = new String((byte[]) input).replace("None", "").replace("\0", "");
        } else {
            str = input.toString().replace("None", "").replace("\0", "");
        }
        return str;
    }

    // IP validation
    public static boolean ip(String input) {
        if (input == null) return false;
        return Pattern.matches("^(?:[0-9]{1,3}\\.){3}[0-9]{1,3}$", input);
    }

    // MAC address validation
    public static boolean mac(String input) {
        if (input == null) return false;
        return Pattern.matches("^([0-9A-Fa-f]{2}[-:]?\\s?){5}([0-9A-Fa-f]{2})$", input);
    }

    // MD5 hash validation
    public static boolean md5(String input) {
        if (input == null) return false;
        return Pattern.matches("^[a-fA-F0-9]{32}$", input);
    }
}