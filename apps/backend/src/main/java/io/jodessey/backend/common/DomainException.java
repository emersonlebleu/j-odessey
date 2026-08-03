package io.jodessey.backend.common;



public abstract class DomainException extends RuntimeException {
    private final ServiceErrorCode errorCode;

    protected DomainException(ServiceErrorCode errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public ServiceErrorCode getErrorCode() {
        return errorCode;
    }
}
