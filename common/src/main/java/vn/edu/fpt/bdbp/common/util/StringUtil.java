package vn.edu.fpt.bdbp.common.util;
/**
 *
 * CREATE BY: AnKDQ
 * CREATE DATE: 25/01/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 06/02/2026
 *  *
 */
import java.util.Collection;
import java.util.UUID;
import java.text.Normalizer;
import java.util.regex.Pattern;

public class StringUtil {
    private static final Pattern DIACRITICS =
            Pattern.compile("\\p{InCombiningDiacriticalMarks}+");


    private StringUtil() {}

    /* ========== BASIC CHECK ========== */

    public static boolean isEmpty(String str) {
        return str == null || str.isEmpty();
    }

    public static boolean isBlank(String str) {
        return str == null || str.isBlank();
    }

    public static boolean isNotBlank(String str) {
        return !isBlank(str);
    }

    /* ========== DEFAULT VALUE ========== */

    public static String defaultIfBlank(String str, String defaultValue) {
        return isBlank(str) ? defaultValue : str;
    }

    /* ========== FORMAT ========== */

    public static String trim(String str) {
        return str == null ? null : str.trim();
    }

    public static String upper(String str) {
        return str == null ? null : str.toUpperCase();
    }

    public static String lower(String str) {
        return str == null ? null : str.toLowerCase();
    }

    /* ========== REMOVE ACCENT (VN) ========== */

    public static String removeAccent(String input) {
        if (isBlank(input)) return input;

        String normalized = Normalizer.normalize(input, Normalizer.Form.NFD);
        return DIACRITICS.matcher(normalized)
                .replaceAll("")
                .replace("đ", "d")
                .replace("Đ", "D");
    }

    /* ========== COMPARE & SEARCH ========== */

    public static boolean equalsIgnoreCase(String a, String b) {
        return a != null && a.equalsIgnoreCase(b);
    }

    public static boolean containsIgnoreCase(String src, String keyword) {
        if (isBlank(src) || isBlank(keyword)) return false;
        return src.toLowerCase().contains(keyword.toLowerCase());
    }

    /* ========== JOIN ========== */

    public static String join(Collection<?> values, String delimiter) {
        if (values == null || values.isEmpty()) return "";
        return String.join(delimiter,
                values.stream().map(String::valueOf).toList());
    }

    /* ========== GENERATE ========== */

    public static String uuid() {
        return UUID.randomUUID().toString();
    }

    /* ========== MASK ========== */

    public static String mask(String str, int showLast) {
        if (isBlank(str) || showLast <= 0) return str;
        if (str.length() <= showLast) return str;

        return "*".repeat(str.length() - showLast)
                + str.substring(str.length() - showLast);
    }
}
