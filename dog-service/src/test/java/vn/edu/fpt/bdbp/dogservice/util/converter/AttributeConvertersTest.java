package vn.edu.fpt.bdbp.dogservice.util.converter;

import org.junit.jupiter.api.Test;
import vn.edu.fpt.bdbp.dogservice.util.enums.BreedingReadinessStatus;
import vn.edu.fpt.bdbp.dogservice.util.enums.CoupleStatus;
import vn.edu.fpt.bdbp.dogservice.util.enums.Gender;
import vn.edu.fpt.bdbp.dogservice.util.enums.ParentSource;

import static org.junit.jupiter.api.Assertions.*;

class AttributeConvertersTest {

    private final GenderDbConverter genderCv = new GenderDbConverter();
    private final ParentSourceDbConverter parentCv = new ParentSourceDbConverter();
    private final BreedingReadinessDbConverter breedCv = new BreedingReadinessDbConverter();
    private final CoupleStatusDbConverter coupleCv = new CoupleStatusDbConverter();

    @Test
    void gender_nullToDbAndBack() {
        assertNull(genderCv.convertToDatabaseColumn(null));
        assertNull(genderCv.convertToEntityAttribute(null));
    }

    @Test
    void gender_roundTrip_label() {
        String col = genderCv.convertToDatabaseColumn(Gender.MALE);
        assertEquals(Gender.MALE, genderCv.convertToEntityAttribute(col));
    }

    @Test
    void gender_invalidLabel_throws() {
        assertThrows(IllegalArgumentException.class, () -> genderCv.convertToEntityAttribute("not-a-gender"));
    }

    @Test
    void parentSource_nullAndBlank() {
        assertNull(parentCv.convertToDatabaseColumn(null));
        assertNull(parentCv.convertToEntityAttribute(null));
        assertNull(parentCv.convertToEntityAttribute("   "));
    }

    @Test
    void parentSource_roundTrip() {
        String col = parentCv.convertToDatabaseColumn(ParentSource.MANUAL);
        assertEquals(ParentSource.MANUAL, parentCv.convertToEntityAttribute(col));
    }

    @Test
    void breedingReadiness_blankToNull() {
        assertNull(breedCv.convertToEntityAttribute(""));
        assertNull(breedCv.convertToEntityAttribute("  "));
    }

    @Test
    void breedingReadiness_roundTrip() {
        var s = BreedingReadinessStatus.READY;
        String col = breedCv.convertToDatabaseColumn(s);
        assertEquals(s, breedCv.convertToEntityAttribute(col));
    }

    @Test
    void coupleStatus_nullFromDb() {
        assertNull(coupleCv.convertToEntityAttribute(null));
    }

    @Test
    void coupleStatus_roundTrip_byValueString() {
        CoupleStatus s = CoupleStatus.MONITORING;
        String col = coupleCv.convertToDatabaseColumn(s);
        assertEquals(s, coupleCv.convertToEntityAttribute(String.valueOf(s.getValue())));
    }

    @Test
    void coupleStatus_invalid_throws() {
        assertThrows(IllegalArgumentException.class, () -> coupleCv.convertToEntityAttribute("UNKNOWN_STATUS_XYZ"));
    }
}
