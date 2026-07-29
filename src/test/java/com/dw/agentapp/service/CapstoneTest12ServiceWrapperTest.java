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
import static org.mockito.ArgumentMatchers.any;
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
    void patchAccountsRolesRoleCodeNotes_returnsSuccessImmediatelyWhenNoRoleOrOwnerPatchPresent() {
    List<PatchAccountsRolesRoleCodeNotesRequest> requests = List.of(
    new PatchAccountsRolesRoleCodeNotesRequest("replace", "/logicalDeleteDate", LocalDate.of(2024, 1, 15))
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
    assertEquals("INVALID_PATCH_OPERATION", body.getCode());
    verifyNoInteractions(acctRolePoaRepository, acctRoleFeatrChgHistRepository, poaSpeclInstrRepository);
    }

    @Test
    void patchAccountsRolesRoleCodeNotes_returnsBadRequestWhenPathIsUnsupported() {
    List<PatchAccountsRolesRoleCodeNotesRequest> requests = List.of(
    new PatchAccountsRolesRoleCodeNotesRequest("replace", "/unsupported", "x")
    );

    ResponseEntity<?> response = capstoneTest12ServiceWrapper.patchAccountsRolesRoleCodeNotes("123", "456", "ROLE_A", requests);

    assertEquals(400, response.getStatusCodeValue());
    ErrorResponse body = (ErrorResponse) response.getBody();
    assertEquals("INVALID_PATCH_PATH", body.getCode());
    verifyNoInteractions(acctRolePoaRepository, acctRoleFeatrChgHistRepository, poaSpeclInstrRepository);
    }

    @Test
    void patchAccountsRolesRoleCodeNotes_replacesRowsAcrossAllTablesWhenRoleAndOwnerIdentifiersProvided() {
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
    poaSpeclInstr.setSpeclInstrTxt("TXT");

    when(acctRolePoaRepository.findAll()).thenReturn(List.of(acctRolePoa));
    when(acctRoleFeatrChgHistRepository.findAll()).thenReturn(List.of(acctRoleFeatrChgHist));
    when(poaSpeclInstrRepository.findAll()).thenReturn(List.of(poaSpeclInstr));
    when(acctRolePoaRepository.saveAll(any())).thenAnswer(invocation -> invocation.getArgument(0));
    when(acctRoleFeatrChgHistRepository.saveAll(any())).thenAnswer(invocation -> invocation.getArgument(0));
    when(poaSpeclInstrRepository.saveAll(any())).thenAnswer(invocation -> invocation.getArgument(0));

    List<PatchAccountsRolesRoleCodeNotesRequest> requests = List.of(
    new PatchAccountsRolesRoleCodeNotesRequest("replace", "/roleContactIdentifier", 999L),
    new PatchAccountsRolesRoleCodeNotesRequest("replace", "/ownerContactIdentifier", 888L)
    );

    ResponseEntity<?> response = capstoneTest12ServiceWrapper.patchAccountsRolesRoleCodeNotes("123", "456", "ROLE_A", requests);

    assertEquals(200, response.getStatusCodeValue());
    SuccessResponse body = (SuccessResponse) response.getBody();
    assertNull(body.getData());

    verify(acctRolePoaRepository).saveAll(argThat(rows -> {
    List<AcctRolePoa> list = (List<AcctRolePoa>) rows;
    return list.size() == 1
    && list.get(0).getId() != null
    && Long.valueOf(123L).equals(list.get(0).getId().getAcctId())
    && Long.valueOf(888L).equals(list.get(0).getId().getOwnConId())
    && Long.valueOf(999L).equals(list.get(0).getId().getPoaConId())
    && "ROLE_A".equals(list.get(0).getId().getRoleCd())
    && "TYPE1".equals(list.get(0).getPoaTyCd());
    }));
    verify(acctRoleFeatrChgHistRepository).saveAll(argThat(rows -> {
    List<AcctRoleFeatrChgHist> list = (List<AcctRoleFeatrChgHist>) rows;
    return list.size() == 1
    && list.get(0).getId() != null
    && Long.valueOf(123L).equals(list.get(0).getId().getAcctId())
    && Long.valueOf(999L).equals(list.get(0).getId().getRoleConId())
    && "ROLE_A".equals(list.get(0).getId().getAcctRoleCd())
    && Long.valueOf(1L).equals(list.get(0).getId().getChgSerNo())
    && Long.valueOf(888L).equals(list.get(0).getOwnConId());
    }));
    verify(poaSpeclInstrRepository).saveAll(argThat(rows -> {
    List<PoaSpeclInstr> list = (List<PoaSpeclInstr>) rows;
    return list.size() == 1
    && list.get(0).getId() != null
    && Long.valueOf(123L).equals(list.get(0).getId().getAcctId())
    && Long.valueOf(888L).equals(list.get(0).getId().getOwnConId())
    && Long.valueOf(999L).equals(list.get(0).getId().getPoaConId())
    && "ROLE_A".equals(list.get(0).getId().getRoleCd())
    && Long.valueOf(2L).equals(list.get(0).getId().getSpeclInstrSerNo())
    && "TXT".equals(list.get(0).getSpeclInstrTxt());
    }));
    verify(poaSpeclInstrRepository).deleteAll(List.of(poaSpeclInstr));
    verify(poaSpeclInstrRepository).flush();
    verify(acctRoleFeatrChgHistRepository).deleteAll(List.of(acctRoleFeatrChgHist));
    verify(acctRoleFeatrChgHistRepository).flush();
    verify(acctRolePoaRepository).deleteAll(List.of(acctRolePoa));
    verify(acctRolePoaRepository).flush();
    }

    @Test
    void patchAccountsRolesRoleCodeNotes_returnsInternalServerErrorWhenRepositoryThrowsException() {
    when(acctRolePoaRepository.findAll()).thenThrow(new RuntimeException("boom"));

    List<PatchAccountsRolesRoleCodeNotesRequest> requests = List.of(
    new PatchAccountsRolesRoleCodeNotesRequest("replace", "/roleContactIdentifier", 999L)
    );

    ResponseEntity<?> response = capstoneTest12ServiceWrapper.patchAccountsRolesRoleCodeNotes("123", "456", "ROLE_A", requests);

    assertEquals(500, response.getStatusCodeValue());
    ErrorResponse body = (ErrorResponse) response.getBody();
    assertEquals("INTERNAL_SERVER_ERROR", body.getCode());
    }

}
