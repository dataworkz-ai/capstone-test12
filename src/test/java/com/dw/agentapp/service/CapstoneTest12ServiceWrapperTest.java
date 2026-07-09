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
import static org.junit.jupiter.api.Assertions.assertNotNull;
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
import com.dw.agentapp.web.rest.errors.ErrorResponse;
import com.dw.agentapp.web.rest.errors.ErrorDetail;
import com.dw.agentapp.web.rest.SuccessResponse;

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
    new PatchAccountsRolesRoleCodeNotesRequest("replace", "/logicalDeleteDate", LocalDate.of(2024, 1, 15))
    );

    ResponseEntity<?> response = capstoneTest12ServiceWrapper.patchAccountsRolesRoleCodeNotes("100", "200", "ROLE_A", requests);

    assertEquals(200, response.getStatusCodeValue());
    SuccessResponse body = (SuccessResponse) response.getBody();
    assertNotNull(body);
    assertNull(body.getData());
    verifyNoInteractions(acctRolePoaRepository, acctRoleFeatrChgHistRepository, poaSpeclInstrRepository);
    }

    @Test
    void patchAccountsRolesRoleCodeNotes_returnsBadRequestWhenOperationIsNotReplace() {
    List<PatchAccountsRolesRoleCodeNotesRequest> requests = List.of(
    new PatchAccountsRolesRoleCodeNotesRequest("add", "/roleContactIdentifier", Integer.valueOf(300))
    );

    ResponseEntity<?> response = capstoneTest12ServiceWrapper.patchAccountsRolesRoleCodeNotes("100", "200", "ROLE_A", requests);

    assertEquals(400, response.getStatusCodeValue());
    ErrorResponse body = (ErrorResponse) response.getBody();
    assertNotNull(body);
    assertEquals("VALIDATION_ERROR", body.getCode());
    verifyNoInteractions(acctRolePoaRepository, acctRoleFeatrChgHistRepository, poaSpeclInstrRepository);
    }

    @Test
    void patchAccountsRolesRoleCodeNotes_replacesRowsAcrossAllTablesWhenIdentifierChangesProvided() {
    AcctRolePoa acctRolePoa = new AcctRolePoa();
    acctRolePoa.setId(new AcctRolePoaId(100L, 400L, 200L, "ROLE_A"));
    acctRolePoa.setAcctId(100L);
    acctRolePoa.setOwnConId(400L);
    acctRolePoa.setPoaConId(200L);
    acctRolePoa.setRoleCd("ROLE_A");
    acctRolePoa.setPoaTyCd("TYPE1");
    acctRolePoa.setSpeclInstrInd("Y");
    acctRolePoa.setSpringingPoaTrgrEvtCd("EVT");
    acctRolePoa.setSpringingPoaTrgrOthEvtTxt("OTHER");

    AcctRoleFeatrChgHist acctRoleFeatrChgHist = new AcctRoleFeatrChgHist();
    acctRoleFeatrChgHist.setId(new AcctRoleFeatrChgHistId(100L, 200L, "ROLE_A", 1L));
    acctRoleFeatrChgHist.setAcctId(100L);
    acctRoleFeatrChgHist.setRoleConId(200L);
    acctRoleFeatrChgHist.setAcctRoleCd("ROLE_A");
    acctRoleFeatrChgHist.setChgSerNo(1L);
    acctRoleFeatrChgHist.setOwnConId(400L);
    acctRoleFeatrChgHist.setAcctRoleFeatrChgrsnCd("RSN");
    acctRoleFeatrChgHist.setAcctFeatrChgDocDa(Instant.parse("2024-01-01T00:00:00Z"));

    PoaSpeclInstr poaSpeclInstr = new PoaSpeclInstr();
    poaSpeclInstr.setId(new PoaSpeclInstrId(100L, 400L, 200L, "ROLE_A", 2L));
    poaSpeclInstr.setAcctId(100L);
    poaSpeclInstr.setOwnConId(400L);
    poaSpeclInstr.setPoaConId(200L);
    poaSpeclInstr.setRoleCd("ROLE_A");
    poaSpeclInstr.setSpeclInstrSerNo(2L);
    poaSpeclInstr.setSpeclInstrTxt("TEXT");

    when(acctRolePoaRepository.findAll()).thenReturn(List.of(acctRolePoa));
    when(acctRoleFeatrChgHistRepository.findAll()).thenReturn(List.of(acctRoleFeatrChgHist));
    when(poaSpeclInstrRepository.findAll()).thenReturn(List.of(poaSpeclInstr));

    List<PatchAccountsRolesRoleCodeNotesRequest> requests = List.of(
    new PatchAccountsRolesRoleCodeNotesRequest("replace", "/roleContactIdentifier", Integer.valueOf(300)),
    new PatchAccountsRolesRoleCodeNotesRequest("replace", "/ownerContactIdentifier", Integer.valueOf(500))
    );

    ResponseEntity<?> response = capstoneTest12ServiceWrapper.patchAccountsRolesRoleCodeNotes("100", "200", "ROLE_A", requests);

    assertEquals(200, response.getStatusCodeValue());
    SuccessResponse body = (SuccessResponse) response.getBody();
    assertNotNull(body);
    assertNull(body.getData());

    verify(acctRolePoaRepository).saveAll(argThat(rows -> {
    List<AcctRolePoa> savedRows = (List<AcctRolePoa>) rows;
    return savedRows.size() == 1
    && savedRows.get(0).getId().equals(new AcctRolePoaId(100L, 500L, 300L, "ROLE_A"))
    && Long.valueOf(500L).equals(savedRows.get(0).getOwnConId())
    && Long.valueOf(300L).equals(savedRows.get(0).getPoaConId())
    && "TYPE1".equals(savedRows.get(0).getPoaTyCd());
    }));
    verify(acctRolePoaRepository).deleteAll(List.of(acctRolePoa));

    verify(acctRoleFeatrChgHistRepository).saveAll(argThat(rows -> {
    List<AcctRoleFeatrChgHist> savedRows = (List<AcctRoleFeatrChgHist>) rows;
    return savedRows.size() == 1
    && savedRows.get(0).getId().equals(new AcctRoleFeatrChgHistId(100L, 300L, "ROLE_A", 1L))
    && Long.valueOf(500L).equals(savedRows.get(0).getOwnConId())
    && "RSN".equals(savedRows.get(0).getAcctRoleFeatrChgrsnCd());
    }));
    verify(acctRoleFeatrChgHistRepository).deleteAll(List.of(acctRoleFeatrChgHist));

    verify(poaSpeclInstrRepository).saveAll(argThat(rows -> {
    List<PoaSpeclInstr> savedRows = (List<PoaSpeclInstr>) rows;
    return savedRows.size() == 1
    && savedRows.get(0).getId().equals(new PoaSpeclInstrId(100L, 500L, 300L, "ROLE_A", 2L))
    && Long.valueOf(500L).equals(savedRows.get(0).getOwnConId())
    && Long.valueOf(300L).equals(savedRows.get(0).getPoaConId())
    && "TEXT".equals(savedRows.get(0).getSpeclInstrTxt());
    }));
    verify(poaSpeclInstrRepository).deleteAll(List.of(poaSpeclInstr));
    }

    @Test
    void patchAccountsRolesRoleCodeNotes_returnsInternalServerErrorWhenRepositoryFails() {
    when(acctRolePoaRepository.findAll()).thenThrow(new RuntimeException("db failure"));

    List<PatchAccountsRolesRoleCodeNotesRequest> requests = List.of(
    new PatchAccountsRolesRoleCodeNotesRequest("replace", "/roleContactIdentifier", Integer.valueOf(300))
    );

    ResponseEntity<?> response = capstoneTest12ServiceWrapper.patchAccountsRolesRoleCodeNotes("100", "200", "ROLE_A", requests);

    assertEquals(500, response.getStatusCodeValue());
    ErrorResponse body = (ErrorResponse) response.getBody();
    assertNotNull(body);
    assertEquals("INTERNAL_SERVER_ERROR", body.getCode());
    }

}
