package vn.edu.fpt.bdbp.dogservice.util.validator;

import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.dogservice.util.enums.CoupleStatus;

import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

public final class CoupleStatusTransitionValidator {

    private static final Map<CoupleStatus, Set<CoupleStatus>> ALLOWED = new EnumMap<>(CoupleStatus.class);

    static {
        ALLOWED.put(CoupleStatus.READY_TO_MATE, EnumSet.of(CoupleStatus.READY_TO_MATE, CoupleStatus.MONITORING));
        ALLOWED.put(CoupleStatus.MONITORING, EnumSet.of(CoupleStatus.MONITORING, CoupleStatus.SUCCESS));
        ALLOWED.put(CoupleStatus.SUCCESS, EnumSet.of(CoupleStatus.SUCCESS, CoupleStatus.READY_TO_MATE));
    }

    private CoupleStatusTransitionValidator() {
    }

    public static void assertAllowedTransition(CoupleStatus from, CoupleStatus to) {
        if (from == null || to == null) {
            throw new BadRequestException("Thiếu trạng thái cặp đôi nguồn hoặc đích");
        }
        if (from == to) {
            return;
        }
        Set<CoupleStatus> allowed = ALLOWED.get(from);
        if (allowed == null || !allowed.contains(to)) {
            throw new BadRequestException(
                    String.format("Chuyển trạng thái cặp đôi không hợp lệ: %s sang %s", from.getLabel(), to.getLabel()));
        }
    }
}
