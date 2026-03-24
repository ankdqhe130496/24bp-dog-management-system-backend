package vn.edu.fpt.bdbp.common.util;
/**
 *
 * CREATE BY: AnKDQ
 * CREATE DATE: 25/01/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 06/02/2026
 *  *
 */
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class DateUtil {
    public static final ZoneId DEFAULT_ZONE = ZoneId.of("Asia/Ho_Chi_Minh");

    public static final DateTimeFormatter DATE =
            DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static final DateTimeFormatter DATETIME =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private DateUtil() {}

    /* ========== NOW ========== */

    public static LocalDate today() {
        return LocalDate.now(DEFAULT_ZONE);
    }

    public static LocalDateTime now() {
        return LocalDateTime.now(DEFAULT_ZONE);
    }

    public static Instant nowUtc() {
        return Instant.now();
    }

    public static Date nowDate() {
        return Date.from(now().atZone(DEFAULT_ZONE).toInstant()
        );
    }

    /* ========== PARSE ========== */

    public static LocalDate parseDate(String value) {
        if (value == null || value.isBlank()) return null;
        return LocalDate.parse(value, DATE);
    }

    public static LocalDateTime parseDateTime(String value) {
        if (value == null || value.isBlank()) return null;
        return LocalDateTime.parse(value, DATETIME);
    }

    /* ========== FORMAT ========== */

    public static String format(LocalDate date) {
        return date == null ? null : date.format(DATE);
    }

    public static String format(LocalDateTime dateTime) {
        return dateTime == null ? null : dateTime.format(DATETIME);
    }

    /* ========== CONVERT ========== */

    public static Instant toInstant(LocalDateTime dateTime) {
        return dateTime == null ? null
                : dateTime.atZone(DEFAULT_ZONE).toInstant();
    }

    public static LocalDateTime fromInstant(Instant instant) {
        return instant == null ? null
                : LocalDateTime.ofInstant(instant, DEFAULT_ZONE);
    }

    /* ========== COMPARE ========== */

    public static boolean isBefore(LocalDate a, LocalDate b) {
        return a != null && b != null && a.isBefore(b);
    }

    public static boolean isAfter(LocalDate a, LocalDate b) {
        return a != null && b != null && a.isAfter(b);
    }

    /* ========== CALCULATE ========== */

    public static long daysBetween(LocalDate start, LocalDate end) {
        if (start == null || end == null) return 0;
        return ChronoUnit.DAYS.between(start, end);
    }

    public static LocalDate plusDays(LocalDate date, long days) {
        return date == null ? null : date.plusDays(days);
    }

    public static LocalDateTime plusHours(LocalDateTime dateTime, long hours) {
        return dateTime == null ? null : dateTime.plusHours(hours);
    }
}
