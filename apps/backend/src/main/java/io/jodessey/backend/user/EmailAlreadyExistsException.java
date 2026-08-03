package io.jodessey.backend.user;

import io.jodessey.backend.common.DomainException;
import io.jodessey.backend.common.ServiceErrorCode;

public class EmailAlreadyExistsException extends DomainException {
    public EmailAlreadyExistsException(String email) {
        super(ServiceErrorCode.CONFLICT, "User with email already exists: " + email);
    }
}
