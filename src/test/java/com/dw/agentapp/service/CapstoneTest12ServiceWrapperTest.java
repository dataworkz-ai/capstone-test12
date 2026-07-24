package com.dw.agentapp.service;

import com.dw.agentapp.repository.AcctRoleFeatrChgHistRepository;
import com.dw.agentapp.repository.AcctRolePoaRepository;
import com.dw.agentapp.repository.PoaSpeclInstrRepository;
import com.dw.agentapp.domain.AcctRoleFeatrChgHist;
import com.dw.agentapp.domain.AcctRoleFeatrChgHistId;
import com.dw.agentapp.domain.AcctRolePoa;
import com.dw.agentapp.domain.AcctRolePoaId;
import com.dw.agentapp.domain.PoaSpeclInstr;
import com.dw.agentapp.domain.PoaSpeclInstrId;
import com.dw.agentapp.model.PatchAccountsRolesRoleCodeNotesRequest;
import java.time.Instant;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import org.springframework.http.ResponseEntity;
import com.dw.agentapp.errors.ErrorResponse;
import com.dw.agentapp.errors.ErrorDetail;
import com.dw.agentapp.model.SuccessResponse;

/**
 * LLM-generated tests (from businessLogicPrompt) for CapstoneTest12ServiceWrapper.
 */
@ExtendWith(MockitoExtension.class)
class CapstoneTest12ServiceWrapperTest {

    @Mock
    private AcctRoleFeatrChgHistRepository acctRoleFeatrChgHistRepository;

    @Mock
    private AcctRolePoaRepository acctRolePoaRepository;

    @Mock
    private PoaSpeclInstrRepository poaSpeclInstrRepository;

    @InjectMocks
    private CapstoneTest12ServiceWrapper capstoneTest12ServiceWrapper;

    @Test
    void patchAccountsRolesRoleCodeNotes_returnsSuccessImmediatelyWhenNoIdentifierChangesRequested() {
    List<PatchAccountsRolesRoleCodeNotesRequest> requests = List.of(
    new PatchAccountsRolesRoleCodeNotesRequest("replace", "/logicalDeleteDate", LocalDate.of(2024, 1, 1))
    );

    ResponseEntity<?> response = capstoneTest12ServiceWrapper.patchAccountsRolesRoleCodeNotes("123", "456", "ROLE_A", requests);

    assertEquals(200, response.getStatusCodeValue());
    SuccessResponse body = (SuccessResponse) response.getBody();
    assertNull(body.getData());
    verifyNoInteractions(acctRolePoaRepository, acctRoleFeatrChgHistRepository, poaSpeclInstrRepository);
    }

    @Test
    void patchAccountsRolesRoleCodeNotes_returnsBadRequestWhenOperationIsNotReplace() {
    List<PatchAccountsRolesRoleCodeNotesRequest> requests = List.of(
    new PatchAccountsRolesRoleCodeNotesRequest("add", "/roleContactIdentifier", 789L)
    );

    ResponseEntity<?> response = capstoneTest12ServiceWrapper.patchAccountsRolesRoleCodeNotes("123", "456", "ROLE_A", requests);

    assertEquals(400, response.getStatusCodeValue());
    ErrorResponse body = (ErrorResponse) response.getBody();
    assertEquals("VALIDATION_ERROR", body.getCode());
    verifyNoInteractions(acctRolePoaRepository, acctRoleFeatrChgHistRepository, poaSpeclInstrRepository);
    }

