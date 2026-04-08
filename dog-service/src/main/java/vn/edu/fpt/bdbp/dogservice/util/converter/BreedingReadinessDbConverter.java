package vn.edu.fpt.bdbp.dogservice.util.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import vn.edu.fpt.bdbp.dogservice.util.enums.BreedingReadinessStatus;

@Converter(autoApply = false)
public class BreedingReadinessDbConverter implements AttributeConverter<BreedingReadinessStatus, String> {

    @Override
    public String convertToDatabaseColumn(BreedingReadinessStatus attribute) {
        return attribute == null ? null : attribute.getLabel();
    }

    @Override
    public BreedingReadinessStatus convertToEntityAttribute(String dbData) {
        return dbData == null || dbData.isBlank() ? null : BreedingReadinessStatus.fromLabel(dbData);
    }
}
