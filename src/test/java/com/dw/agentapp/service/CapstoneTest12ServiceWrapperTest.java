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
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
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
    assertNull(body.getData());
    verifyNoInteractions(acctRolePoaRepository, acctRoleFeatrChgHistRepository, poaSpeclInstrRepository);
    }

    @Test
    void patchAccountsRolesRoleCodeNotes_throwsValidationErrorWhenOperationIsNotReplace() {
    List<PatchAccountsRolesRoleCodeNotesRequest> requests = List.of(
    new PatchAccountsRolesRoleCodeNotesRequest("add", "/roleContactIdentifier", 789L)
    );

    ApiException ex = assertThrows(ApiException.class, () ->
    capstoneTest12ServiceWrapper.patchAccountsRolesRoleCodeNotes("123", "456", "ROLE1", requests)
    );

    assertEquals(400, ex.getStatus());
    assertEquals("VALIDATION_ERROR", ex.getCode());
    verifyNoInteractions(acctRolePoaRepository, acctRoleFeatrChgHistRepository, poaSpeclInstrRepository);
    }

    @Test
    void patchAccountsRolesRoleCodeNotes_replacesRowsAcrossAllTablesWhenIdentifiersProvided() {
    AcctRolePoa existingAcctRolePoa = new AcctRolePoa();
    existingAcctRolePoa.setId(new AcctRolePoaId(123L, 111L, 456L, "ROLE1"));
    existingAcctRolePoa.setAcctId(123L);
    existingAcctRolePoa.setOwnConId(111L);
    existingAcctRolePoa.setPoaConId(456L);
    existingAcctRolePoa.setRoleCd("ROLE1");
    existingAcctRolePoa.setPoaTyCd("TYPE1");
    existingAcctRolePoa.setSpeclInstrInd("Y");
    existingAcctRolePoa.setSpringingPoaTrgrEvtCd("EVT1");
    existingAcctRolePoa.setSpringingPoaTrgrOthEvtTxt("OTHER");

    AcctRoleFeatrChgHist existingHist = new AcctRoleFeatrChgHist();
    existingHist.setId(new AcctRoleFeatrChgHistId(123L, 456L, "ROLE1", 1L));
    existingHist.setAcctId(123L);
    existingHist.setRoleConId(456L);
    existingHist.setAcctRoleCd("ROLE1");
    existingHist.setChgSerNo(1L);
    existingHist.setAcctRoleFeatrChgrsnCd("RSN1");
    existingHist.setAcctFeatrChgDocDa(Instant.parse("2024-01-01T00:00:00Z"));
    existingHist.setOwnConId(111L);

    PoaSpeclInstr existingInstr = new PoaSpeclInstr();
    existingInstr.setId(new PoaSpeclInstrId(123L, 111L, 456L, "ROLE1", 2L));
    existingInstr.setAcctId(123L);
    existingInstr.setOwnConId(111L);
    existingInstr.setPoaConId(456L);
    existingInstr.setRoleCd("ROLE1");
    existingInstr.setSpeclInstrSerNo(2L);
    existingInstr.setSpeclInstrTxt("instruction");

    when(acctRolePoaRepository.findByAcctIdAndPoaConIdAndRoleCd(123L, 456L, "ROLE1")).thenReturn(List.of(existingAcctRolePoa));
    when(acctRoleFeatrChgHistRepository.findByAcctIdAndRoleConIdAndAcctRoleCd(123L, 456L, "ROLE1")).thenReturn(List.of(existingHist));
    when(poaSpeclInstrRepository.findByAcctIdAndPoaConIdAndRoleCd(123L, 456L, "ROLE1")).thenReturn(List.of(existingInstr));

    List<PatchAccountsRolesRoleCodeNotesRequest> requests = List.of(
    new PatchAccountsRolesRoleCodeNotesRequest("replace", "/roleContactIdentifier", 789L),
    new PatchAccountsRolesRoleCodeNotesRequest("replace", "/ownerContactIdentifier", 222L)
    );

    ResponseEntity<?> response = capstoneTest12ServiceWrapper.patchAccountsRolesRoleCodeNotes("123", "456", "ROLE1", requests);

    assertEquals(200, response.getStatusCodeValue());
    SuccessResponse body = (SuccessResponse) response.getBody();
    assertNull(body.getData());

    verify(poaSpeclInstrRepository).deleteAll(List.of(existingInstr));
    verify(acctRoleFeatrChgHistRepository).deleteAll(List.of(existingHist));
    verify(acctRolePoaRepository).deleteAll(List.of(existingAcctRolePoa));
    verify(poaSpeclInstrRepository).flush();
    verify(acctRoleFeatrChgHistRepository).flush();
    verify(acctRolePoaRepository).flush();

    verify(acctRolePoaRepository).saveAll(argThat(rows -> {
    List<AcctRolePoa> list = (List<AcctRolePoa>) rows;
    return list.size() == 1
    && list.get(0).getId().getAcctId().equals(123L)
    && list.get(0).getId().getOwnConId().equals(222L)
    && list.get(0).getId().getPoaConId().equals(789L)
    && list.get(0).getId().getRoleCd().equals("ROLE1")
    && "TYPE1".equals(list.get(0).getPoaTyCd());
    }));
    verify(acctRoleFeatrChgHistRepository).saveAll(argThat(rows -> {
    List<AcctRoleFeatrChgHist> list = (List<AcctRoleFeatrChgHist>) rows;
    return list.size() == 1
    && list.get(0).getId().getAcctId().equals(123L)
    && list.get(0).getId().getRoleConId().equals(789L)
    && list.get(0).getId().getAcctRoleCd().equals("ROLE1")
    && list.get(0).getId().getChgSerNo().equals(1L)
    && list.get(0).getOwnConId().equals(222L);
    }));
    verify(poaSpeclInstrRepository).saveAll(argThat(rows -> {
    List<PoaSpeclInstr> list = (List<PoaSpeclInstr>) rows;
    return list.size() == 1
    && list.get(0).getId().getAcctId().equals(123L)
    && list.get(0).getId().getOwnConId().equals(222L)
    && list.get(0).getId().getPoaConId().equals(789L)
    && list.get(0).getId().getRoleCd().equals("ROLE1")
    && list.get(0).getId().getSpeclInstrSerNo().equals(2L)
    && "instruction".equals(list.get(0).getSpeclInstrTxt());
    }));
    }

    @Test
    void patchAccountsRolesRoleCodeNotes_throwsValidationErrorWhenLogicalDeleteDateIsInvalid() {
    List<PatchAccountsRolesRoleCodeNotesRequest> requests = List.of(
    new PatchAccountsRolesRoleCodeNotesRequest("replace", "/logicalDeleteDate", "2024-99-99")
    );

    ApiException ex = assertThrows(ApiException.class, () ->
    capstoneTest12ServiceWrapper.patchAccountsRolesRoleCodeNotes("123", "456", "ROLE1", requests)
    );

    assertEquals(400, ex.getStatus());
    assertEquals("VALIDATION_ERROR", ex.getCode());
    verifyNoInteractions(acctRolePoaRepository, acctRoleFeatrChgHistRepository, poaSpeclInstrRepository);
    }

}