    @Test
    void patchAccountsRolesRoleCodeNotes_replacesRowsAcrossAllTablesWhenIdentifiersProvided() {
    AcctRolePoa acctRolePoa = new AcctRolePoa();
    acctRolePoa.setId(new AcctRolePoaId(123L, 111L, 456L, "ROLE_A"));
    acctRolePoa.setAcctId(123L);
    acctRolePoa.setOwnConId(111L);
    acctRolePoa.setPoaConId(456L);
    acctRolePoa.setRoleCd("ROLE_A");
    acctRolePoa.setPoaTyCd("TYPE1");
    acctRolePoa.setSpeclInstrInd("Y");
    acctRolePoa.setSpringingPoaTrgrEvtCd("EVT");
    acctRolePoa.setSpringingPoaTrgrOthEvtTxt("OTHER");

    AcctRoleFeatrChgHist acctRoleFeatrChgHist = new AcctRoleFeatrChgHist();
    acctRoleFeatrChgHist.setId(new AcctRoleFeatrChgHistId(123L, 456L, "ROLE_A", 1L));
    acctRoleFeatrChgHist.setAcctId(123L);
    acctRoleFeatrChgHist.setRoleConId(456L);
    acctRoleFeatrChgHist.setAcctRoleCd("ROLE_A");
    acctRoleFeatrChgHist.setChgSerNo(1L);
    acctRoleFeatrChgHist.setAcctRoleFeatrChgrsnCd("RSN");
    acctRoleFeatrChgHist.setAcctFeatrChgDocDa(Instant.parse("2024-01-01T00:00:00Z"));
    acctRoleFeatrChgHist.setOwnConId(111L);

    PoaSpeclInstr poaSpeclInstr = new PoaSpeclInstr();
    poaSpeclInstr.setId(new PoaSpeclInstrId(123L, 111L, 456L, "ROLE_A", 2L));
    poaSpeclInstr.setAcctId(123L);
    poaSpeclInstr.setOwnConId(111L);
    poaSpeclInstr.setPoaConId(456L);
    poaSpeclInstr.setRoleCd("ROLE_A");
    poaSpeclInstr.setSpeclInstrSerNo(2L);
    poaSpeclInstr.setSpeclInstrTxt("instruction");

    when(acctRolePoaRepository.findAll()).thenReturn(List.of(acctRolePoa));
    when(acctRoleFeatrChgHistRepository.findAll()).thenReturn(List.of(acctRoleFeatrChgHist));
    when(poaSpeclInstrRepository.findAll()).thenReturn(List.of(poaSpeclInstr));

    List<PatchAccountsRolesRoleCodeNotesRequest> requests = List.of(
    new PatchAccountsRolesRoleCodeNotesRequest("replace", "/roleContactIdentifier", 789L),
    new PatchAccountsRolesRoleCodeNotesRequest("replace", "/ownerContactIdentifier", 222L)
    );

    ResponseEntity<?> response = capstoneTest12ServiceWrapper.patchAccountsRolesRoleCodeNotes("123", "456", "ROLE_A", requests);

    assertEquals(200, response.getStatusCodeValue());
    SuccessResponse body = (SuccessResponse) response.getBody();
    assertNull(body.getData());
    verify(acctRolePoaRepository).saveAll(argThat(rows -> {
    List<AcctRolePoa> savedRows = (List<AcctRolePoa>) rows;
    return savedRows.size() == 1
    && savedRows.get(0).getId() != null
    && Long.valueOf(123L).equals(savedRows.get(0).getId().getAcctId())
    && Long.valueOf(222L).equals(savedRows.get(0).getId().getOwnConId())
    && Long.valueOf(789L).equals(savedRows.get(0).getId().getPoaConId())
    && "ROLE_A".equals(savedRows.get(0).getId().getRoleCd())
    && "TYPE1".equals(savedRows.get(0).getPoaTyCd())
    && savedRows.get(0).getCreUidCd() == null
    && savedRows.get(0).getCrePgmNa() == null;
    }));
    verify(acctRolePoaRepository).deleteAll(List.of(acctRolePoa));
    verify(acctRoleFeatrChgHistRepository).saveAll(argThat(rows -> {
    List<AcctRoleFeatrChgHist> savedRows = (List<AcctRoleFeatrChgHist>) rows;
    return savedRows.size() == 1
    && savedRows.get(0).getId() != null
    && Long.valueOf(123L).equals(savedRows.get(0).getId().getAcctId())
    && Long.valueOf(789L).equals(savedRows.get(0).getId().getRoleConId())
    && "ROLE_A".equals(savedRows.get(0).getId().getAcctRoleCd())
    && Long.valueOf(1L).equals(savedRows.get(0).getId().getChgSerNo())
    && Long.valueOf(222L).equals(savedRows.get(0).getOwnConId())
    && "RSN".equals(savedRows.get(0).getAcctRoleFeatrChgrsnCd())
    && savedRows.get(0).getCreUidCd() == null
    && savedRows.get(0).getCrePgmNa() == null;
    }));
    verify(acctRoleFeatrChgHistRepository).deleteAll(List.of(acctRoleFeatrChgHist));
    verify(poaSpeclInstrRepository).saveAll(argThat(rows -> {
    List<PoaSpeclInstr> savedRows = (List<PoaSpeclInstr>) rows;
    return savedRows.size() == 1
    && savedRows.get(0).getId() != null
    && Long.valueOf(123L).equals(savedRows.get(0).getId().getAcctId())
    && Long.valueOf(222L).equals(savedRows.get(0).getId().getOwnConId())
    && Long.valueOf(789L).equals(savedRows.get(0).getId().getPoaConId())
    && "ROLE_A".equals(savedRows.get(0).getId().getRoleCd())
    && Long.valueOf(2L).equals(savedRows.get(0).getId().getSpeclInstrSerNo())
    && "instruction".equals(savedRows.get(0).getSpeclInstrTxt())
    && savedRows.get(0).getCreUidCd() == null
    && savedRows.get(0).getCrePgmNa() == null;
    }));
    verify(poaSpeclInstrRepository).deleteAll(List.of(poaSpeclInstr));
    }

    @Test
    void patchAccountsRolesRoleCodeNotes_returnsInternalServerErrorWhenRepositoryThrowsException() {
    when(acctRolePoaRepository.findAll()).thenThrow(new RuntimeException("boom"));

    List<PatchAccountsRolesRoleCodeNotesRequest> requests = List.of(
    new PatchAccountsRolesRoleCodeNotesRequest("replace", "/roleContactIdentifier", 789L)
    );

    ResponseEntity<?> response = capstoneTest12ServiceWrapper.patchAccountsRolesRoleCodeNotes("123", "456", "ROLE_A", requests);

    assertEquals(500, response.getStatusCodeValue());
    ErrorResponse body = (ErrorResponse) response.getBody();
    assertEquals("INTERNAL_SERVER_ERROR", body.getCode());
    }

}
