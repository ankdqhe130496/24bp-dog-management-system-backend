package vn.edu.fpt.bdbp.dogservice.util.enums;

public enum FeedingStageCode {
    PUPPY("Chó con"),
    JUVENILE("Chó choai"),
    READY_FOR_TRAINING("Sẵn sàng đào tạo"),
    IN_TRAINING("Đang đào tạo"),
    TRAINING_COMPLETED("Đào tạo xong"),
    BREEDING("Chó giống"),
    DISQUALIFIED("Chó thải loại");

    private final String label;

    FeedingStageCode(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public static FeedingStageCode fromDogStatusCode(DogStatusCode code) {
        return FeedingStageCode.valueOf(code.name());
    }
}
