package com.dw.agentapp.errors;

import java.util.List;

/**
 * Business-rule failure raised from generated service code.
 *
 * <p>Service methods throw this instead of hand-building a {@code ResponseEntity} + {@link ErrorResponse}:
 * {@link ExceptionTranslator} renders it, so every error leaving the application has the identical shape
 * (transactionId resolved from {@code x-correlation-id}, code, message, and per-field details) whether it
 * came from Bean Validation, the framework, or business logic. Throwing also rolls back the surrounding
 * {@code @Transactional} method, which returning a response object does not.
 */
public class ApiException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final int status;
    private final String code;
    private final List<ErrorDetail> details;

    /** Failure not attributable to one specific field (e.g. a "not found" outcome). */
    public ApiException(int status, String code, String message) {
        this(status, code, message, (List<ErrorDetail>) null);
    }

    /**
     * Failure attributable to one specific input field — {@code target} is the offending field/path-variable
     * name, reported in {@code details} exactly as Bean Validation failures are.
     */
    public ApiException(int status, String code, String message, String target) {
        this(status, code, message, List.of(ErrorDetail.builder().code(code).target(target).description(message).build()));
    }

    /** Failure listing several distinct field-level problems together. */
    public ApiException(int status, String code, String message, List<ErrorDetail> details) {
        super(message);
        this.status = status;
        this.code = code;
        this.details = details;
    }

    public int getStatus() {
        return status;
    }

    public String getCode() {
        return code;
    }

    public List<ErrorDetail> getDetails() {
        return details;
    }
}
