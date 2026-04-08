package vn.edu.fpt.bdbp.dogservice.util.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import vn.edu.fpt.bdbp.dogservice.util.enums.ParentSource;

@Converter(autoApply = false)
public class ParentSourceDbConverter implements AttributeConverter<ParentSource, String> {

    @Override
    public String convertToDatabaseColumn(ParentSource attribute) {
        return attribute == null ? null : attribute.getLabel();
    }

    @Override
    public ParentSource convertToEntityAttribute(String dbData) {
        return dbData == null || dbData.isBlank() ? null : ParentSource.fromLabel(dbData);
    }
}
