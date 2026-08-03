package io.jodessey.backend.user;

import java.util.Locale;
import java.util.Objects;

public record Email(String value) {

    public Email {
        Objects.requireNonNull(value, "email must not be null");
        value = value.trim().toLowerCase(Locale.ROOT);

        if (value.isBlank() || !value.contains("@")) {
            throw new IllegalArgumentException("not a valid email:" + value);
        }
    }

    @Override
    public String toString() {
        // We are getting a notnull annotation warning but this is contractually not null so we are okay
        return value;
    }

}
