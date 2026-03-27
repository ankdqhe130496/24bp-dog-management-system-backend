package vn.edu.fpt.bdbp.trainningservice.util;

import lombok.Getter;

@Getter
public enum GradeStatus {
    READY(0),
    CONFIRMED(1),
    APPROVED(2),
    REJECTED(-1);

    private final int value;

    GradeStatus(int value) {
        this.value = value;
    }

    public static GradeStatus fromValue(int value) {
        for (GradeStatus s : values()) {
            if (s.value == value) return s;
        }
        throw new IllegalArgumentException("Invalid grade status: " + value);
    }
}