package vn.edu.fpt.bdbp.dogservice.util.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

import java.text.Normalizer;

@Getter
public enum Gender {
    MALE(1, "Đực"),
    FEMALE(0, "Cái");

    private final int value;
    private final String label;

    Gender(int value, String label) {
        this.value = value;
        this.label = label;
    }

    public static Gender fromValue(int value) {
        for (Gender gender : Gender.values()) {
            if (gender.value == value) {
                return gender;
            }
        }
        throw new IllegalArgumentException("Giá trị giới tính không hợp lệ: " + value);
    }

    public static Gender fromLabel(String label) {
        if (label == null) return null;
        // Accept numeric string too
        try {
            return fromValue(Integer.parseInt(label.trim()));
        } catch (NumberFormatException ignored) {
            // fall through
        }

        // Accept enum name too: "MALE", ...
        try {
            return Gender.valueOf(label.trim().toUpperCase());
        } catch (IllegalArgumentException ignored) {
            // fall through
        }

        for (Gender gender : Gender.values()) {
            if (normalize(gender.label).equals(normalize(label))) {
                return gender;
            }
        }
        throw new IllegalArgumentException("Nhãn giới tính không hợp lệ: " + label);
    }

    private static String normalize(String s) {
        if (s == null) return null;
        String n = Normalizer.normalize(s.trim(), Normalizer.Form.NFD);
        n = n.replaceAll("\\p{M}", "");
        return n.trim().toLowerCase();
    }

    @JsonValue
    public String toJson() {
        return label;
    }

    @JsonCreator
    public static Gender fromJson(String raw) {
        return fromLabel(raw);
    }
}
