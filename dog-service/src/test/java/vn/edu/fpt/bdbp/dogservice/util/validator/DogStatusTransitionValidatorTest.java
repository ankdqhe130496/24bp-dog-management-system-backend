package vn.edu.fpt.bdbp.dogservice.util.validator;

import org.junit.jupiter.api.Test;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.dogservice.entity.DogStatus;
import vn.edu.fpt.bdbp.dogservice.util.enums.DogStatusCode;

import static org.junit.jupiter.api.Assertions.*;

class DogStatusTransitionValidatorTest {

    @Test
    void resolveWorkflowCode_null_throws() {
        assertThrows(BadRequestException.class, () -> DogStatusTransitionValidator.resolveWorkflowCode(null));
    }

    @Test
    void resolveWorkflowCode_byLabel_returnsCode() {
        DogStatus st = new DogStatus();
        st.setId(5L);
        st.setStatusName(DogStatusCode.BREEDING.getLabel());
        assertEquals(DogStatusCode.BREEDING, DogStatusTransitionValidator.resolveWorkflowCode(st));
    }

    @Test
    void resolveWorkflowCode_byId_returnsCode() {
        DogStatus st = new DogStatus();
        st.setId(0L);
        st.setStatusName("invalid");
        assertEquals(DogStatusCode.PUPPY, DogStatusTransitionValidator.resolveWorkflowCode(st));
    }

    @Test
    void resolveWorkflowCode_invalid_throws() {
        DogStatus st = new DogStatus();
        st.setId(999L);
        st.setStatusName("???");
        assertThrows(BadRequestException.class, () -> DogStatusTransitionValidator.resolveWorkflowCode(st));
    }

    @Test
    void assertAllowedTransition_sameId_noOp() {
        DogStatus a = new DogStatus();
        a.setId(1L);
        a.setStatusName("0");
        DogStatus b = new DogStatus();
        b.setId(1L);
        b.setStatusName("1");
        assertDoesNotThrow(() -> DogStatusTransitionValidator.assertAllowedTransition(a, b));
    }

    @Test
    void assertAllowedTransition_puppyToJuvenile_ok() {
        DogStatus from = status(0L, DogStatusCode.PUPPY.getLabel());
        DogStatus to = status(1L, DogStatusCode.JUVENILE.getLabel());
        assertDoesNotThrow(() -> DogStatusTransitionValidator.assertAllowedTransition(from, to));
    }

    @Test
    void assertAllowedTransition_invalid_throws() {
        DogStatus from = status(0L, DogStatusCode.PUPPY.getLabel());
        DogStatus to = status(5L, DogStatusCode.BREEDING.getLabel());
        assertThrows(BadRequestException.class, () -> DogStatusTransitionValidator.assertAllowedTransition(from, to));
    }

    @Test
    void assertAllowedTransition_nullFrom_throws() {
        DogStatus to = status(1L, DogStatusCode.JUVENILE.getLabel());
        assertThrows(BadRequestException.class, () -> DogStatusTransitionValidator.assertAllowedTransition(null, to));
    }

    @Test
    void assertAllowedTransition_byCode_same_ok() {
        assertDoesNotThrow(() -> DogStatusTransitionValidator.assertAllowedTransition(
                DogStatusCode.PUPPY, DogStatusCode.PUPPY));
    }

    @Test
    void assertAllowedTransition_byCode_invalid_throws() {
        assertThrows(BadRequestException.class, () -> DogStatusTransitionValidator.assertAllowedTransition(
                DogStatusCode.DISQUALIFIED, DogStatusCode.PUPPY));
    }

    private static DogStatus status(Long id, String name) {
        DogStatus s = new DogStatus();
        s.setId(id);
        s.setStatusName(name);
        return s;
    }
}
