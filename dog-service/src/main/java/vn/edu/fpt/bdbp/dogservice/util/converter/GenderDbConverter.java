package vn.edu.fpt.bdbp.dogservice.util.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import vn.edu.fpt.bdbp.dogservice.util.enums.Gender;

@Converter(autoApply = false)
public class GenderDbConverter implements AttributeConverter<Gender, String> {

    @Override
    public String convertToDatabaseColumn(Gender attribute) {
        return attribute == null ? null : attribute.getLabel();
    }

    @Override
    public Gender convertToEntityAttribute(String dbData) {
        return Gender.fromLabel(dbData);
    }
}

