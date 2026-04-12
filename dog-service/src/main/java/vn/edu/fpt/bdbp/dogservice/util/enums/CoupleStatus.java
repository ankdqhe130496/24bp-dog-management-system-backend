package vn.edu.fpt.bdbp.dogservice.util.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

import java.text.Normalizer;

@Getter
public enum CoupleStatus {
    READY_TO_MATE(0, "Sẵn sàng giao phối"),
    MONITORING(-1, "Đang theo dõi"),
    SUCCESS(1, "Thành công");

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
        throw new IllegalArgumentException("Giá trị trạng thái cặp đôi không hợp lệ: " + value);
    }

    public static CoupleStatus fromLabel(String label) {
        if (label == null) {
            return null;
        }
        try {
            return fromValue(Integer.parseInt(label.trim()));
        } catch (NumberFormatException ignored) {
            // fall through
        }
        try {
            return CoupleStatus.valueOf(label.trim().toUpperCase());
        } catch (IllegalArgumentException ignored) {
            // fall through
        }
        String normalized = normalize(label);
        if ("chua giao phoi".equals(normalized)) {
            return READY_TO_MATE;
        }
        for (CoupleStatus status : CoupleStatus.values()) {
            if (normalize(status.label).equals(normalized)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Nhãn trạng thái cặp đôi không hợp lệ: " + label);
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
    public static CoupleStatus fromJson(String raw) {
        return fromLabel(raw);
    }
}
