package com.dw.agentapp.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Request body for {@code PATCH /accounts/{accountIdentifier}/roles/{roleContactIdentifier}/owner/{ownerContactIdentifier}/role-code/{roleCode}/poa/review}.
 */
public record PatchAccountsRolesOwnerRoleCodePoaReviewRequest(
    @NotBlank @Size(max = 10) String reviewOutcome,
    @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$") String nextReviewDueDate,
    @Size(max = 10) String rejectionReasonCode,
    @Size(max = 11) String escalatedToUserId
) {}
