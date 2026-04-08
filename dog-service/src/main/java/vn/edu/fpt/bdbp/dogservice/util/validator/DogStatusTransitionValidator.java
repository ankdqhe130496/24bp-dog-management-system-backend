package vn.edu.fpt.bdbp.dogservice.util.validator;

import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.dogservice.entity.DogStatus;
import vn.edu.fpt.bdbp.dogservice.util.enums.DogStatusCode;

import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

public final class DogStatusTransitionValidator {

    private static final Map<DogStatusCode, Set<DogStatusCode>> ALLOWED = new EnumMap<>(DogStatusCode.class);

    static {
        ALLOWED.put(DogStatusCode.PUPPY, EnumSet.of(DogStatusCode.PUPPY, DogStatusCode.JUVENILE));
        ALLOWED.put(DogStatusCode.JUVENILE,
                EnumSet.of(DogStatusCode.JUVENILE, DogStatusCode.READY_FOR_TRAINING, DogStatusCode.BREEDING));
        ALLOWED.put(DogStatusCode.READY_FOR_TRAINING,
                EnumSet.of(DogStatusCode.READY_FOR_TRAINING, DogStatusCode.IN_TRAINING));
        ALLOWED.put(DogStatusCode.IN_TRAINING,
                EnumSet.of(DogStatusCode.IN_TRAINING, DogStatusCode.TRAINING_COMPLETED));
        ALLOWED.put(DogStatusCode.TRAINING_COMPLETED,
                EnumSet.of(DogStatusCode.TRAINING_COMPLETED, DogStatusCode.DISQUALIFIED));
        ALLOWED.put(DogStatusCode.BREEDING, EnumSet.of(DogStatusCode.BREEDING, DogStatusCode.DISQUALIFIED));
        ALLOWED.put(DogStatusCode.DISQUALIFIED, EnumSet.of(DogStatusCode.DISQUALIFIED));
    }

    private DogStatusTransitionValidator() {
    }

    public static DogStatusCode resolveWorkflowCode(DogStatus status) {
        if (status == null) {
            throw new BadRequestException("Trạng thái chó không hợp lệ (thiếu dữ liệu)");
        }
        try {
            return DogStatusCode.fromLabel(status.getStatusName());
        } catch (IllegalArgumentException e1) {
            try {
                return DogStatusCode.fromValue(status.getId().intValue());
            } catch (IllegalArgumentException e2) {
                throw new BadRequestException(
                        "Không gắn được trạng thái với quy trình (id=" + status.getId()
                                + ", tên=\"" + status.getStatusName() + "\"). Kiểm tra dữ liệu trạng thái chó.");
            }
        }
    }

    public static void assertAllowedTransition(DogStatus from, DogStatus to) {
        if (from == null || to == null) {
            throw new BadRequestException("Thiếu trạng thái nguồn hoặc đích");
        }
        if (from.getId().equals(to.getId())) {
            return;
        }
        DogStatusCode fromCode = resolveWorkflowCode(from);
        DogStatusCode toCode = resolveWorkflowCode(to);
        assertAllowedTransition(fromCode, toCode);
    }

    public static void assertAllowedTransition(DogStatusCode fromCode, DogStatusCode toCode) {
        if (fromCode == toCode) {
            return;
        }
        Set<DogStatusCode> allowed = ALLOWED.get(fromCode);
        if (allowed == null || !allowed.contains(toCode)) {
            throw new BadRequestException(
                    String.format("Chuyển trạng thái không hợp lệ: %s sang %s", fromCode.getLabel(), toCode.getLabel()));
        }
    }
}
