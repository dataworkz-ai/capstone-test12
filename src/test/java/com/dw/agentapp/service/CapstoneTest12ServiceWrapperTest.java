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
import org.mockito.InOrder;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.inOrder;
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
import com.dw.agentapp.errors.ApiException;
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
    new PatchAccountsRolesRoleCodeNotesRequest("replace", "/logicalDeleteDate", "2024-01-15")
    );

    ResponseEntity<?> response = capstoneTest12ServiceWrapper.patchAccountsRolesRoleCodeNotes("123", "456", "ROLE1", requests);

    assertEquals(200, response.getStatusCodeValue());
    SuccessResponse body = (SuccessResponse) response.getBody();
    assertNotNull(body);
    assertNull(body.getData());
    verifyNoInteractions(acctRolePoaRepository, acctRoleFeatrChgHistRepository, poaSpeclInstrRepository);
    }

    @Test
    void patchAccountsRolesRoleCodeNotes_throwsValidationErrorWhenOperationIsNotReplace() {
    List<PatchAccountsRolesRoleCodeNotesRequest> requests = List.of(
    new PatchAccountsRolesRoleCodeNotesRequest("add", "/roleContactIdentifier", 789L)
    );

    ApiException ex = assertThrows(ApiException.class, () -> capstoneTest12ServiceWrapper.patchAccountsRolesRoleCodeNotes("123", "456", "ROLE1", requests));

    assertEquals(400, ex.getStatus());
    assertEquals("VALIDATION_ERROR", ex.getCode());
    verifyNoInteractions(acctRolePoaRepository, acctRoleFeatrChgHistRepository, poaSpeclInstrRepository);
    }

    @Test
    void patchAccountsRolesRoleCodeNotes_replacesRowsAcrossAllTablesAndDeduplicatesNewKeys() {
    AcctRolePoa acctRolePoa1 = new AcctRolePoa();
    acctRolePoa1.setId(new AcctRolePoaId(123L, 100L, 456L, "ROLE1"));
    acctRolePoa1.setPoaTyCd("TYPE1");
    acctRolePoa1.setSpeclInstrInd("Y");
    acctRolePoa1.setSpringingPoaTrgrEvtCd("EVT1");
    acctRolePoa1.setSpringingPoaTrgrOthEvtTxt("TXT1");
    AcctRolePoa acctRolePoa2 = new AcctRolePoa();
    acctRolePoa2.setId(new AcctRolePoaId(123L, 100L, 456L, "ROLE1"));
    acctRolePoa2.setPoaTyCd("TYPE2");
    acctRolePoa2.setSpeclInstrInd("N");
    acctRolePoa2.setSpringingPoaTrgrEvtCd("EVT2");
    acctRolePoa2.setSpringingPoaTrgrOthEvtTxt("TXT2");

    AcctRoleFeatrChgHist acctRoleFeatrChgHist = new AcctRoleFeatrChgHist();
    acctRoleFeatrChgHist.setId(new AcctRoleFeatrChgHistId(123L, 456L, "ROLE1", 1L));
    acctRoleFeatrChgHist.setAcctRoleFeatrChgrsnCd("RSN1");
    acctRoleFeatrChgHist.setAcctFeatrChgDocDa(Instant.parse("2024-01-01T00:00:00Z"));
    acctRoleFeatrChgHist.setOwnConId(100L);

    PoaSpeclInstr poaSpeclInstr = new PoaSpeclInstr();
    poaSpeclInstr.setId(new PoaSpeclInstrId(123L, 100L, 456L, "ROLE1", 5L));
    poaSpeclInstr.setSpeclInstrTxt("instruction");

    when(acctRolePoaRepository.findById_AcctIdAndId_PoaConIdAndId_RoleCd(123L, 456L, "ROLE1")).thenReturn(List.of(acctRolePoa1, acctRolePoa2));
    when(acctRoleFeatrChgHistRepository.findById_AcctIdAndId_RoleConIdAndId_AcctRoleCd(123L, 456L, "ROLE1")).thenReturn(List.of(acctRoleFeatrChgHist));
    when(poaSpeclInstrRepository.findById_AcctIdAndId_PoaConIdAndId_RoleCd(123L, 456L, "ROLE1")).thenReturn(List.of(poaSpeclInstr));

    List<PatchAccountsRolesRoleCodeNotesRequest> requests = List.of(
    new PatchAccountsRolesRoleCodeNotesRequest("replace", "/roleContactIdentifier", 999L),
    new PatchAccountsRolesRoleCodeNotesRequest("replace", "/ownerContactIdentifier", 777L)
    );

    ResponseEntity<?> response = capstoneTest12ServiceWrapper.patchAccountsRolesRoleCodeNotes("123", "456", "ROLE1", requests);

    assertEquals(200, response.getStatusCodeValue());
    SuccessResponse body = (SuccessResponse) response.getBody();
    assertNotNull(body);
    assertNull(body.getData());

    InOrder inOrder = inOrder(poaSpeclInstrRepository, acctRoleFeatrChgHistRepository, acctRolePoaRepository);
    inOrder.verify(poaSpeclInstrRepository).deleteAll(List.of(poaSpeclInstr));
    inOrder.verify(poaSpeclInstrRepository).flush();
    inOrder.verify(acctRoleFeatrChgHistRepository).deleteAll(List.of(acctRoleFeatrChgHist));
    inOrder.verify(acctRoleFeatrChgHistRepository).flush();
    inOrder.verify(acctRolePoaRepository).deleteAll(List.of(acctRolePoa1, acctRolePoa2));
    inOrder.verify(acctRolePoaRepository).flush();
    inOrder.verify(acctRolePoaRepository).saveAll(argThat(rows -> {
    List<AcctRolePoa> list = (List<AcctRolePoa>) rows;
    return list.size() == 1
    && list.get(0).getId().getAcctId().equals(123L)
    && list.get(0).getId().getOwnConId().equals(777L)
    && list.get(0).getId().getPoaConId().equals(999L)
    && list.get(0).getId().getRoleCd().equals("ROLE1");
    }));
    inOrder.verify(acctRoleFeatrChgHistRepository).saveAll(argThat(rows -> {
    List<AcctRoleFeatrChgHist> list = (List<AcctRoleFeatrChgHist>) rows;
    return list.size() == 1
    && list.get(0).getId().getAcctId().equals(123L)
    && list.get(0).getId().getRoleConId().equals(999L)
    && list.get(0).getId().getAcctRoleCd().equals("ROLE1")
    && list.get(0).getId().getChgSerNo().equals(1L)
    && list.get(0).getOwnConId().equals(777L);
    }));
    inOrder.verify(poaSpeclInstrRepository).saveAll(argThat(rows -> {
    List<PoaSpeclInstr> list = (List<PoaSpeclInstr>) rows;
    return list.size() == 1
    && list.get(0).getId().getAcctId().equals(123L)
    && list.get(0).getId().getOwnConId().equals(777L)
    && list.get(0).getId().getPoaConId().equals(999L)
    && list.get(0).getId().getRoleCd().equals("ROLE1")
    && list.get(0).getId().getSpeclInstrSerNo().equals(5L);
    }));
    }

    @Test
    void patchAccountsRolesRoleCodeNotes_returnsSuccessWhenNoExistingRowsFound() {
    when(acctRolePoaRepository.findById_AcctIdAndId_PoaConIdAndId_RoleCd(123L, 456L, "ROLE1")).thenReturn(List.of());
    when(acctRoleFeatrChgHistRepository.findById_AcctIdAndId_RoleConIdAndId_AcctRoleCd(123L, 456L, "ROLE1")).thenReturn(List.of());
    when(poaSpeclInstrRepository.findById_AcctIdAndId_PoaConIdAndId_RoleCd(123L, 456L, "ROLE1")).thenReturn(List.of());

    List<PatchAccountsRolesRoleCodeNotesRequest> requests = List.of(
    new PatchAccountsRolesRoleCodeNotesRequest("replace", "/ownerContactIdentifier", 777L)
    );

    ResponseEntity<?> response = capstoneTest12ServiceWrapper.patchAccountsRolesRoleCodeNotes("123", "456", "ROLE1", requests);

    assertEquals(200, response.getStatusCodeValue());
    SuccessResponse body = (SuccessResponse) response.getBody();
    assertNotNull(body);
    assertNull(body.getData());
    verify(poaSpeclInstrRepository).deleteAll(List.of());
    verify(poaSpeclInstrRepository).flush();
    verify(acctRoleFeatrChgHistRepository).deleteAll(List.of());
    verify(acctRoleFeatrChgHistRepository).flush();
    verify(acctRolePoaRepository).deleteAll(List.of());
    verify(acctRolePoaRepository).flush();
    verify(acctRolePoaRepository).saveAll(List.of());
    verify(acctRoleFeatrChgHistRepository).saveAll(List.of());
    verify(poaSpeclInstrRepository).saveAll(List.of());
    }

}
