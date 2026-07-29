package com.dw.agentapp.service;

import com.dw.agentapp.repository.AcctRoleFeatrChgHistRepository;
import com.dw.agentapp.repository.AcctRolePoaRepository;
import com.dw.agentapp.repository.PoaSpeclInstrRepository;
import com.dw.agentapp.model.PatchAccountsRolesRoleCodeNotesRequest;
import com.dw.agentapp.domain.AcctRoleFeatrChgHist;
import com.dw.agentapp.domain.AcctRoleFeatrChgHistId;
import com.dw.agentapp.domain.AcctRolePoa;
import com.dw.agentapp.domain.AcctRolePoaId;
import com.dw.agentapp.domain.PoaSpeclInstr;
import com.dw.agentapp.domain.PoaSpeclInstrId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.stream.Collectors;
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
import com.dw.agentapp.errors.ErrorResponse;
import com.dw.agentapp.errors.ErrorDetail;
import com.dw.agentapp.model.SuccessResponse;

/**
 * Custom service wrapper for endpoints operating on: AcctRoleFeatrChgHist, AcctRolePoa, PoaSpeclInstr.
 * Each method below corresponds to one additional_attribute.endpoints entry that shares
 * this entity set. Business logic is generated from businessLogicPrompt via
 * CODE_CHANGES_MODEL_API_KEY when configured; otherwise it's a TODO stub.
 */
@Service
@Transactional
public class CapstoneTest12ServiceWrapper {

    private final Logger log = LoggerFactory.getLogger(CapstoneTest12ServiceWrapper.class);

    private final AcctRoleFeatrChgHistRepository acctRoleFeatrChgHistRepository;
    private final AcctRolePoaRepository acctRolePoaRepository;
    private final PoaSpeclInstrRepository poaSpeclInstrRepository;

