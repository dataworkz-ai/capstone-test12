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

    ResponseEntity<?> response = capstoneTest12ServiceWrapper.patchAccountsRolesRoleCodeNotes("100", "200", "ROLE1", requests);

    assertEquals(200, response.getStatusCodeValue());
    SuccessResponse body = (SuccessResponse) response.getBody();
    assertNull(body.getData());
    verifyNoInteractions(acctRolePoaRepository, acctRoleFeatrChgHistRepository, poaSpeclInstrRepository);
    }

    @Test
    void patchAccountsRolesRoleCodeNotes_returnsBadRequestWhenOperationIsNotReplace() {
    List<PatchAccountsRolesRoleCodeNotesRequest> requests = List.of(
    new PatchAccountsRolesRoleCodeNotesRequest("add", "/roleContactIdentifier", Integer.valueOf(300))
    );

    ResponseEntity<?> response = capstoneTest12ServiceWrapper.patchAccountsRolesRoleCodeNotes("100", "200", "ROLE1", requests);

    assertEquals(400, response.getStatusCodeValue());
    ErrorResponse body = (ErrorResponse) response.getBody();
    assertEquals("VALIDATION_ERROR", body.getCode());
    verifyNoInteractions(acctRolePoaRepository, acctRoleFeatrChgHistRepository, poaSpeclInstrRepository);
    }

    @Test
    void patchAccountsRolesRoleCodeNotes_replacesRowsAcrossAllTablesWhenIdentifiersProvided() {
    AcctRolePoa acctRolePoa = new AcctRolePoa();
    acctRolePoa.setId(new AcctRolePoaId(100L, 400L, 200L, "ROLE1"));
    acctRolePoa.setAcctId(100L);
    acctRolePoa.setOwnConId(400L);
    acctRolePoa.setPoaConId(200L);
    acctRolePoa.setRoleCd("ROLE1");
    acctRolePoa.setPoaTyCd("TYPE1");
    acctRolePoa.setSpeclInstrInd("Y");
    acctRolePoa.setSpringingPoaTrgrEvtCd("EVT");
    acctRolePoa.setSpringingPoaTrgrOthEvtTxt("OTHER");

    AcctRoleFeatrChgHist acctRoleFeatrChgHist = new AcctRoleFeatrChgHist();
    acctRoleFeatrChgHist.setId(new AcctRoleFeatrChgHistId(100L, 200L, "ROLE1", 1L));
    acctRoleFeatrChgHist.setAcctId(100L);
    acctRoleFeatrChgHist.setRoleConId(200L);
    acctRoleFeatrChgHist.setAcctRoleCd("ROLE1");
    acctRoleFeatrChgHist.setChgSerNo(1L);
    acctRoleFeatrChgHist.setAcctRoleFeatrChgrsnCd("RSN");
    acctRoleFeatrChgHist.setAcctFeatrChgDocDa(Instant.parse("2024-01-01T00:00:00Z"));
    acctRoleFeatrChgHist.setOwnConId(400L);

    PoaSpeclInstr poaSpeclInstr = new PoaSpeclInstr();
    poaSpeclInstr.setId(new PoaSpeclInstrId(100L, 400L, 200L, "ROLE1", 5L));
    poaSpeclInstr.setAcctId(100L);
    poaSpeclInstr.setOwnConId(400L);
    poaSpeclInstr.setPoaConId(200L);
    poaSpeclInstr.setRoleCd("ROLE1");
    poaSpeclInstr.setSpeclInstrSerNo(5L);
    poaSpeclInstr.setSpeclInstrTxt("instruction");

    when(acctRolePoaRepository.findAll()).thenReturn(List.of(acctRolePoa));
    when(acctRoleFeatrChgHistRepository.findAll()).thenReturn(List.of(acctRoleFeatrChgHist));
    when(poaSpeclInstrRepository.findAll()).thenReturn(List.of(poaSpeclInstr));

    List<PatchAccountsRolesRoleCodeNotesRequest> requests = List.of(
    new PatchAccountsRolesRoleCodeNotesRequest("replace", "/roleContactIdentifier", Integer.valueOf(300)),
    new PatchAccountsRolesRoleCodeNotesRequest("replace", "/ownerContactIdentifier", Integer.valueOf(500))
    );

    ResponseEntity<?> response = capstoneTest12ServiceWrapper.patchAccountsRolesRoleCodeNotes("100", "200", "ROLE1", requests);

    assertEquals(200, response.getStatusCodeValue());
    SuccessResponse body = (SuccessResponse) response.getBody();
    assertNull(body.getData());

    verify(acctRolePoaRepository).saveAll(argThat(rows -> {
    List<AcctRolePoa> list = (List<AcctRolePoa>) rows;
    return list.size() == 1
    && list.get(0).getId() != null
    && Long.valueOf(100L).equals(list.get(0).getId().getAcctId())
    && Long.valueOf(500L).equals(list.get(0).getId().getOwnConId())
    && Long.valueOf(300L).equals(list.get(0).getId().getPoaConId())
    && "ROLE1".equals(list.get(0).getId().getRoleCd())
    && "TYPE1".equals(list.get(0).getPoaTyCd());
    }));
    verify(acctRolePoaRepository).deleteAll(List.of(acctRolePoa));

    verify(acctRoleFeatrChgHistRepository).saveAll(argThat(rows -> {
    List<AcctRoleFeatrChgHist> list = (List<AcctRoleFeatrChgHist>) rows;
    return list.size() == 1
    && list.get(0).getId() != null
    && Long.valueOf(100L).equals(list.get(0).getId().getAcctId())
    && Long.valueOf(300L).equals(list.get(0).getId().getRoleConId())
    && "ROLE1".equals(list.get(0).getId().getAcctRoleCd())
    && Long.valueOf(1L).equals(list.get(0).getId().getChgSerNo())
    && Long.valueOf(500L).equals(list.get(0).getOwnConId());
    }));
    verify(acctRoleFeatrChgHistRepository).deleteAll(List.of(acctRoleFeatrChgHist));

    verify(poaSpeclInstrRepository).saveAll(argThat(rows -> {
    List<PoaSpeclInstr> list = (List<PoaSpeclInstr>) rows;
    return list.size() == 1
    && list.get(0).getId() != null
    && Long.valueOf(100L).equals(list.get(0).getId().getAcctId())
    && Long.valueOf(500L).equals(list.get(0).getId().getOwnConId())
    && Long.valueOf(300L).equals(list.get(0).getId().getPoaConId())
    && "ROLE1".equals(list.get(0).getId().getRoleCd())
    && Long.valueOf(5L).equals(list.get(0).getId().getSpeclInstrSerNo())
    && "instruction".equals(list.get(0).getSpeclInstrTxt());
    }));
    verify(poaSpeclInstrRepository).deleteAll(List.of(poaSpeclInstr));
    }

    @Test
    void patchAccountsRolesRoleCodeNotes_returnsInternalServerErrorWhenRepositoryThrowsException() {
    when(acctRolePoaRepository.findAll()).thenThrow(new RuntimeException("boom"));

    List<PatchAccountsRolesRoleCodeNotesRequest> requests = List.of(
    new PatchAccountsRolesRoleCodeNotesRequest("replace", "/roleContactIdentifier", Integer.valueOf(300))
    );

    ResponseEntity<?> response = capstoneTest12ServiceWrapper.patchAccountsRolesRoleCodeNotes("100", "200", "ROLE1", requests);

    assertEquals(500, response.getStatusCodeValue());
    ErrorResponse body = (ErrorResponse) response.getBody();
    assertEquals("INTERNAL_SERVER_ERROR", body.getCode());
    }

}
