package com.dw.agentapp.service;

import com.dw.agentapp.repository.AcctRolePoaRepository;
import com.dw.agentapp.model.PatchAccountsRolesOwnerRoleCodePoaReviewRequest;
import com.dw.agentapp.domain.AcctRolePoa;
import com.dw.agentapp.domain.AcctRolePoaId;
import java.util.LinkedHashMap;
import java.util.Optional;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Map;
import java.util.List;
import java.time.LocalDate;
import java.time.Instant;
import java.time.format.DateTimeParseException;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import com.dw.agentapp.web.rest.errors.ErrorResponse;
import com.dw.agentapp.web.rest.errors.ErrorDetail;
import com.dw.agentapp.web.rest.SuccessResponse;

/**
 * Custom service wrapper for endpoints operating on: AcctRolePoa.
 * Each method below corresponds to one additional_attribute.endpoints entry that shares
 * this entity set. Business logic is generated from businessLogicPrompt via
 * CODE_CHANGES_MODEL_API_KEY when configured; otherwise it's a TODO stub.
 */
@Service
@Transactional
public class CapstoneTest12ServiceWrapper {

    private final Logger log = LoggerFactory.getLogger(CapstoneTest12ServiceWrapper.class);

    private final AcctRolePoaRepository acctRolePoaRepository;

    public CapstoneTest12ServiceWrapper(AcctRolePoaRepository acctRolePoaRepository) {
        this.acctRolePoaRepository = acctRolePoaRepository;
    }

    /**
     * Reads one request header's value by name (e.g. resolveHeader("x-app-name")).
     * Returns null if the header wasn't sent — callers must handle that case themselves.
     */
    private String resolveHeader(String headerName) {
        if (RequestContextHolder.getRequestAttributes() instanceof ServletRequestAttributes servletAttributes) {
            return servletAttributes.getRequest().getHeader(headerName);
        }
        return null;
    }

