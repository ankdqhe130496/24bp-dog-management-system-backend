package vn.edu.fpt.bdbp.dogservice.util.validator;

import org.junit.jupiter.api.Test;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.dogservice.util.enums.CoupleStatus;

import static org.junit.jupiter.api.Assertions.*;

class CoupleStatusTransitionValidatorTest {

    @Test
    void nullFrom_throws() {
        assertThrows(BadRequestException.class,
                () -> CoupleStatusTransitionValidator.assertAllowedTransition(null, CoupleStatus.MONITORING));
    }

    @Test
    void sameStatus_noOp() {
        assertDoesNotThrow(() -> CoupleStatusTransitionValidator.assertAllowedTransition(
                CoupleStatus.READY_TO_MATE, CoupleStatus.READY_TO_MATE));
    }

    @Test
    void readyToMonitoring_ok() {
        assertDoesNotThrow(() -> CoupleStatusTransitionValidator.assertAllowedTransition(
                CoupleStatus.READY_TO_MATE, CoupleStatus.MONITORING));
    }

    @Test
    void monitoringToSuccess_ok() {
        assertDoesNotThrow(() -> CoupleStatusTransitionValidator.assertAllowedTransition(
                CoupleStatus.MONITORING, CoupleStatus.SUCCESS));
    }

    @Test
    void successToReady_ok() {
        assertDoesNotThrow(() -> CoupleStatusTransitionValidator.assertAllowedTransition(
                CoupleStatus.SUCCESS, CoupleStatus.READY_TO_MATE));
    }

    @Test
    void invalidJump_throws() {
        assertThrows(BadRequestException.class, () -> CoupleStatusTransitionValidator.assertAllowedTransition(
                CoupleStatus.READY_TO_MATE, CoupleStatus.SUCCESS));
    }
}
