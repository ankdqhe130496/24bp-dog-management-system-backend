package vn.edu.fpt.bdbp.dogservice.util;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = false)
public class DogStatusDbConverter implements AttributeConverter<DogStatus, String> {

    @Override
    public String convertToDatabaseColumn(DogStatus attribute) {
        return attribute == null ? null : attribute.getLabel();
    }

    @Override
    public DogStatus convertToEntityAttribute(String dbData) {
        return DogStatus.fromLabel(dbData);
    }
}
