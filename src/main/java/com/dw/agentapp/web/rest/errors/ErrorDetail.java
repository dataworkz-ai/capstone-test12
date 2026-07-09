package com.dw.agentapp.web.rest.errors;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * One entry in {@link ErrorResponse#getDetails()} — e.g. a single field validation failure.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorDetail {

    private final String code;
    private final String target;
    private final String description;

    private ErrorDetail(Builder builder) {
        this.code = builder.code;
        this.target = builder.target;
        this.description = builder.description;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getCode() {
        return code;
    }

    public String getTarget() {
        return target;
    }

    public String getDescription() {
        return description;
    }

    public static final class Builder {

        private String code;
        private String target;
        private String description;

        private Builder() {
        }

        public Builder code(String code) {
            this.code = code;
            return this;
        }

        public Builder target(String target) {
            this.target = target;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public ErrorDetail build() {
            return new ErrorDetail(this);
        }
    }
}
