package vn.edu.fpt.bdbp.dogservice.util;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

import java.text.Normalizer;

@Getter
public enum CoupleStatus {
    MONITORING(-1, "Đang theo dõi"), // Dang theo doi
    NOT_BRED(0, "Chưa giao phối"),    // Chua giao phoi
    SUCCESS(1, "Thành công");        // Thanh cong

    private final int value;
    private final String label;

    CoupleStatus(int value, String label) {
        this.value = value;
        this.label = label;
    }

    public static CoupleStatus fromValue(int value) {
        for (CoupleStatus status : CoupleStatus.values()) {
            if (status.value == value) {
                return status;
            }
        }
        throw new IllegalArgumentException("Invalid couple status: " + value);
    }

    public static CoupleStatus fromLabel(String label) {
        if (label == null) return null;
        // Accept numeric string too
        try {
            return fromValue(Integer.parseInt(label.trim()));
        } catch (NumberFormatException ignored) {
            // fall through
        }

        // Accept enum name too: "MONITORING", ...
        try {
            return CoupleStatus.valueOf(label.trim().toUpperCase());
        } catch (IllegalArgumentException ignored) {
            // fall through
        }

        for (CoupleStatus status : CoupleStatus.values()) {
            if (normalize(status.label).equals(normalize(label))) {
                return status;
            }
        }
        throw new IllegalArgumentException("Invalid couple status label: " + label);
    }

    private static String normalize(String s) {
        if (s == null) return null;
        String n = Normalizer.normalize(s.trim(), Normalizer.Form.NFD);
        // Remove diacritics/combining marks
        n = n.replaceAll("\\p{M}", "");
        return n.trim().toLowerCase();
    }

    @JsonValue
    public String toJson() {
        return label;
    }

    /**
     * API JSON sẽ gửi nhận `status` dạng tiếng Việt (label).
     * Có hỗ trợ thêm dạng enum name hoặc dạng số (-1/0/1) để back-compat nếu FE lỡ dùng.
     */
    @JsonCreator
    public static CoupleStatus fromJson(String raw) {
        if (raw == null) return null;
        String v = raw.trim();
        // Accept numeric string too: "-1", "0", "1"
        try {
            return fromValue(Integer.parseInt(v));
        } catch (NumberFormatException ignored) {
            // fall through
        }

        // Accept tiếng Việt label
        try {
            return fromLabel(v);
        } catch (IllegalArgumentException ignored) {
            // fall through
        }

        // Accept enum name: "MONITORING", ...
        try {
            return CoupleStatus.valueOf(v.toUpperCase());
        } catch (IllegalArgumentException ignored) {
            // fall through
        }

        throw new IllegalArgumentException("Invalid couple status: " + raw);
    }
}
