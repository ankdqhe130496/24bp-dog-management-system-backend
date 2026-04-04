package vn.edu.fpt.bdbp.dogservice.util;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

import java.text.Normalizer;

/**
 * Trạng thái chó (lưu DB & JSON bằng label tiếng Việt; value dùng nội bộ / fromValue).
 */
@Getter
public enum DogStatus {
    PUPPY(0, "Chó con"),
    JUVENILE(1, "Chó choai"),
    READY_FOR_TRAINING(2, "Sẵn sàng đào tạo"),
    IN_TRAINING(3, "Đang đào tạo"),
    TRAINING_COMPLETED(4, "Đào tạo xong"),
    BREEDING(5, "Chó giống"),
    DISQUALIFIED(6, "Chó thải loại");

    private final int value;
    private final String label;

    DogStatus(int value, String label) {
        this.value = value;
        this.label = label;
    }

    public static DogStatus fromValue(int value) {
        for (DogStatus s : DogStatus.values()) {
            if (s.value == value) {
                return s;
            }
        }
        throw new IllegalArgumentException("Invalid dog status value: " + value);
    }

    public static DogStatus fromLabel(String label) {
        if (label == null) {
            return null;
        }
        try {
            return fromValue(Integer.parseInt(label.trim()));
        } catch (NumberFormatException ignored) {
            // fall through
        }
        try {
            return DogStatus.valueOf(label.trim().toUpperCase());
        } catch (IllegalArgumentException ignored) {
            // fall through
        }
        for (DogStatus s : DogStatus.values()) {
            if (normalize(s.label).equals(normalize(label))) {
                return s;
            }
        }
        throw new IllegalArgumentException("Invalid dog status label: " + label);
    }

    private static String normalize(String s) {
        if (s == null) {
            return null;
        }
        String n = Normalizer.normalize(s.trim(), Normalizer.Form.NFD);
        n = n.replaceAll("\\p{M}", "");
        return n.trim().toLowerCase();
    }

    @JsonValue
    public String toJson() {
        return label;
    }

    @JsonCreator
    public static DogStatus fromJson(String raw) {
        if (raw == null) {
            return null;
        }
        String v = raw.trim();
        try {
            return fromValue(Integer.parseInt(v));
        } catch (NumberFormatException ignored) {
            // fall through
        }
        try {
            return fromLabel(v);
        } catch (IllegalArgumentException ignored) {
            // fall through
        }
        try {
            return DogStatus.valueOf(v.toUpperCase());
        } catch (IllegalArgumentException ignored) {
            // fall through
        }
        throw new IllegalArgumentException("Invalid dog status: " + raw);
    }
}
