package com.dw.agentapp.errors;

import static com.dw.agentapp.config.Constants.CORRELATION_ID_HEADER;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

/**
 * Standard error response body for every 4xx/5xx returned by this API, per the company REST API
 * design guidelines' Error Model (section 2.2.7.2). Lives in the top-level {@code errors} package
 * (parallel to {@code service}/{@code model}), alongside {@link ErrorDetail}.
 *
 * transactionId is aligned with {@link com.dw.agentapp.model.SuccessResponse}: it echoes the
 * caller's {@code x-correlation-id} request header (resolved automatically at build time, so neither
 * the global ExceptionTranslator nor endpoint business logic passes it), and is omitted entirely when
 * the caller didn't send one — NEVER a fabricated/random UUID, so one correlation id traces a single
 * request across its success OR error response and the server logs. code/message/details carry the
 * failure classification, human-readable summary, and per-field problems.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse {

    private final String transactionId;
    private final String code;
    private final String message;
    private final List<ErrorDetail> details;

    private ErrorResponse(Builder builder) {
        this.transactionId = resolveTransactionId();
        this.code = builder.code;
        this.message = builder.message;
        this.details = builder.details;
    }

    public static Builder builder() {
        return new Builder();
    }

    // Identical resolution to SuccessResponse.resolveTransactionId() so success and error bodies derive
    // transactionId the exact same way; the CORRELATION_ID_HEADER constant is shared via config.Constants.
    private static String resolveTransactionId() {
        if (RequestContextHolder.getRequestAttributes() instanceof ServletRequestAttributes servletAttributes) {
            String correlationId = servletAttributes.getRequest().getHeader(CORRELATION_ID_HEADER);
            if (correlationId != null && !correlationId.isBlank()) {
                return correlationId;
            }
        }
        return null;
    }

    public String getTransactionId() {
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

        private String code;
        private String message;
        private List<ErrorDetail> details;

        private Builder() {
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