    /**
     * Parses a String path/request value into a Long, returning null (never throwing) if it
     * isn't a valid number. Assigning the result to one local (e.g. `Long acctId =
     * parseLongOrNull(accountIdentifier);`) keeps that local effectively final in one
     * statement, so it can be captured inside a stream lambda — writing your own try/catch
     * with a fallback assignment in the catch block produces a variable Java will reject as
     * "not effectively final" the moment a lambda (e.g. .filter(row -> ...)) reads it.
     */
    private Long parseLongOrNull(String value) {
        try {
            return value == null ? null : Long.valueOf(value);
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    /**
     * Parses a String value (expected YYYY-MM-DD) into a LocalDate, returning null (never
     * throwing) if it isn't a valid calendar date. Same effectively-final reasoning as
     * parseLongOrNull above — this applies to ANY type you parse with a try/catch fallback,
     * not just numbers: `LocalDate cutoff = null; try { cutoff = LocalDate.parse(...); }
     * catch (...) { }` is TWO assignments to the same local (the initializer plus the
     * reassignment), which is legal on its own but not effectively final — Java rejects it the
     * moment a lambda later reads `cutoff`. Prefer this helper (or a same-shaped one you add)
     * over writing your own multi-assignment try/catch for any value that will be used inside
     * a stream lambda.
     */
    private LocalDate parseLocalDateOrNull(String value) {
        try {
            return value == null ? null : LocalDate.parse(value);
        } catch (DateTimeParseException ex) {
            return null;
        }
    }

    /**
     * {@code PATCH /accounts/{accountIdentifier}/roles/{roleContactIdentifier}/owner/{ownerContactIdentifier}/role-code/{roleCode}/poa/review}
     *
     * Business logic prompt:
     *   Validation Rules: validate the path variables per their stated rules — all 4 identify the exact existing ACCT_ROLE_POA record being reviewed. For the request body: reviewOutcome is required and must be exactly one of the literal values "APPROVED", "REJECTED", or "ESCALATED" (case-sensitive) — reject any other value with 400. Then apply these conditionally-required rules based on reviewOutcome's value:
     *    If reviewOutcome is "APPROVED": nextReviewDueDate is required, must be a valid calendar date in YYYY-MM-DD format, and must be strictly after today's date (a review can't be due in the past). rejectionReasonCode and escalatedToUserId must NOT be provided together with APPROVED — reject with 400 if either is present.
     *    If reviewOutcome is "REJECTED": rejectionReasonCode is required and must not exceed 10 characters. nextReviewDueDate and escalatedToUserId must NOT be provided — reject with 400 if either is present.
     *    If reviewOutcome is "ESCALATED": escalatedToUserId is required and must not exceed 11 characters. nextReviewDueDate and rejectionReasonCode must NOT be provided — reject with 400 if either is present.
     *    Return HTTP 400 with a meaningful message (naming exactly which field was missing or shouldn't have been present) for any of the above violations, before touching the database.
     *    Core Business Logic — single table, conditional update: look up the ACCT_ROLE_POA row by its full primary key from the path (ACCT_ID, OWN_CON_ID, POA_CON_ID, ROLE_CD). If no row is found, return HTTP 404 Not Found. If found:
     *    For APPROVED: leave the entity's own columns unchanged except refreshing the 3 revision audit fields (REVSN_TS = now, REVSN_PGM_NA = appName from header, REVSN_UID_CD = changeByUserId from header) — this endpoint doesn't have a column to store nextReviewDueDate itself, but still perform the update (and the audit refresh) to record that a review happened.
     *    For REJECTED or ESCALATED: same as above — refresh only the 3 revision audit fields, no other entity column changes (there's no column on ACCT_ROLE_POA for rejection reason or escalation target either).
     *    Return HTTP 200 with the updated record (echo reviewOutcome and whichever of nextReviewDueDate/rejectionReasonCode/escalatedToUserId was provided, alongside the entity's existing fields) — this response documents what review decision was recorded, even though only the audit columns actually change in the table.
     *    If an unexpected error occurs during the Oracle operations, return HTTP 500 with a meaningful error message.
     */
    public ResponseEntity<?> patchAccountsRolesOwnerRoleCodePoaReview(String accountIdentifier, String roleContactIdentifier, String ownerContactIdentifier, String roleCode, PatchAccountsRolesOwnerRoleCodePoaReviewRequest request) {
        Long acctId = parseLongOrNull(accountIdentifier);
        Long roleConId = parseLongOrNull(roleContactIdentifier);
        Long ownConId = parseLongOrNull(ownerContactIdentifier);
        if (acctId == null) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("VALIDATION_ERROR").message("accountIdentifier must be a valid number").build());
        }
        if (roleConId == null) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("VALIDATION_ERROR").message("roleContactIdentifier must be a valid number").build());
        }
        if (ownConId == null) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("VALIDATION_ERROR").message("ownerContactIdentifier must be a valid number").build());
        }
        if (roleCode == null || roleCode.isBlank()) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("VALIDATION_ERROR").message("roleCode is required").build());
        }
        String reviewOutcome = request.reviewOutcome();
        String nextReviewDueDate = request.nextReviewDueDate();
        String rejectionReasonCode = request.rejectionReasonCode();
        String escalatedToUserId = request.escalatedToUserId();
        if (reviewOutcome == null || reviewOutcome.isBlank()) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("VALIDATION_ERROR").message("reviewOutcome is required").build());
        }
        if (!"APPROVED".equals(reviewOutcome) && !"REJECTED".equals(reviewOutcome) && !"ESCALATED".equals(reviewOutcome)) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("VALIDATION_ERROR").message("reviewOutcome must be one of APPROVED, REJECTED, or ESCALATED").build());
        }
        if ("APPROVED".equals(reviewOutcome)) {
        if (nextReviewDueDate == null || nextReviewDueDate.isBlank()) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("VALIDATION_ERROR").message("nextReviewDueDate is required when reviewOutcome is APPROVED").build());
        }
        LocalDate parsedNextReviewDueDate = parseLocalDateOrNull(nextReviewDueDate);
        if (parsedNextReviewDueDate == null) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("VALIDATION_ERROR").message("nextReviewDueDate must be a valid date in YYYY-MM-DD format").build());
        }
        if (!parsedNextReviewDueDate.isAfter(LocalDate.now())) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("VALIDATION_ERROR").message("nextReviewDueDate must be after today").build());
        }
        if (rejectionReasonCode != null && !rejectionReasonCode.isBlank()) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("VALIDATION_ERROR").message("rejectionReasonCode must not be provided when reviewOutcome is APPROVED").build());
        }
        if (escalatedToUserId != null && !escalatedToUserId.isBlank()) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("VALIDATION_ERROR").message("escalatedToUserId must not be provided when reviewOutcome is APPROVED").build());
        }
        }
        if ("REJECTED".equals(reviewOutcome)) {
        if (rejectionReasonCode == null || rejectionReasonCode.isBlank()) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("VALIDATION_ERROR").message("rejectionReasonCode is required when reviewOutcome is REJECTED").build());
        }
        if (rejectionReasonCode.length() > 10) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("VALIDATION_ERROR").message("rejectionReasonCode must not exceed 10 characters").build());
        }
        if (nextReviewDueDate != null && !nextReviewDueDate.isBlank()) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("VALIDATION_ERROR").message("nextReviewDueDate must not be provided when reviewOutcome is REJECTED").build());
        }
        if (escalatedToUserId != null && !escalatedToUserId.isBlank()) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("VALIDATION_ERROR").message("escalatedToUserId must not be provided when reviewOutcome is REJECTED").build());
        }
        }
        if ("ESCALATED".equals(reviewOutcome)) {
        if (escalatedToUserId == null || escalatedToUserId.isBlank()) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("VALIDATION_ERROR").message("escalatedToUserId is required when reviewOutcome is ESCALATED").build());
        }
        if (escalatedToUserId.length() > 11) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("VALIDATION_ERROR").message("escalatedToUserId must not exceed 11 characters").build());
        }
        if (nextReviewDueDate != null && !nextReviewDueDate.isBlank()) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("VALIDATION_ERROR").message("nextReviewDueDate must not be provided when reviewOutcome is ESCALATED").build());
        }
        if (rejectionReasonCode != null && !rejectionReasonCode.isBlank()) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("VALIDATION_ERROR").message("rejectionReasonCode must not be provided when reviewOutcome is ESCALATED").build());
        }
        }
        try {
        AcctRolePoaId acctRolePoaId = new AcctRolePoaId(acctId, ownConId, roleConId, roleCode);
        Optional<AcctRolePoa> acctRolePoaOptional = acctRolePoaRepository.findById(acctRolePoaId);
        if (acctRolePoaOptional.isEmpty()) {
        log.warn("ACCT_ROLE_POA not found for account {}, owner {}, role contact {}, role code {}", acctId, ownConId, roleConId, roleCode);
        return ResponseEntity.status(404).body(ErrorResponse.builder().code("ACCT_ROLE_POA_NOT_FOUND").message("ACCT_ROLE_POA record not found for the provided identifiers").build());
        }
        AcctRolePoa acctRolePoa = acctRolePoaOptional.get();
        Instant now = Instant.now();
        String appName = resolveHeader("x-app-name");
        String changeByUserId = resolveHeader("x-change-by-user-id");
        acctRolePoa.setRevsnTs(now);
        acctRolePoa.setRevsnPgmNa(appName);
        acctRolePoa.setRevsnUidCd(changeByUserId);
        AcctRolePoa savedAcctRolePoa = acctRolePoaRepository.save(acctRolePoa);
        Map<String, Object> responseData = new LinkedHashMap<>();
        responseData.put("acctId", savedAcctRolePoa.getAcctId());
        responseData.put("ownConId", savedAcctRolePoa.getOwnConId());
        responseData.put("poaConId", savedAcctRolePoa.getPoaConId());
        responseData.put("roleCd", savedAcctRolePoa.getRoleCd());
        responseData.put("poaTyCd", savedAcctRolePoa.getPoaTyCd());
        responseData.put("speclInstrInd", savedAcctRolePoa.getSpeclInstrInd());
        responseData.put("springingPoaTrgrEvtCd", savedAcctRolePoa.getSpringingPoaTrgrEvtCd());
        responseData.put("springingPoaTrgrOthEvtTxt", savedAcctRolePoa.getSpringingPoaTrgrOthEvtTxt());
        responseData.put("creTs", savedAcctRolePoa.getCreTs());
        responseData.put("crePgmNa", savedAcctRolePoa.getCrePgmNa());
        responseData.put("creUidCd", savedAcctRolePoa.getCreUidCd());
        responseData.put("revsnTs", savedAcctRolePoa.getRevsnTs());
        responseData.put("revsnPgmNa", savedAcctRolePoa.getRevsnPgmNa());
        responseData.put("revsnUidCd", savedAcctRolePoa.getRevsnUidCd());
        responseData.put("reviewOutcome", reviewOutcome);
        responseData.put("nextReviewDueDate", nextReviewDueDate);
        responseData.put("rejectionReasonCode", rejectionReasonCode);
        responseData.put("escalatedToUserId", escalatedToUserId);
        log.info("Recorded POA review outcome {} for account {}, owner {}, role contact {}, role code {}", reviewOutcome, acctId, ownConId, roleConId, roleCode);
        return ResponseEntity.ok(SuccessResponse.of(responseData));
        } catch (Exception ex) {
        log.error("Unexpected error while reviewing ACCT_ROLE_POA for account {}, owner {}, role contact {}, role code {}", acctId, ownConId, roleConId, roleCode, ex);
        return ResponseEntity.status(500).body(ErrorResponse.builder().code("INTERNAL_SERVER_ERROR").message("Unexpected error occurred while reviewing ACCT_ROLE_POA").build());
        }
    }

}
