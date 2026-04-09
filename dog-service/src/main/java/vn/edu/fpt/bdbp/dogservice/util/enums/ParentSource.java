package vn.edu.fpt.bdbp.dogservice.util.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

import java.text.Normalizer;

@Getter
public enum ParentSource {
    COUPLE_EVENT(1, "Từ cặp phối giống"),
    MANUAL(2, "Nhập tay");

    private final int value;
    private final String label;

    ParentSource(int value, String label) {
        this.value = value;
        this.label = label;
    }

    public static ParentSource fromLabel(String label) {
        if (label == null) {
            return null;
        }
        try {
            return ParentSource.valueOf(label.trim().toUpperCase());
        } catch (IllegalArgumentException ignored) {
            // fall through
        }
        for (ParentSource s : values()) {
            if (normalize(s.label).equals(normalize(label))) {
                return s;
            }
        }
        throw new IllegalArgumentException("Nguồn bố mẹ không hợp lệ: " + label);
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
    public static ParentSource fromJson(String raw) {
        return fromLabel(raw);
    }
}
