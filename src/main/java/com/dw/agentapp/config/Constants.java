package com.dw.agentapp.config;

/**
 * Application constants shared across the generated app (API response envelope, correlation
 * id header, and the sensitive-field log denylist). Single source of truth so these literals
 * are never re-declared per class.
 */
public final class Constants {

    /** Request header carrying the caller's correlation id; echoed back as transactionId on EVERY response (success and error alike) so one id traces a request across its response and the logs. */
    public static final String CORRELATION_ID_HEADER = "x-correlation-id";
    /** code value on every 2xx SuccessResponse body. */
    public static final String RESPONSE_SUCCESS_CODE = "success";
    /** message on a 2xx SuccessResponse that carries no data payload. */
    public static final String RESPONSE_SUCCESS_MESSAGE = "Request successful";
    /** code on a field-level validation ErrorResponse. */
    public static final String ERROR_VALIDATION_CODE = "VALIDATION_ERROR";
    /** Case-insensitive regex matching field/property names whose VALUES must never be written to logs. Use as name.matches(SENSITIVE_FIELD_NAME_REGEX) to decide whether to mask a value. */
    public static final String SENSITIVE_FIELD_NAME_REGEX = "(?i).*(password|passwd|pwd|secret|token|apikey|api[_-]?key|accesskey|access[_-]?key|ssn|social[_-]?security|creditcard|credit[_-]?card|card[_-]?number|cardno|cvv|cvc|cardpin|pincode|pin[_-]?number|authtoken|auth[_-]?token|privatekey|private[_-]?key|credential).*";

    private Constants() {
    }
}
