package io.jodessey.backend.user;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
class EmailConverter implements AttributeConverter<Email, String> {
    @Override
    public String convertToDatabaseColumn(Email email) {
        return email == null ? null: email.value();
    }

    /*
    This runs on data coming out of the database as well, so if a bad row got
    in, we wouldn't be able to read it.
     */
    @Override
    public Email convertToEntityAttribute(String dbValue) {
        return dbValue == null ? null: new Email(dbValue);
    }
}
