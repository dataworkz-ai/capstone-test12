package com.dw.agentapp.model;

import static com.dw.agentapp.config.Constants.CORRELATION_ID_HEADER;
import static com.dw.agentapp.config.Constants.RESPONSE_SUCCESS_CODE;
import static com.dw.agentapp.config.Constants.RESPONSE_SUCCESS_MESSAGE;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

/**
 * Standard success response envelope for every 2xx response body returned by this API:
 * transactionId echoes the caller's {@code x-correlation-id} request header, omitted entirely when
 * the caller didn't send one (never a fabricated ID); code is always "success"; message is only
 * populated when there is no data to return ("Request successful" — e.g. a custom endpoint with no
 * meaningful payload); data carries the endpoint's actual response payload when there is one.
 *
 * Lives in the {@code model} package alongside the endpoint request records. All literal values
 * (header name, code, no-data message) come from {@link com.dw.agentapp.config.Constants} so this
 * envelope and {@link com.dw.agentapp.errors.ErrorResponse} stay in lock-step.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SuccessResponse<T> {

    private final String transactionId;
    private final String message;
    private final T data;

    private SuccessResponse(String transactionId, T data) {
        this.transactionId = transactionId;
        this.data = data;
        this.message = (data == null) ? RESPONSE_SUCCESS_MESSAGE : null;
    }

    public static <T> SuccessResponse<T> of(T data) {
        return new SuccessResponse<>(resolveTransactionId(), data);
    }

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
        return RESPONSE_SUCCESS_CODE;
    }

    public String getMessage() {
        return message;
    }

    public T getData() {
        return data;
    }
}
