package vn.edu.fpt.bdbp.trainningservice.util;

public enum SlotStatus {
    SCHEDULED(1),
    CANCELLED(2),
    POSTPONED(3);

    private final int value;

    SlotStatus(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static SlotStatus fromValue(int value) {
        for (SlotStatus s : values()) {
            if (s.value == value) return s;
        }
        throw new IllegalArgumentException("Invalid status: " + value);
    }
}