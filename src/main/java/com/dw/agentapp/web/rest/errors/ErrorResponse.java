package com.dw.agentapp.web.rest.errors;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import java.util.UUID;

/**
 * Standard error response body for every 4xx/5xx returned by this API, per the company REST API
 * design guidelines' Error Model (section 2.2.7.2).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse {

    private final UUID transactionId;
    private final String code;
    private final String message;
    private final List<ErrorDetail> details;

    private ErrorResponse(Builder builder) {
        this.transactionId = builder.transactionId;
        this.code = builder.code;
        this.message = builder.message;
        this.details = builder.details;
    }

    public static Builder builder() {
        return new Builder();
    }

    public UUID getTransactionId() {
        return transactionId;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public List<ErrorDetail> getDetails() {
        return details;
    }

    public static final class Builder {

        private UUID transactionId;
        private String code;
        private String message;
        private List<ErrorDetail> details;

        private Builder() {
        }

        public Builder transactionId(UUID transactionId) {
            this.transactionId = transactionId;
            return this;
        }

        public Builder code(String code) {
            this.code = code;
            return this;
        }

        public Builder message(String message) {
            this.message = message;
            return this;
        }

        public Builder details(List<ErrorDetail> details) {
            this.details = details;
            return this;
        }

        public ErrorResponse build() {
            return new ErrorResponse(this);
        }
    }
}
