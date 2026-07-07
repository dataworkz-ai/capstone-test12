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
import org.springframework.http.ResponseEntity;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;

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
    void patchAccountsRolesRoleCodeNotes_returnsBadRequestWhenOperationIsNotReplace() {
    List<PatchAccountsRolesRoleCodeNotesRequest> requests = List.of(
    new PatchAccountsRolesRoleCodeNotesRequest("add", "/roleContactIdentifier", Integer.valueOf(123))
    );

    ResponseEntity<?> response = capstoneTest12ServiceWrapper.patchAccountsRolesRoleCodeNotes("1", "2", "ROLE1", requests);

    assertEquals(400, response.getStatusCodeValue());
    assertEquals("Every patch operation must be 'replace'", response.getBody());
    verifyNoInteractions(acctRolePoaRepository, acctRoleFeatrChgHistRepository, poaSpeclInstrRepository);
    }

    @Test
    void patchAccountsRolesRoleCodeNotes_returnsSuccessImmediatelyWhenNoIdentifierChangesRequested() {
    List<PatchAccountsRolesRoleCodeNotesRequest> requests = List.of(
    new PatchAccountsRolesRoleCodeNotesRequest("replace", "/logicalDeleteDate", LocalDate.of(2024, 1, 15))
    );

    ResponseEntity<?> response = capstoneTest12ServiceWrapper.patchAccountsRolesRoleCodeNotes("1", "2", "ROLE1", requests);

    assertEquals(200, response.getStatusCodeValue());
    verifyNoInteractions(acctRolePoaRepository, acctRoleFeatrChgHistRepository, poaSpeclInstrRepository);
    }

    @Test
    void patchAccountsRolesRoleCodeNotes_replacesRowsAcrossAllTablesWhenIdentifiersProvided() {
    AcctRolePoa acctRolePoa = new AcctRolePoa();
    acctRolePoa.setId(new AcctRolePoaId(1L, 20L, 2L, "ROLE1"));
    acctRolePoa.setAcctId(1L);
    acctRolePoa.setOwnConId(20L);
    acctRolePoa.setPoaConId(2L);
    acctRolePoa.setRoleCd("ROLE1");
    acctRolePoa.setPoaTyCd("TYPE1");
    acctRolePoa.setSpeclInstrInd("Y");
    acctRolePoa.setSpringingPoaTrgrEvtCd("EVT");
    acctRolePoa.setSpringingPoaTrgrOthEvtTxt("OTHER");

    AcctRoleFeatrChgHist acctRoleFeatrChgHist = new AcctRoleFeatrChgHist();
    acctRoleFeatrChgHist.setId(new AcctRoleFeatrChgHistId(1L, 2L, "ROLE1", 5L));
    acctRoleFeatrChgHist.setAcctId(1L);
    acctRoleFeatrChgHist.setRoleConId(2L);
    acctRoleFeatrChgHist.setAcctRoleCd("ROLE1");
    acctRoleFeatrChgHist.setChgSerNo(5L);
    acctRoleFeatrChgHist.setOwnConId(20L);
    acctRoleFeatrChgHist.setAcctRoleFeatrChgrsnCd("RSN");
    acctRoleFeatrChgHist.setAcctFeatrChgDocDa(Instant.parse("2024-01-01T00:00:00Z"));

    PoaSpeclInstr poaSpeclInstr = new PoaSpeclInstr();
    poaSpeclInstr.setId(new PoaSpeclInstrId(1L, 20L, 2L, "ROLE1", 7L));
    poaSpeclInstr.setAcctId(1L);
    poaSpeclInstr.setOwnConId(20L);
    poaSpeclInstr.setPoaConId(2L);
    poaSpeclInstr.setRoleCd("ROLE1");
    poaSpeclInstr.setSpeclInstrSerNo(7L);
    poaSpeclInstr.setSpeclInstrTxt("instruction");

    when(acctRolePoaRepository.findAll()).thenReturn(List.of(acctRolePoa));
    when(acctRoleFeatrChgHistRepository.findAll()).thenReturn(List.of(acctRoleFeatrChgHist));
    when(poaSpeclInstrRepository.findAll()).thenReturn(List.of(poaSpeclInstr));

    List<PatchAccountsRolesRoleCodeNotesRequest> requests = List.of(
    new PatchAccountsRolesRoleCodeNotesRequest("replace", "/roleContactIdentifier", Integer.valueOf(99)),
    new PatchAccountsRolesRoleCodeNotesRequest("replace", "/ownerContactIdentifier", Integer.valueOf(88))
    );

    ResponseEntity<?> response = capstoneTest12ServiceWrapper.patchAccountsRolesRoleCodeNotes("1", "2", "ROLE1", requests);

    assertEquals(200, response.getStatusCodeValue());
    verify(acctRolePoaRepository).saveAll(argThat(rows -> {
    List<AcctRolePoa> list = (List<AcctRolePoa>) rows;
    return list.size() == 1
    && list.get(0).getAcctId().equals(1L)
    && list.get(0).getOwnConId().equals(88L)
    && list.get(0).getPoaConId().equals(99L)
    && "ROLE1".equals(list.get(0).getRoleCd())
    && "TYPE1".equals(list.get(0).getPoaTyCd());
    }));
    verify(acctRolePoaRepository).deleteAll(List.of(acctRolePoa));
    verify(acctRoleFeatrChgHistRepository).saveAll(argThat(rows -> {
    List<AcctRoleFeatrChgHist> list = (List<AcctRoleFeatrChgHist>) rows;
    return list.size() == 1
    && list.get(0).getAcctId().equals(1L)
    && list.get(0).getRoleConId().equals(99L)
    && list.get(0).getOwnConId().equals(88L)
    && list.get(0).getChgSerNo().equals(5L)
    && "ROLE1".equals(list.get(0).getAcctRoleCd());
    }));
    verify(acctRoleFeatrChgHistRepository).deleteAll(List.of(acctRoleFeatrChgHist));
    verify(poaSpeclInstrRepository).saveAll(argThat(rows -> {
    List<PoaSpeclInstr> list = (List<PoaSpeclInstr>) rows;
    return list.size() == 1
    && list.get(0).getAcctId().equals(1L)
    && list.get(0).getOwnConId().equals(88L)
    && list.get(0).getPoaConId().equals(99L)
    && list.get(0).getSpeclInstrSerNo().equals(7L)
    && "instruction".equals(list.get(0).getSpeclInstrTxt());
    }));
    verify(poaSpeclInstrRepository).deleteAll(List.of(poaSpeclInstr));
    }

    @Test
    void patchAccountsRolesRoleCodeNotes_returnsSuccessWhenNoRowsExistInAnyTable() {
    when(acctRolePoaRepository.findAll()).thenReturn(List.of());
    when(acctRoleFeatrChgHistRepository.findAll()).thenReturn(List.of());
    when(poaSpeclInstrRepository.findAll()).thenReturn(List.of());

    List<PatchAccountsRolesRoleCodeNotesRequest> requests = List.of(
    new PatchAccountsRolesRoleCodeNotesRequest("replace", "/roleContactIdentifier", Integer.valueOf(99))
    );

    ResponseEntity<?> response = capstoneTest12ServiceWrapper.patchAccountsRolesRoleCodeNotes("1", "2", "ROLE1", requests);

    assertEquals(200, response.getStatusCodeValue());
    verify(acctRolePoaRepository, never()).saveAll(any());
    verify(acctRolePoaRepository, never()).deleteAll(any());
    verify(acctRoleFeatrChgHistRepository, never()).saveAll(any());
    verify(acctRoleFeatrChgHistRepository, never()).deleteAll(any());
    verify(poaSpeclInstrRepository, never()).saveAll(any());
    verify(poaSpeclInstrRepository, never()).deleteAll(any());
    }

}
