package com.dw.agentapp.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.AssertTrue;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Request body for {@code PATCH /accounts/{accountIdentifier}/roles/{roleContactIdentifier}/role-code/{roleCode}/notes}.
 * Cross-field validated against 3 variant(s): 'path' selects
 * which variant's constraints the remaining field(s) must satisfy — see isValidVariant().
 */
public record PatchAccountsRolesRoleCodeNotesRequest(
    @NotBlank String op,
    @NotBlank String path,
    Object value
) {

    @AssertTrue(message = "request body does not satisfy the constraints for the given path")
    // isXxx() naming is required for @AssertTrue to be picked up as a Bean Validation constraint, but the same naming makes Jackson/springdoc think it's a real "validVariant" property — @JsonIgnore/@Schema(hidden) suppress that so it doesn't leak into (de)serialization or the OpenAPI schema.
    @JsonIgnore
    @Schema(hidden = true)
    public boolean isValidVariant() {
        if (!java.util.Objects.equals(op, "replace")) {
            return false;
        }
        if (java.util.Objects.equals(path, "/roleContactIdentifier")) {
            return value instanceof Number && ((Number) value).doubleValue() >= 0d && ((Number) value).doubleValue() <= 99999999999d;
        }
        if (java.util.Objects.equals(path, "/ownerContactIdentifier")) {
            return value instanceof Number && ((Number) value).doubleValue() >= 0d && ((Number) value).doubleValue() <= 99999999999d;
        }
        if (java.util.Objects.equals(path, "/logicalDeleteDate")) {
            return value instanceof String && ((String) value).matches("^\\d{4}-\\d{2}-\\d{2}$");
        }
        return false;
    }
}
