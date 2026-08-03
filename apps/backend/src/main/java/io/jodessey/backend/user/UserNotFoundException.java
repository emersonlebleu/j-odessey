package io.jodessey.backend.user;

import io.jodessey.backend.common.DomainException;
import io.jodessey.backend.common.ServiceErrorCode;

public class UserNotFoundException extends DomainException {
    public UserNotFoundException(Long id) {
        super(ServiceErrorCode.NOT_FOUND, "User not found: " + id);
    }
}
