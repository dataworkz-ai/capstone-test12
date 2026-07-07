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
import java.util.LinkedHashMap;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Map;
import java.util.List;
import java.time.LocalDate;
import java.time.Instant;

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
     *   Validation Rules: validate the entire request. Return 400 Bad Request if any of these fail: Every operation in the JSON Patch body must be "replace" — reject anything else. Every path in the body must be one of the 3 allowed fields — reject unknown paths. Values must match the type and range rules for their field (numbers must be numeric and in range, dates must be valid format or null) Core Business Logic check: does the patch body contain roleContactIdentifier or ownerContactIdentifier? If NO — just return success immediately If YES — execute the INSERT-new-plus-DELETE-old flow on all 3 tables For each of the 3 Oracle tables, do the following steps in order: Step A: Retrieve existing entries Query the table for rows that match the accountIdentifier (from URL path), the OLD roleContactIdentifier (from URL path), and the roleCode (from URL path). Step B: If no entries exist Log a warning and move on to the next table. This is non-blocking — do not throw an error, do not stop the flow. Step C: Build new entries (if entries were found) For each existing row found, create a new row that copies ALL the data fields from the old row, but with these changes: Replace the old roleContactIdentifier with the NEW one from the patch body (if provided), otherwise keep the old value. Replace the old ownerContactIdentifier with the NEW one from the patch body (if provided). If not provided, keep the existing ownerContactId from the old row. Set all 6 audit fields fresh: creation timestamp = now, creation program = appName from header, creation user = changeByUserId from header, revision timestamp = now, revision program = appName, revision user = changeByUserId. Step D: Save new entries then delete old entries** First save (insert) all the new rows, then delete all the old rows. This order matters — save first, delete second. Step E: Deduplication** Since POA_CON_ID (or ROLE_CON_ID) is part of the primary key and we are changing it, if multiple old rows map to the same new primary key combination, only keep one new entry per unique primary key. Use some kind of map/set keyed by the full composite primary key to avoid duplicate key violations on insert. Table-Specific Notes Table 1: ACCT_ROLE_POA** Primary key: (ACCT_ID, OWN_CON_ID, POA_CON_ID, ROLE_CD) POA_CON_ID represents the roleContactIdentifier OWN_CON_ID represents the ownerContactIdentifier When building the new row, copy over: POA_TY_CD, SPECL_INSTR_IND, SPRINGING_POA_TRGR_EVT_CD, SPRINGING_POA_TRGR_OTH_EVT_TXT from the old row Table 2: ACCT_ROLE_FEATR_CHG_HIST** Primary key: (ACCT_ID, ROLE_CON_ID, ACCT_ROLE_CD, CHG_SER_NO) ROLE_CON_ID represents the roleContactIdentifier OWN_CON_ID is a regular (non-PK) column that represents ownerContactIdentifier When building the new row, copy over: CHG_SER_NO, ACCT_ROLE_FEATR_CHGRSN_CD, ACCT_FEATR_CHG_DOC_DA from the old row, and set OWN_CON_ID to the new ownerContactId if provided, else keep old value Table 3: POA_SPECL_INSTR** Primary key: (ACCT_ID, OWN_CON_ID, POA_CON_ID, ROLE_CD, SPECL_INSTR_SER_NO) POA_CON_ID represents the roleContactIdentifier OWN_CON_ID represents the ownerContactIdentifier When building the new row, copy over: SPECL_INSTR_SER_NO, SPECL_INSTR_TXT from the old row After All 3 Tables Are Processed Keep a running total of how many old rows were updated (found and replaced) across all 3 tables. If the total is 0 (meaning no entries existed in any of the 3 tables), log a warning. This is still considered a success — do not throw an error. If validation fails, return HTTP 400 with a meaningful error message explaining what failed. If an unexpected error occurs during the Oracle operations, return HTTP 500.
     */
    public ResponseEntity<?> patchAccountsRolesRoleCodeNotes(String accountIdentifier, String roleContactIdentifier, String roleCode, List<PatchAccountsRolesRoleCodeNotesRequest> requests) {
        if (requests == null) {
        log.error("Patch request body is null for account {}, role contact {}, role code {}", accountIdentifier, roleContactIdentifier, roleCode);
        return ResponseEntity.status(400).body("Request body must not be null");
        }
        Long accountId;
        Long oldRoleContactId;
        try {
        accountId = Long.valueOf(accountIdentifier);
        oldRoleContactId = Long.valueOf(roleContactIdentifier);
        } catch (NumberFormatException ex) {
        log.error("Invalid path parameter format for account {}, role contact {}, role code {}", accountIdentifier, roleContactIdentifier, roleCode);
        return ResponseEntity.status(400).body("accountIdentifier and roleContactIdentifier must be numeric");
        }
        Long newRoleContactId = null;
        Long newOwnerContactId = null;
        for (PatchAccountsRolesRoleCodeNotesRequest request : requests) {
        if (request == null) {
        log.error("Patch request contains null operation for account {}, role contact {}, role code {}", accountIdentifier, roleContactIdentifier, roleCode);
        return ResponseEntity.status(400).body("Patch operations must not be null");
        }
        if (!"replace".equals(request.op())) {
        log.error("Unsupported patch operation {} for account {}, role contact {}, role code {}", request.op(), accountIdentifier, roleContactIdentifier, roleCode);
        return ResponseEntity.status(400).body("Every patch operation must be 'replace'");
        }
        if ("/roleContactIdentifier".equals(request.path())) {
        if (!(request.value() instanceof Integer)) {
        log.error("Invalid value type for path {} on account {}, role contact {}, role code {}", request.path(), accountIdentifier, roleContactIdentifier, roleCode);
        return ResponseEntity.status(400).body("/roleContactIdentifier value must be a number in range 0..99999999999");
        }
        long parsedRoleContactId = ((Integer) request.value()).longValue();
        if (parsedRoleContactId < 0L || parsedRoleContactId > 99999999999L) {
        log.error("Out of range value {} for path {} on account {}, role contact {}, role code {}", parsedRoleContactId, request.path(), accountIdentifier, roleContactIdentifier, roleCode);
        return ResponseEntity.status(400).body("/roleContactIdentifier value must be a number in range 0..99999999999");
        }
        newRoleContactId = parsedRoleContactId;
        } else if ("/ownerContactIdentifier".equals(request.path())) {
        if (!(request.value() instanceof Integer)) {
        log.error("Invalid value type for path {} on account {}, role contact {}, role code {}", request.path(), accountIdentifier, roleContactIdentifier, roleCode);
        return ResponseEntity.status(400).body("/ownerContactIdentifier value must be a number in range 0..99999999999");
        }
        long parsedOwnerContactId = ((Integer) request.value()).longValue();
        if (parsedOwnerContactId < 0L || parsedOwnerContactId > 99999999999L) {
        log.error("Out of range value {} for path {} on account {}, role contact {}, role code {}", parsedOwnerContactId, request.path(), accountIdentifier, roleContactIdentifier, roleCode);
        return ResponseEntity.status(400).body("/ownerContactIdentifier value must be a number in range 0..99999999999");
        }
        newOwnerContactId = parsedOwnerContactId;
        } else if ("/logicalDeleteDate".equals(request.path())) {
        if (request.value() != null && !(request.value() instanceof LocalDate)) {
        log.error("Invalid value type for path {} on account {}, role contact {}, role code {}", request.path(), accountIdentifier, roleContactIdentifier, roleCode);
        return ResponseEntity.status(400).body("/logicalDeleteDate value must be a valid date or null");
        }
        } else {
        log.error("Unsupported patch path {} for account {}, role contact {}, role code {}", request.path(), accountIdentifier, roleContactIdentifier, roleCode);
        return ResponseEntity.status(400).body("Unsupported patch path: " + request.path());
        }
        }
        if (newRoleContactId == null && newOwnerContactId == null) {
        log.info("No roleContactIdentifier or ownerContactIdentifier changes requested for account {}, role contact {}, role code {}", accountIdentifier, roleContactIdentifier, roleCode);
        return ResponseEntity.ok().build();
        }
        try {
        int totalUpdatedRows = 0;
        List<AcctRolePoa> existingAcctRolePoas = acctRolePoaRepository.findAll().stream()
        .filter(row -> row.getAcctId() != null && row.getPoaConId() != null && row.getRoleCd() != null)
        .filter(row -> row.getAcctId().equals(accountId) && row.getPoaConId().equals(oldRoleContactId) && roleCode.equals(row.getRoleCd()))
        .toList();
        if (existingAcctRolePoas.isEmpty()) {
        log.warn("No ACCT_ROLE_POA entries found for account {}, role contact {}, role code {}", accountIdentifier, roleContactIdentifier, roleCode);
        } else {
        Map<String, AcctRolePoa> newAcctRolePoaByKey = new LinkedHashMap<>();
        for (AcctRolePoa existingAcctRolePoa : existingAcctRolePoas) {
        Long targetOwnerContactId = newOwnerContactId != null ? newOwnerContactId : existingAcctRolePoa.getOwnConId();
        Long targetRoleContactId = newRoleContactId != null ? newRoleContactId : existingAcctRolePoa.getPoaConId();
        AcctRolePoa newAcctRolePoa = new AcctRolePoa();
        newAcctRolePoa.setId(new AcctRolePoaId(accountId, targetOwnerContactId, targetRoleContactId, roleCode));
        newAcctRolePoa.setAcctId(accountId);
        newAcctRolePoa.setOwnConId(targetOwnerContactId);
        newAcctRolePoa.setPoaConId(targetRoleContactId);
        newAcctRolePoa.setRoleCd(roleCode);
        newAcctRolePoa.setPoaTyCd(existingAcctRolePoa.getPoaTyCd());
        newAcctRolePoa.setSpeclInstrInd(existingAcctRolePoa.getSpeclInstrInd());
        newAcctRolePoa.setSpringingPoaTrgrEvtCd(existingAcctRolePoa.getSpringingPoaTrgrEvtCd());
        newAcctRolePoa.setSpringingPoaTrgrOthEvtTxt(existingAcctRolePoa.getSpringingPoaTrgrOthEvtTxt());
        String dedupeKey = accountId + "|" + targetOwnerContactId + "|" + targetRoleContactId + "|" + roleCode;
        newAcctRolePoaByKey.put(dedupeKey, newAcctRolePoa);
        }
        List<AcctRolePoa> newAcctRolePoas = new ArrayList<>(newAcctRolePoaByKey.values());
        acctRolePoaRepository.saveAll(newAcctRolePoas);
        acctRolePoaRepository.deleteAll(existingAcctRolePoas);
        totalUpdatedRows += existingAcctRolePoas.size();
        log.info("Replaced {} ACCT_ROLE_POA entries for account {}, role contact {}, role code {}", existingAcctRolePoas.size(), accountIdentifier, roleContactIdentifier, roleCode);
        }
        List<AcctRoleFeatrChgHist> existingAcctRoleFeatrChgHists = acctRoleFeatrChgHistRepository.findAll().stream()
        .filter(row -> row.getAcctId() != null && row.getRoleConId() != null && row.getAcctRoleCd() != null)
        .filter(row -> row.getAcctId().equals(accountId) && row.getRoleConId().equals(oldRoleContactId) && roleCode.equals(row.getAcctRoleCd()))
        .toList();
        if (existingAcctRoleFeatrChgHists.isEmpty()) {
        log.warn("No ACCT_ROLE_FEATR_CHG_HIST entries found for account {}, role contact {}, role code {}", accountIdentifier, roleContactIdentifier, roleCode);
        } else {
        Map<String, AcctRoleFeatrChgHist> newAcctRoleFeatrChgHistByKey = new LinkedHashMap<>();
        for (AcctRoleFeatrChgHist existingAcctRoleFeatrChgHist : existingAcctRoleFeatrChgHists) {
        Long targetRoleContactId = newRoleContactId != null ? newRoleContactId : existingAcctRoleFeatrChgHist.getRoleConId();
        Long targetOwnerContactId = newOwnerContactId != null ? newOwnerContactId : existingAcctRoleFeatrChgHist.getOwnConId();
        AcctRoleFeatrChgHist newAcctRoleFeatrChgHist = new AcctRoleFeatrChgHist();
        newAcctRoleFeatrChgHist.setId(new AcctRoleFeatrChgHistId(accountId, targetRoleContactId, roleCode, existingAcctRoleFeatrChgHist.getChgSerNo()));
        newAcctRoleFeatrChgHist.setAcctId(accountId);
        newAcctRoleFeatrChgHist.setRoleConId(targetRoleContactId);
        newAcctRoleFeatrChgHist.setAcctRoleCd(roleCode);
        newAcctRoleFeatrChgHist.setChgSerNo(existingAcctRoleFeatrChgHist.getChgSerNo());
        newAcctRoleFeatrChgHist.setOwnConId(targetOwnerContactId);
        newAcctRoleFeatrChgHist.setAcctRoleFeatrChgrsnCd(existingAcctRoleFeatrChgHist.getAcctRoleFeatrChgrsnCd());
        newAcctRoleFeatrChgHist.setAcctFeatrChgDocDa(existingAcctRoleFeatrChgHist.getAcctFeatrChgDocDa());
        String dedupeKey = accountId + "|" + targetRoleContactId + "|" + roleCode + "|" + existingAcctRoleFeatrChgHist.getChgSerNo();
        newAcctRoleFeatrChgHistByKey.put(dedupeKey, newAcctRoleFeatrChgHist);
        }
        List<AcctRoleFeatrChgHist> newAcctRoleFeatrChgHists = new ArrayList<>(newAcctRoleFeatrChgHistByKey.values());
        acctRoleFeatrChgHistRepository.saveAll(newAcctRoleFeatrChgHists);
        acctRoleFeatrChgHistRepository.deleteAll(existingAcctRoleFeatrChgHists);
        totalUpdatedRows += existingAcctRoleFeatrChgHists.size();
        log.info("Replaced {} ACCT_ROLE_FEATR_CHG_HIST entries for account {}, role contact {}, role code {}", existingAcctRoleFeatrChgHists.size(), accountIdentifier, roleContactIdentifier, roleCode);
        }
        List<PoaSpeclInstr> existingPoaSpeclInstrs = poaSpeclInstrRepository.findAll().stream()
        .filter(row -> row.getAcctId() != null && row.getPoaConId() != null && row.getRoleCd() != null)
        .filter(row -> row.getAcctId().equals(accountId) && row.getPoaConId().equals(oldRoleContactId) && roleCode.equals(row.getRoleCd()))
        .toList();
        if (existingPoaSpeclInstrs.isEmpty()) {
        log.warn("No POA_SPECL_INSTR entries found for account {}, role contact {}, role code {}", accountIdentifier, roleContactIdentifier, roleCode);
        } else {
        Map<String, PoaSpeclInstr> newPoaSpeclInstrByKey = new LinkedHashMap<>();
        for (PoaSpeclInstr existingPoaSpeclInstr : existingPoaSpeclInstrs) {
        Long targetOwnerContactId = newOwnerContactId != null ? newOwnerContactId : existingPoaSpeclInstr.getOwnConId();
        Long targetRoleContactId = newRoleContactId != null ? newRoleContactId : existingPoaSpeclInstr.getPoaConId();
        PoaSpeclInstr newPoaSpeclInstr = new PoaSpeclInstr();
        newPoaSpeclInstr.setId(new PoaSpeclInstrId(accountId, targetOwnerContactId, targetRoleContactId, roleCode, existingPoaSpeclInstr.getSpeclInstrSerNo()));
        newPoaSpeclInstr.setAcctId(accountId);
        newPoaSpeclInstr.setOwnConId(targetOwnerContactId);
        newPoaSpeclInstr.setPoaConId(targetRoleContactId);
        newPoaSpeclInstr.setRoleCd(roleCode);
        newPoaSpeclInstr.setSpeclInstrSerNo(existingPoaSpeclInstr.getSpeclInstrSerNo());
        newPoaSpeclInstr.setSpeclInstrTxt(existingPoaSpeclInstr.getSpeclInstrTxt());
        String dedupeKey = accountId + "|" + targetOwnerContactId + "|" + targetRoleContactId + "|" + roleCode + "|" + existingPoaSpeclInstr.getSpeclInstrSerNo();
        newPoaSpeclInstrByKey.put(dedupeKey, newPoaSpeclInstr);
        }
        List<PoaSpeclInstr> newPoaSpeclInstrs = new ArrayList<>(newPoaSpeclInstrByKey.values());
        poaSpeclInstrRepository.saveAll(newPoaSpeclInstrs);
        poaSpeclInstrRepository.deleteAll(existingPoaSpeclInstrs);
        totalUpdatedRows += existingPoaSpeclInstrs.size();
        log.info("Replaced {} POA_SPECL_INSTR entries for account {}, role contact {}, role code {}", existingPoaSpeclInstrs.size(), accountIdentifier, roleContactIdentifier, roleCode);
        }
        if (totalUpdatedRows == 0) {
        log.warn("No entries found in any table for account {}, role contact {}, role code {}", accountIdentifier, roleContactIdentifier, roleCode);
        } else {
        log.info("Updated {} total rows across all tables for account {}, role contact {}, role code {}", totalUpdatedRows, accountIdentifier, roleContactIdentifier, roleCode);
        }
        return ResponseEntity.ok().build();
        } catch (Exception ex) {
        log.error("Unexpected error patching notes for account {}, role contact {}, role code {}", accountIdentifier, roleContactIdentifier, roleCode, ex);
        return ResponseEntity.status(500).body("Failed to patch account role code notes due to an unexpected error");
        }
    }

}
