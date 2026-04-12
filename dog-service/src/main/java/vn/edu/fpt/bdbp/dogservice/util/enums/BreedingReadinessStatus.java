package vn.edu.fpt.bdbp.dogservice.util.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

import java.text.Normalizer;

/**
 * Sẵn sàng giao phối (chỉ có ý nghĩa với chó cái đang ở trạng thái chó giống và còn sống).
 */
@Getter
public enum BreedingReadinessStatus {
    NOT_APPLICABLE(0, "Không áp dụng"),
    READY(1, "Sẵn sàng phối"),
    NOT_READY(2, "Chưa sẵn sàng phối");

    private final int value;
    private final String label;

    BreedingReadinessStatus(int value, String label) {
        this.value = value;
        this.label = label;
    }

    public static BreedingReadinessStatus fromValue(int value) {
        for (BreedingReadinessStatus s : values()) {
            if (s.value == value) {
                return s;
            }
        }
        throw new IllegalArgumentException("Giá trị sẵn sàng phối không hợp lệ: " + value);
    }

    public static BreedingReadinessStatus fromLabel(String label) {
        if (label == null) {
            return null;
        }
        try {
            return fromValue(Integer.parseInt(label.trim()));
        } catch (NumberFormatException ignored) {
            // fall through
        }
        try {
            return BreedingReadinessStatus.valueOf(label.trim().toUpperCase());
        } catch (IllegalArgumentException ignored) {
            // fall through
        }
        for (BreedingReadinessStatus s : values()) {
            if (normalize(s.label).equals(normalize(label))) {
                return s;
            }
        }
        throw new IllegalArgumentException("Nhãn sẵn sàng phối không hợp lệ: " + label);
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
    public static BreedingReadinessStatus fromJson(String raw) {
        return fromLabel(raw);
    }
}
