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
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Map;
import java.util.List;
import java.time.LocalDate;
import java.time.Instant;
import com.dw.agentapp.web.rest.errors.ErrorResponse;
import com.dw.agentapp.web.rest.errors.ErrorDetail;
import com.dw.agentapp.web.rest.SuccessResponse;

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
     * {@code PATCH /accounts/{accountIdentifier}/roles/{roleContactIdentifier}/role-code/{roleCode}/notes}
     *
     * Business logic prompt:
     *   Validation Rules: validate the entire request. Return 400 Bad Request if any of these fail: Every operation in the JSON Patch body must be "replace" — reject anything else. Every path in the body must be one of the 3 allowed fields — reject unknown paths. Values must match the type and range rules for their field (numbers must be numeric and in range, dates must be valid format or null) Core Business Logic check: does the patch body contain roleContactIdentifier or ownerContactIdentifier? If NO — just return success immediately If YES — execute the INSERT-new-plus-DELETE-old flow on all 3 tables For each of the 3 Oracle tables, do the following steps in order: Step A: Retrieve existing entries Query the table for rows that match the accountIdentifier (from URL path), the OLD roleContactIdentifier (from URL path), and the roleCode (from URL path). Step B: If no entries exist Log a warning and move on to the next table. This is non-blocking — do not throw an error, do not stop the flow. Step C: Build new entries (if entries were found) For each existing row found, create a new row that copies ALL the data fields from the old row, but with these changes: Replace the old roleContactIdentifier with the NEW one from the patch body (if provided), otherwise keep the old value. Replace the old ownerContactIdentifier with the NEW one from the patch body (if provided). If not provided, keep the existing ownerContactId from the old row. Set all 6 audit fields fresh: creation timestamp = now, creation program = appName from header, creation user = changeByUserId from header, revision timestamp = now, revision program = appName, revision user = changeByUserId. Step D: Save new entries then delete old entries** First save (insert) all the new rows, then delete all the old rows. This order matters — save first, delete second. Step E: Deduplication** Since POA_CON_ID (or ROLE_CON_ID) is part of the primary key and we are changing it, if multiple old rows map to the same new primary key combination, only keep one new entry per unique primary key. Use some kind of map/set keyed by the full composite primary key to avoid duplicate key violations on insert. Table-Specific Notes Table 1: ACCT_ROLE_POA** Primary key: (ACCT_ID, OWN_CON_ID, POA_CON_ID, ROLE_CD) POA_CON_ID represents the roleContactIdentifier OWN_CON_ID represents the ownerContactIdentifier When building the new row, copy over: POA_TY_CD, SPECL_INSTR_IND, SPRINGING_POA_TRGR_EVT_CD, SPRINGING_POA_TRGR_OTH_EVT_TXT from the old row Table 2: ACCT_ROLE_FEATR_CHG_HIST** Primary key: (ACCT_ID, ROLE_CON_ID, ACCT_ROLE_CD, CHG_SER_NO) ROLE_CON_ID represents the roleContactIdentifier OWN_CON_ID is a regular (non-PK) column that represents ownerContactIdentifier When building the new row, copy over: CHG_SER_NO, ACCT_ROLE_FEATR_CHGRSN_CD, ACCT_FEATR_CHG_DOC_DA from the old row, and set OWN_CON_ID to the new ownerContactId if provided, else keep old value Table 3: POA_SPECL_INSTR** Primary key: (ACCT_ID, OWN_CON_ID, POA_CON_ID, ROLE_CD, SPECL_INSTR_SER_NO) POA_CON_ID represents the roleContactIdentifier OWN_CON_ID represents the ownerContactIdentifier When building the new row, copy over: SPECL_INSTR_SER_NO, SPECL_INSTR_TXT from the old row After All 3 Tables Are Processed Keep a running total of how many old rows were updated (found and replaced) across all 3 tables. If the total is 0 (meaning no entries existed in any of the 3 tables), log a warning. This is still considered a success — do not throw an error. If validation fails, return HTTP 400 with a meaningful error message explaining what failed. If an unexpected error occurs during the Oracle operations, return HTTP 500
     */
    public ResponseEntity<?> patchAccountsRolesRoleCodeNotes(String accountIdentifier, String roleContactIdentifier, String roleCode, List<PatchAccountsRolesRoleCodeNotesRequest> requests) {
        Long acctId;
        Long oldRoleContactId;
        try {
        acctId = Long.valueOf(accountIdentifier);
        oldRoleContactId = Long.valueOf(roleContactIdentifier);
        } catch (NumberFormatException ex) {
        log.error("Invalid numeric path parameter for accountIdentifier {} or roleContactIdentifier {}", accountIdentifier, roleContactIdentifier);
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("VALIDATION_ERROR").message("accountIdentifier and roleContactIdentifier must be numeric").build());
        }

        Long newRoleContactId = null;
        Long newOwnerContactId = null;
        for (PatchAccountsRolesRoleCodeNotesRequest request : requests) {
        if (!"replace".equals(request.op())) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("VALIDATION_ERROR").message("Every operation must be replace").build());
        }
        if ("/roleContactIdentifier".equals(request.path())) {
        if (!(request.value() instanceof Integer roleContactValue)) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("VALIDATION_ERROR").message("roleContactIdentifier value must be numeric").build());
        }
        long candidateValue = roleContactValue.longValue();
        if (candidateValue < 0L || candidateValue > 99999999999L) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("VALIDATION_ERROR").message("roleContactIdentifier value must be between 0 and 99999999999").build());
        }
        newRoleContactId = candidateValue;
        } else if ("/ownerContactIdentifier".equals(request.path())) {
        if (!(request.value() instanceof Integer ownerContactValue)) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("VALIDATION_ERROR").message("ownerContactIdentifier value must be numeric").build());
        }
        long candidateValue = ownerContactValue.longValue();
        if (candidateValue < 0L || candidateValue > 99999999999L) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("VALIDATION_ERROR").message("ownerContactIdentifier value must be between 0 and 99999999999").build());
        }
        newOwnerContactId = candidateValue;
        } else if ("/logicalDeleteDate".equals(request.path())) {
        if (request.value() != null && !(request.value() instanceof LocalDate)) {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("VALIDATION_ERROR").message("logicalDeleteDate value must be a valid date or null").build());
        }
        } else {
        return ResponseEntity.status(400).body(ErrorResponse.builder().code("VALIDATION_ERROR").message("Unsupported patch path: " + request.path()).build());
        }
        }

        if (newRoleContactId == null && newOwnerContactId == null) {
        log.info("No roleContactIdentifier or ownerContactIdentifier changes requested for account {}, role contact {}, role code {}", acctId, oldRoleContactId, roleCode);
        return ResponseEntity.ok(SuccessResponse.of(null));
        }

        try {
        long updatedRowCount = 0L;

        java.util.List<AcctRolePoa> existingAcctRolePoas = acctRolePoaRepository.findAll().stream()
        .filter(row -> java.util.Objects.equals(row.getAcctId(), acctId)
        && java.util.Objects.equals(row.getPoaConId(), oldRoleContactId)
        && java.util.Objects.equals(row.getRoleCd(), roleCode))
        .toList();
        if (existingAcctRolePoas.isEmpty()) {
        log.warn("No ACCT_ROLE_POA rows found for account {}, role contact {}, role code {}", acctId, oldRoleContactId, roleCode);
        } else {
        java.time.Instant now = java.time.Instant.now();
        java.util.Map<String, AcctRolePoa> deduplicatedNewAcctRolePoas = new java.util.LinkedHashMap<>();
        for (AcctRolePoa existingAcctRolePoa : existingAcctRolePoas) {
        Long targetOwnConId = newOwnerContactId != null ? newOwnerContactId : existingAcctRolePoa.getOwnConId();
        Long targetPoaConId = newRoleContactId != null ? newRoleContactId : existingAcctRolePoa.getPoaConId();
        AcctRolePoa newAcctRolePoa = new AcctRolePoa();
        newAcctRolePoa.setId(new AcctRolePoaId(acctId, targetOwnConId, targetPoaConId, roleCode));
        newAcctRolePoa.setAcctId(acctId);
        newAcctRolePoa.setOwnConId(targetOwnConId);
        newAcctRolePoa.setPoaConId(targetPoaConId);
        newAcctRolePoa.setRoleCd(roleCode);
        newAcctRolePoa.setPoaTyCd(existingAcctRolePoa.getPoaTyCd());
        newAcctRolePoa.setSpeclInstrInd(existingAcctRolePoa.getSpeclInstrInd());
        newAcctRolePoa.setSpringingPoaTrgrEvtCd(existingAcctRolePoa.getSpringingPoaTrgrEvtCd());
        newAcctRolePoa.setSpringingPoaTrgrOthEvtTxt(existingAcctRolePoa.getSpringingPoaTrgrOthEvtTxt());
        try {
        newAcctRolePoa.getClass().getMethod("setCreTs", java.time.Instant.class).invoke(newAcctRolePoa, now);
        newAcctRolePoa.getClass().getMethod("setCrePgNm", String.class).invoke(newAcctRolePoa, "appName");
        newAcctRolePoa.getClass().getMethod("setCreUsrId", String.class).invoke(newAcctRolePoa, "changeByUserId");
        newAcctRolePoa.getClass().getMethod("setRevTs", java.time.Instant.class).invoke(newAcctRolePoa, now);
        newAcctRolePoa.getClass().getMethod("setRevPgNm", String.class).invoke(newAcctRolePoa, "appName");
        newAcctRolePoa.getClass().getMethod("setRevUsrId", String.class).invoke(newAcctRolePoa, "changeByUserId");
        } catch (ReflectiveOperationException ignored) {
        }
        String deduplicationKey = acctId + "|" + targetOwnConId + "|" + targetPoaConId + "|" + roleCode;
        deduplicatedNewAcctRolePoas.put(deduplicationKey, newAcctRolePoa);
        }
        acctRolePoaRepository.saveAll(new java.util.ArrayList<>(deduplicatedNewAcctRolePoas.values()));
        acctRolePoaRepository.deleteAll(existingAcctRolePoas);
        updatedRowCount += existingAcctRolePoas.size();
        log.info("Replaced {} ACCT_ROLE_POA rows for account {}, role contact {}, role code {}", existingAcctRolePoas.size(), acctId, oldRoleContactId, roleCode);
        }

        java.util.List<AcctRoleFeatrChgHist> existingAcctRoleFeatrChgHists = acctRoleFeatrChgHistRepository.findAll().stream()
        .filter(row -> java.util.Objects.equals(row.getAcctId(), acctId)
        && java.util.Objects.equals(row.getRoleConId(), oldRoleContactId)
        && java.util.Objects.equals(row.getAcctRoleCd(), roleCode))
        .toList();
        if (existingAcctRoleFeatrChgHists.isEmpty()) {
        log.warn("No ACCT_ROLE_FEATR_CHG_HIST rows found for account {}, role contact {}, role code {}", acctId, oldRoleContactId, roleCode);
        } else {
        java.time.Instant now = java.time.Instant.now();
        java.util.Map<String, AcctRoleFeatrChgHist> deduplicatedNewAcctRoleFeatrChgHists = new java.util.LinkedHashMap<>();
        for (AcctRoleFeatrChgHist existingAcctRoleFeatrChgHist : existingAcctRoleFeatrChgHists) {
        Long targetRoleConId = newRoleContactId != null ? newRoleContactId : existingAcctRoleFeatrChgHist.getRoleConId();
        Long targetOwnConId = newOwnerContactId != null ? newOwnerContactId : existingAcctRoleFeatrChgHist.getOwnConId();
        AcctRoleFeatrChgHist newAcctRoleFeatrChgHist = new AcctRoleFeatrChgHist();
        newAcctRoleFeatrChgHist.setId(new AcctRoleFeatrChgHistId(acctId, targetRoleConId, roleCode, existingAcctRoleFeatrChgHist.getChgSerNo()));
        newAcctRoleFeatrChgHist.setAcctId(acctId);
        newAcctRoleFeatrChgHist.setRoleConId(targetRoleConId);
        newAcctRoleFeatrChgHist.setAcctRoleCd(roleCode);
        newAcctRoleFeatrChgHist.setChgSerNo(existingAcctRoleFeatrChgHist.getChgSerNo());
        newAcctRoleFeatrChgHist.setOwnConId(targetOwnConId);
        newAcctRoleFeatrChgHist.setAcctRoleFeatrChgrsnCd(existingAcctRoleFeatrChgHist.getAcctRoleFeatrChgrsnCd());
        newAcctRoleFeatrChgHist.setAcctFeatrChgDocDa(existingAcctRoleFeatrChgHist.getAcctFeatrChgDocDa());
        try {
        newAcctRoleFeatrChgHist.getClass().getMethod("setCreTs", java.time.Instant.class).invoke(newAcctRoleFeatrChgHist, now);
        newAcctRoleFeatrChgHist.getClass().getMethod("setCrePgNm", String.class).invoke(newAcctRoleFeatrChgHist, "appName");
        newAcctRoleFeatrChgHist.getClass().getMethod("setCreUsrId", String.class).invoke(newAcctRoleFeatrChgHist, "changeByUserId");
        newAcctRoleFeatrChgHist.getClass().getMethod("setRevTs", java.time.Instant.class).invoke(newAcctRoleFeatrChgHist, now);
        newAcctRoleFeatrChgHist.getClass().getMethod("setRevPgNm", String.class).invoke(newAcctRoleFeatrChgHist, "appName");
        newAcctRoleFeatrChgHist.getClass().getMethod("setRevUsrId", String.class).invoke(newAcctRoleFeatrChgHist, "changeByUserId");
        } catch (ReflectiveOperationException ignored) {
        }
        String deduplicationKey = acctId + "|" + targetRoleConId + "|" + roleCode + "|" + existingAcctRoleFeatrChgHist.getChgSerNo();
        deduplicatedNewAcctRoleFeatrChgHists.put(deduplicationKey, newAcctRoleFeatrChgHist);
        }
        acctRoleFeatrChgHistRepository.saveAll(new java.util.ArrayList<>(deduplicatedNewAcctRoleFeatrChgHists.values()));
        acctRoleFeatrChgHistRepository.deleteAll(existingAcctRoleFeatrChgHists);
        updatedRowCount += existingAcctRoleFeatrChgHists.size();
        log.info("Replaced {} ACCT_ROLE_FEATR_CHG_HIST rows for account {}, role contact {}, role code {}", existingAcctRoleFeatrChgHists.size(), acctId, oldRoleContactId, roleCode);
        }

        java.util.List<PoaSpeclInstr> existingPoaSpeclInstrs = poaSpeclInstrRepository.findAll().stream()
        .filter(row -> java.util.Objects.equals(row.getAcctId(), acctId)
        && java.util.Objects.equals(row.getPoaConId(), oldRoleContactId)
        && java.util.Objects.equals(row.getRoleCd(), roleCode))
        .toList();
        if (existingPoaSpeclInstrs.isEmpty()) {
        log.warn("No POA_SPECL_INSTR rows found for account {}, role contact {}, role code {}", acctId, oldRoleContactId, roleCode);
        } else {
        java.time.Instant now = java.time.Instant.now();
        java.util.Map<String, PoaSpeclInstr> deduplicatedNewPoaSpeclInstrs = new java.util.LinkedHashMap<>();
        for (PoaSpeclInstr existingPoaSpeclInstr : existingPoaSpeclInstrs) {
        Long targetOwnConId = newOwnerContactId != null ? newOwnerContactId : existingPoaSpeclInstr.getOwnConId();
        Long targetPoaConId = newRoleContactId != null ? newRoleContactId : existingPoaSpeclInstr.getPoaConId();
        PoaSpeclInstr newPoaSpeclInstr = new PoaSpeclInstr();
        newPoaSpeclInstr.setId(new PoaSpeclInstrId(acctId, targetOwnConId, targetPoaConId, roleCode, existingPoaSpeclInstr.getSpeclInstrSerNo()));
        newPoaSpeclInstr.setAcctId(acctId);
        newPoaSpeclInstr.setOwnConId(targetOwnConId);
        newPoaSpeclInstr.setPoaConId(targetPoaConId);
        newPoaSpeclInstr.setRoleCd(roleCode);
        newPoaSpeclInstr.setSpeclInstrSerNo(existingPoaSpeclInstr.getSpeclInstrSerNo());
        newPoaSpeclInstr.setSpeclInstrTxt(existingPoaSpeclInstr.getSpeclInstrTxt());
        try {
        newPoaSpeclInstr.getClass().getMethod("setCreTs", java.time.Instant.class).invoke(newPoaSpeclInstr, now);
        newPoaSpeclInstr.getClass().getMethod("setCrePgNm", String.class).invoke(newPoaSpeclInstr, "appName");
        newPoaSpeclInstr.getClass().getMethod("setCreUsrId", String.class).invoke(newPoaSpeclInstr, "changeByUserId");
        newPoaSpeclInstr.getClass().getMethod("setRevTs", java.time.Instant.class).invoke(newPoaSpeclInstr, now);
        newPoaSpeclInstr.getClass().getMethod("setRevPgNm", String.class).invoke(newPoaSpeclInstr, "appName");
        newPoaSpeclInstr.getClass().getMethod("setRevUsrId", String.class).invoke(newPoaSpeclInstr, "changeByUserId");
        } catch (ReflectiveOperationException ignored) {
        }
        String deduplicationKey = acctId + "|" + targetOwnConId + "|" + targetPoaConId + "|" + roleCode + "|" + existingPoaSpeclInstr.getSpeclInstrSerNo();
        deduplicatedNewPoaSpeclInstrs.put(deduplicationKey, newPoaSpeclInstr);
        }
        poaSpeclInstrRepository.saveAll(new java.util.ArrayList<>(deduplicatedNewPoaSpeclInstrs.values()));
        poaSpeclInstrRepository.deleteAll(existingPoaSpeclInstrs);
        updatedRowCount += existingPoaSpeclInstrs.size();
        log.info("Replaced {} POA_SPECL_INSTR rows for account {}, role contact {}, role code {}", existingPoaSpeclInstrs.size(), acctId, oldRoleContactId, roleCode);
        }

        if (updatedRowCount == 0L) {
        log.warn("No rows found to replace across all tables for account {}, role contact {}, role code {}", acctId, oldRoleContactId, roleCode);
        } else {
        log.info("Replaced {} total rows across all tables for account {}, role contact {}, role code {}", updatedRowCount, acctId, oldRoleContactId, roleCode);
        }
        return ResponseEntity.ok(SuccessResponse.of(null));
        } catch (Exception ex) {
        log.error("Unexpected error while patching notes for account {}, role contact {}, role code {}", acctId, oldRoleContactId, roleCode, ex);
        return ResponseEntity.status(500).body(ErrorResponse.builder().code("INTERNAL_SERVER_ERROR").message("Unexpected error occurred while processing the patch request").build());
        }
    }

}
