package vn.edu.fpt.bdbp.dogservice.util.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import vn.edu.fpt.bdbp.dogservice.util.enums.CoupleStatus;

@Converter(autoApply = false)
public class CoupleStatusDbConverter implements AttributeConverter<CoupleStatus, String> {

    @Override
    public String convertToDatabaseColumn(CoupleStatus attribute) {
        return attribute == null ? null : attribute.getLabel();
    }

    @Override
    public CoupleStatus convertToEntityAttribute(String dbData) {
        return CoupleStatus.fromLabel(dbData);
    }
}
