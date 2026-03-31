package vn.edu.fpt.bdbp.dogservice.entity;

import lombok.Getter;

@Getter
public enum Gender {
    MALE(1),
    FEMALE(0);

    private final int value;

    Gender(int value) {
        this.value = value;
    }

    public static Gender fromValue(int value) {
        for (Gender gender : Gender.values()) {
            if (gender.value == value) {
                return gender;
            }
        }
        throw new IllegalArgumentException("Invalid gender value: " + value);
    }
}