    public CapstoneTest12ServiceWrapper(AcctRoleFeatrChgHistRepository acctRoleFeatrChgHistRepository, AcctRolePoaRepository acctRolePoaRepository, PoaSpeclInstrRepository poaSpeclInstrRepository) {
        this.acctRoleFeatrChgHistRepository = acctRoleFeatrChgHistRepository;
        this.acctRolePoaRepository = acctRolePoaRepository;
        this.poaSpeclInstrRepository = poaSpeclInstrRepository;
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
     * {@code PATCH /accounts/{accountIdentifier}/roles/{roleContactIdentifier}/role-code/{roleCode}/notes}
     *
     * Business logic prompt:
     *   Validation Rules: validate the entire request. Return 400 Bad Request if any of these fail: Every operation in the JSON Patch body must be "replace" — reject anything else. Every path in the body must be one of the 3 allowed fields — reject unknown paths. Values must match the type and range rules for their field (numbers must be numeric and in range, dates must be valid format or null) Core Business Logic check: does the patch body contain roleContactIdentifier or ownerContactIdentifier? If NO — just return success immediately If YES — execute the INSERT-new-plus-DELETE-old flow on all 3 tables For each of the 3 tables, do the following steps in order: Step A: Retrieve existing entries Query the table for rows that match the accountIdentifier (from URL path), the OLD roleContactIdentifier (from URL path), and the roleCode (from URL path). Step B: If no entries exist Log a warning and move on to the next table. This is non-blocking — do not throw an error, do not stop the flow. Step C: Build new entries (if entries were found) For each existing row found, create a new row that copies ALL the data fields from the old row, but with these changes: Replace the old roleContactIdentifier with the NEW one from the patch body (if provided), otherwise keep the old value. Replace the old ownerContactIdentifier with the NEW one from the patch body (if provided). If not provided, keep the existing ownerContactId from the old row. Set all 6 audit fields fresh: creation timestamp = now, creation program = appName from header, creation user = changeByUserId from header, revision timestamp = now, revision program = appName, revision user = changeByUserId. Step D: Save new entries then delete old entries** First save (insert) all the new rows, then delete all the old rows. This order matters — save first, delete second. Step E: Deduplication** Since POA_CON_ID (or ROLE_CON_ID) is part of the primary key and we are changing it, if multiple old rows map to the same new primary key combination, only keep one new entry per unique primary key. Use some kind of map/set keyed by the full composite primary key to avoid duplicate key violations on insert. Table-Specific Notes Table 1: ACCT_ROLE_POA** Primary key: (ACCT_ID, OWN_CON_ID, POA_CON_ID, ROLE_CD) POA_CON_ID represents the roleContactIdentifier OWN_CON_ID represents the ownerContactIdentifier When building the new row, copy over: POA_TY_CD, SPECL_INSTR_IND, SPRINGING_POA_TRGR_EVT_CD, SPRINGING_POA_TRGR_OTH_EVT_TXT from the old row Table 2: ACCT_ROLE_FEATR_CHG_HIST** Primary key: (ACCT_ID, ROLE_CON_ID, ACCT_ROLE_CD, CHG_SER_NO) ROLE_CON_ID represents the roleContactIdentifier OWN_CON_ID is a regular (non-PK) column that represents ownerContactIdentifier When building the new row, copy over: CHG_SER_NO, ACCT_ROLE_FEATR_CHGRSN_CD, ACCT_FEATR_CHG_DOC_DA from the old row, and set OWN_CON_ID to the new ownerContactId if provided, else keep old value Table 3: POA_SPECL_INSTR** Primary key: (ACCT_ID, OWN_CON_ID, POA_CON_ID, ROLE_CD, SPECL_INSTR_SER_NO) POA_CON_ID represents the roleContactIdentifier OWN_CON_ID represents the ownerContactIdentifier When building the new row, copy over: SPECL_INSTR_SER_NO, SPECL_INSTR_TXT from the old row After All 3 Tables Are Processed Keep a running total of how many old rows were updated (found and replaced) across all 3 tables. If the total is 0 (meaning no entries existed in any of the 3 tables), log a warning. This is still considered a success — do not throw an error. If validation fails, return HTTP 400 with a meaningful error message explaining what failed. If an unexpected error occurs during the operations, return HTTP 500
     */
    public ResponseEntity<?> patchAccountsRolesRoleCodeNotes(String accountIdentifier, String roleContactIdentifier, String roleCode, List<PatchAccountsRolesRoleCodeNotesRequest> requests) {
        Long acctId = parseLongOrNull(accountIdentifier);
        Long oldRoleContactId = parseLongOrNull(roleContactIdentifier);
        if (acctId == null) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("INVALID_ACCOUNT_IDENTIFIER").message("accountIdentifier must be a valid whole number").build());
        }
        if (oldRoleContactId == null) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("INVALID_ROLE_CONTACT_IDENTIFIER").message("roleContactIdentifier must be a valid whole number").build());
        }
        if (roleCode == null || roleCode.isBlank()) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("INVALID_ROLE_CODE").message("roleCode must be provided").build());
        }
        if (requests == null) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("INVALID_REQUEST").message("requests must be provided").build());
        }

        Long newRoleContactId = null;
        Long newOwnerContactId = null;
        boolean containsRoleOrOwnerPatch = false;

        for (PatchAccountsRolesRoleCodeNotesRequest request : requests) {
        if (request == null) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("INVALID_PATCH_REQUEST").message("Patch request entry must not be null").build());
        }
        if (!"replace".equals(request.op())) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("INVALID_PATCH_OPERATION").message("Every patch operation must be replace").build());
        }
        if ("/roleContactIdentifier".equals(request.path())) {
        containsRoleOrOwnerPatch = true;
        Object value = request.value();
        if (!(value instanceof Number)) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("INVALID_ROLE_CONTACT_IDENTIFIER_VALUE").message("/roleContactIdentifier value must be numeric").build());
        }
        Long parsedValue = ((Number) value).longValue();
        if (parsedValue < 0L || parsedValue > 99999999999L) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("INVALID_ROLE_CONTACT_IDENTIFIER_VALUE").message("/roleContactIdentifier value must be between 0 and 99999999999").build());
        }
        newRoleContactId = parsedValue;
        } else if ("/ownerContactIdentifier".equals(request.path())) {
        containsRoleOrOwnerPatch = true;
        Object value = request.value();
        if (!(value instanceof Number)) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("INVALID_OWNER_CONTACT_IDENTIFIER_VALUE").message("/ownerContactIdentifier value must be numeric").build());
        }
        Long parsedValue = ((Number) value).longValue();
        if (parsedValue < 0L || parsedValue > 99999999999L) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("INVALID_OWNER_CONTACT_IDENTIFIER_VALUE").message("/ownerContactIdentifier value must be between 0 and 99999999999").build());
        }
        newOwnerContactId = parsedValue;
        } else if ("/logicalDeleteDate".equals(request.path())) {
        Object value = request.value();
        if (value != null && !(value instanceof LocalDate)) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("INVALID_LOGICAL_DELETE_DATE_VALUE").message("/logicalDeleteDate value must be a valid date or null").build());
        }
        } else {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("INVALID_PATCH_PATH").message("Unsupported patch path: " + request.path()).build());
        }
        }

        if (!containsRoleOrOwnerPatch) {
        log.info("No roleContactIdentifier or ownerContactIdentifier patch provided for account {} role {}", acctId, roleCode);
        return ResponseEntity.ok(SuccessResponse.of(null));
        }

        try {
        String changeByUserId = resolveHeader("changeByUserId");
        String appName = resolveHeader("appName");
        Instant now = Instant.now();
        long totalUpdatedRows = 0L;

        List<AcctRolePoa> existingAcctRolePoas = acctRolePoaRepository.findAll().stream()
        .filter(row -> row.getId() != null
        && acctId.equals(row.getId().getAcctId())
        && oldRoleContactId.equals(row.getId().getPoaConId())
        && roleCode.equals(row.getId().getRoleCd()))
        .collect(Collectors.toList());
        List<AcctRolePoa> acctRolePoasToDelete = Collections.emptyList();
        if (existingAcctRolePoas.isEmpty()) {
        log.warn("No ACCT_ROLE_POA rows found for account {} roleContactIdentifier {} roleCode {}", acctId, oldRoleContactId, roleCode);
        } else {
        Map<String, AcctRolePoa> dedupedAcctRolePoas = new LinkedHashMap<>();
        for (AcctRolePoa existingRow : existingAcctRolePoas) {
        Long targetOwnerContactId = newOwnerContactId != null ? newOwnerContactId : existingRow.getOwnConId();
        Long targetRoleContactId = newRoleContactId != null ? newRoleContactId : existingRow.getPoaConId();
        AcctRolePoa newRow = new AcctRolePoa();
        newRow.setId(new AcctRolePoaId(acctId, targetOwnerContactId, targetRoleContactId, roleCode));
        newRow.setAcctId(acctId);
        newRow.setOwnConId(targetOwnerContactId);
        newRow.setPoaConId(targetRoleContactId);
        newRow.setRoleCd(roleCode);
        newRow.setPoaTyCd(existingRow.getPoaTyCd());
        newRow.setSpeclInstrInd(existingRow.getSpeclInstrInd());
        newRow.setSpringingPoaTrgrEvtCd(existingRow.getSpringingPoaTrgrEvtCd());
        newRow.setSpringingPoaTrgrOthEvtTxt(existingRow.getSpringingPoaTrgrOthEvtTxt());
        newRow.setCreTs(now);
        newRow.setCrePgmNa(appName);
        newRow.setCreUidCd(changeByUserId);
        newRow.setRevsnTs(now);
        newRow.setRevsnPgmNa(appName);
        newRow.setRevsnUidCd(changeByUserId);
        String dedupeKey = acctId + "|" + targetOwnerContactId + "|" + targetRoleContactId + "|" + roleCode;
        dedupedAcctRolePoas.put(dedupeKey, newRow);
        }
        acctRolePoaRepository.saveAll(new ArrayList<>(dedupedAcctRolePoas.values()));
        acctRolePoasToDelete = existingAcctRolePoas;
        totalUpdatedRows += existingAcctRolePoas.size();
        log.info("Inserted {} ACCT_ROLE_POA rows for account {} roleCode {}", dedupedAcctRolePoas.size(), acctId, roleCode);
        }

        List<AcctRoleFeatrChgHist> existingAcctRoleFeatrChgHists = acctRoleFeatrChgHistRepository.findAll().stream()
        .filter(row -> row.getId() != null
        && acctId.equals(row.getId().getAcctId())
        && oldRoleContactId.equals(row.getId().getRoleConId())
        && roleCode.equals(row.getId().getAcctRoleCd()))
        .collect(Collectors.toList());
        List<AcctRoleFeatrChgHist> acctRoleFeatrChgHistsToDelete = Collections.emptyList();
        if (existingAcctRoleFeatrChgHists.isEmpty()) {
        log.warn("No ACCT_ROLE_FEATR_CHG_HIST rows found for account {} roleContactIdentifier {} roleCode {}", acctId, oldRoleContactId, roleCode);
        } else {
        Map<String, AcctRoleFeatrChgHist> dedupedAcctRoleFeatrChgHists = new LinkedHashMap<>();
        for (AcctRoleFeatrChgHist existingRow : existingAcctRoleFeatrChgHists) {
        Long targetRoleContactId = newRoleContactId != null ? newRoleContactId : existingRow.getRoleConId();
        Long targetOwnerContactId = newOwnerContactId != null ? newOwnerContactId : existingRow.getOwnConId();
        AcctRoleFeatrChgHist newRow = new AcctRoleFeatrChgHist();
        newRow.setId(new AcctRoleFeatrChgHistId(acctId, targetRoleContactId, roleCode, existingRow.getChgSerNo()));
        newRow.setAcctId(acctId);
        newRow.setRoleConId(targetRoleContactId);
        newRow.setAcctRoleCd(roleCode);
        newRow.setChgSerNo(existingRow.getChgSerNo());
        newRow.setAcctRoleFeatrChgrsnCd(existingRow.getAcctRoleFeatrChgrsnCd());
        newRow.setAcctFeatrChgDocDa(existingRow.getAcctFeatrChgDocDa());
        newRow.setOwnConId(targetOwnerContactId);
        newRow.setCreTs(now);
        newRow.setCrePgmNa(appName);
        newRow.setCreUidCd(changeByUserId);
        newRow.setRevsnTs(now);
        newRow.setRevsnPgmNa(appName);
        newRow.setRevsnUidCd(changeByUserId);
        String dedupeKey = acctId + "|" + targetRoleContactId + "|" + roleCode + "|" + existingRow.getChgSerNo();
        dedupedAcctRoleFeatrChgHists.put(dedupeKey, newRow);
        }
        acctRoleFeatrChgHistRepository.saveAll(new ArrayList<>(dedupedAcctRoleFeatrChgHists.values()));
        acctRoleFeatrChgHistsToDelete = existingAcctRoleFeatrChgHists;
        totalUpdatedRows += existingAcctRoleFeatrChgHists.size();
        log.info("Inserted {} ACCT_ROLE_FEATR_CHG_HIST rows for account {} roleCode {}", dedupedAcctRoleFeatrChgHists.size(), acctId, roleCode);
        }

        List<PoaSpeclInstr> existingPoaSpeclInstrs = poaSpeclInstrRepository.findAll().stream()
        .filter(row -> row.getId() != null
        && acctId.equals(row.getId().getAcctId())
        && oldRoleContactId.equals(row.getId().getPoaConId())
        && roleCode.equals(row.getId().getRoleCd()))
        .collect(Collectors.toList());
        List<PoaSpeclInstr> poaSpeclInstrsToDelete = Collections.emptyList();
        if (existingPoaSpeclInstrs.isEmpty()) {
        log.warn("No POA_SPECL_INSTR rows found for account {} roleContactIdentifier {} roleCode {}", acctId, oldRoleContactId, roleCode);
        } else {
        Map<String, PoaSpeclInstr> dedupedPoaSpeclInstrs = new LinkedHashMap<>();
        for (PoaSpeclInstr existingRow : existingPoaSpeclInstrs) {
        Long targetOwnerContactId = newOwnerContactId != null ? newOwnerContactId : existingRow.getOwnConId();
        Long targetRoleContactId = newRoleContactId != null ? newRoleContactId : existingRow.getPoaConId();
        PoaSpeclInstr newRow = new PoaSpeclInstr();
        newRow.setId(new PoaSpeclInstrId(acctId, targetOwnerContactId, targetRoleContactId, roleCode, existingRow.getSpeclInstrSerNo()));
        newRow.setAcctId(acctId);
        newRow.setOwnConId(targetOwnerContactId);
        newRow.setPoaConId(targetRoleContactId);
        newRow.setRoleCd(roleCode);
        newRow.setSpeclInstrSerNo(existingRow.getSpeclInstrSerNo());
        newRow.setSpeclInstrTxt(existingRow.getSpeclInstrTxt());
        newRow.setCreTs(now);
        newRow.setCrePgmNa(appName);
        newRow.setCreUidCd(changeByUserId);
        newRow.setRevsnTs(now);
        newRow.setRevsnPgmNa(appName);
        newRow.setRevsnUidCd(changeByUserId);
        String dedupeKey = acctId + "|" + targetOwnerContactId + "|" + targetRoleContactId + "|" + roleCode + "|" + existingRow.getSpeclInstrSerNo();
        dedupedPoaSpeclInstrs.put(dedupeKey, newRow);
        }
        poaSpeclInstrRepository.saveAll(new ArrayList<>(dedupedPoaSpeclInstrs.values()));
        poaSpeclInstrsToDelete = existingPoaSpeclInstrs;
        totalUpdatedRows += existingPoaSpeclInstrs.size();
        log.info("Inserted {} POA_SPECL_INSTR rows for account {} roleCode {}", dedupedPoaSpeclInstrs.size(), acctId, roleCode);
        }

        poaSpeclInstrRepository.deleteAll(poaSpeclInstrsToDelete);
        poaSpeclInstrRepository.flush();
        acctRoleFeatrChgHistRepository.deleteAll(acctRoleFeatrChgHistsToDelete);
        acctRoleFeatrChgHistRepository.flush();
        acctRolePoaRepository.deleteAll(acctRolePoasToDelete);
        acctRolePoaRepository.flush();

        if (totalUpdatedRows == 0L) {
        log.warn("No rows found to replace across all tables for account {} roleContactIdentifier {} roleCode {}", acctId, oldRoleContactId, roleCode);
        } else {
        log.info("Replaced {} total rows across all tables for account {} roleCode {}", totalUpdatedRows, acctId, roleCode);
        }

        return ResponseEntity.ok(SuccessResponse.of(null));
        } catch (Exception ex) {
        log.error("Unexpected error patching notes for account {} roleContactIdentifier {} roleCode {}", acctId, oldRoleContactId, roleCode, ex);
        return ResponseEntity.status(500).body(ErrorResponse.builder().code("INTERNAL_SERVER_ERROR").message("An unexpected error occurred while processing the request").build());
        }
    }

}
