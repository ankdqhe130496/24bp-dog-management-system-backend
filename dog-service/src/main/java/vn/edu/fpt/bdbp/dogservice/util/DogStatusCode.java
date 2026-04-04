package vn.edu.fpt.bdbp.dogservice.util;

import lombok.Getter;

import java.text.Normalizer;

/**
 * Mã trạng thái chó dùng trong logic code; cột {@code status_name} trong DB nên khớp {@link #label}
 * (tiếng Việt) để map ổn định. Không thay thế entity {@link vn.edu.fpt.bdbp.dogservice.entity.DogStatus}.
 */
@Getter
public enum DogStatusCode {
    PUPPY(0, "Chó con"),
    JUVENILE(1, "Chó choai"),
    READY_FOR_TRAINING(2, "Sẵn sàng đào tạo"),
    IN_TRAINING(3, "Đang đào tạo"),
    TRAINING_COMPLETED(4, "Đào tạo xong"),
    BREEDING(5, "Chó giống"),
    DISQUALIFIED(6, "Chó thải loại");

    private final int value;
    private final String label;

    DogStatusCode(int value, String label) {
        this.value = value;
        this.label = label;
    }

    public static DogStatusCode fromValue(int value) {
        for (DogStatusCode s : DogStatusCode.values()) {
            if (s.value == value) {
                return s;
            }
        }
        throw new IllegalArgumentException("Invalid dog status code value: " + value);
    }

    /** Map theo label (tiếng Việt) hoặc số / tên enum — dùng khi cần convert so với DB. */
    public static DogStatusCode fromLabel(String label) {
        if (label == null) {
            return null;
        }
        try {
            return fromValue(Integer.parseInt(label.trim()));
        } catch (NumberFormatException ignored) {
            // fall through
        }
        try {
            return DogStatusCode.valueOf(label.trim().toUpperCase());
        } catch (IllegalArgumentException ignored) {
            // fall through
        }
        for (DogStatusCode s : DogStatusCode.values()) {
            if (normalize(s.label).equals(normalize(label))) {
                return s;
            }
        }
        throw new IllegalArgumentException("Invalid dog status code label: " + label);
    }

    private static String normalize(String s) {
        if (s == null) {
            return null;
        }
        String n = Normalizer.normalize(s.trim(), Normalizer.Form.NFD);
        n = n.replaceAll("\\p{M}", "");
        return n.trim().toLowerCase();
    }
}
