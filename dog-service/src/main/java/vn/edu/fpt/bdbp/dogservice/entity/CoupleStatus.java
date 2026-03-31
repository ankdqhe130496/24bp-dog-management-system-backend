package vn.edu.fpt.bdbp.dogservice.entity;

import lombok.Getter;

@Getter
public enum CoupleStatus {
    NOT_BRED(0),          // chưa giao phối
    PREGNANT(1),          // đã giao phối và mang bầu
    NOT_PREGNANT(-1);     // đã giao phối nhưng không có bầu

    private final int value;

    CoupleStatus(int value) {
        this.value = value;
    }

    public static CoupleStatus fromValue(int value) {
        for (CoupleStatus status : CoupleStatus.values()) {
            if (status.value == value) {
                return status;
            }
        }
        throw new IllegalArgumentException("Invalid breeding status: " + value);
    }
}
