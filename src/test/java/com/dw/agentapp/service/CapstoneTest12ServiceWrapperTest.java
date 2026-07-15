package com.dw.agentapp.service;

import com.dw.agentapp.repository.AcctRolePoaRepository;
import com.dw.agentapp.domain.AcctRolePoa;
import com.dw.agentapp.domain.AcctRolePoaId;
import com.dw.agentapp.model.PatchAccountsRolesOwnerRoleCodePoaReviewRequest;
import java.time.LocalDate;
import java.util.Map;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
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
    private AcctRolePoaRepository acctRolePoaRepository;

    @InjectMocks
    private CapstoneTest12ServiceWrapper capstoneTest12ServiceWrapper;

    @Test
    void patchAccountsRolesOwnerRoleCodePoaReview_returnsOkWhenApprovedAndRecordExists() {
    PatchAccountsRolesOwnerRoleCodePoaReviewRequest request = new PatchAccountsRolesOwnerRoleCodePoaReviewRequest("APPROVED", LocalDate.now().plusDays(5).toString(), null, null);
    AcctRolePoa entity = new AcctRolePoa();
    entity.setId(new AcctRolePoaId(1L, 3L, 2L, "ROLE1"));
    entity.setAcctId(1L);
    entity.setOwnConId(3L);
    entity.setPoaConId(2L);
    entity.setRoleCd("ROLE1");
    entity.setPoaTyCd("TYPE1");
    entity.setSpeclInstrInd("N");
    entity.setSpringingPoaTrgrEvtCd("EVT");
    entity.setSpringingPoaTrgrOthEvtTxt("TXT");
    when(acctRolePoaRepository.findById(any(AcctRolePoaId.class))).thenReturn(Optional.of(entity));
    when(acctRolePoaRepository.save(any(AcctRolePoa.class))).thenAnswer(invocation -> invocation.getArgument(0));

    ResponseEntity<?> response = capstoneTest12ServiceWrapper.patchAccountsRolesOwnerRoleCodePoaReview("1", "2", "3", "ROLE1", request);

    assertEquals(200, response.getStatusCodeValue());
    SuccessResponse body = (SuccessResponse) response.getBody();
    Map<?, ?> data = (Map<?, ?>) body.getData();
    assertEquals("APPROVED", data.get("reviewOutcome"));
    assertEquals(request.nextReviewDueDate(), data.get("nextReviewDueDate"));
    assertEquals(1L, data.get("acctId"));
    assertEquals(3L, data.get("ownConId"));
    assertEquals(2L, data.get("poaConId"));
    assertEquals("ROLE1", data.get("roleCd"));
    verify(acctRolePoaRepository).save(any(AcctRolePoa.class));
    }

    @Test
    void patchAccountsRolesOwnerRoleCodePoaReview_returnsBadRequestWhenApprovedMissingNextReviewDueDate() {
    PatchAccountsRolesOwnerRoleCodePoaReviewRequest request = new PatchAccountsRolesOwnerRoleCodePoaReviewRequest("APPROVED", null, null, null);

    ResponseEntity<?> response = capstoneTest12ServiceWrapper.patchAccountsRolesOwnerRoleCodePoaReview("1", "2", "3", "ROLE1", request);

    assertEquals(400, response.getStatusCodeValue());
    ErrorResponse body = (ErrorResponse) response.getBody();
    assertEquals("VALIDATION_ERROR", body.getCode());
    verify(acctRolePoaRepository, never()).findById(any(AcctRolePoaId.class));
    }

    @Test
    void patchAccountsRolesOwnerRoleCodePoaReview_returnsNotFoundWhenRecordMissing() {
    PatchAccountsRolesOwnerRoleCodePoaReviewRequest request = new PatchAccountsRolesOwnerRoleCodePoaReviewRequest("REJECTED", null, "REASON1", null);
    when(acctRolePoaRepository.findById(any(AcctRolePoaId.class))).thenReturn(Optional.empty());

    ResponseEntity<?> response = capstoneTest12ServiceWrapper.patchAccountsRolesOwnerRoleCodePoaReview("1", "2", "3", "ROLE1", request);

    assertEquals(404, response.getStatusCodeValue());
    ErrorResponse body = (ErrorResponse) response.getBody();
    assertEquals("ACCT_ROLE_POA_NOT_FOUND", body.getCode());
    }

    @Test
    void patchAccountsRolesOwnerRoleCodePoaReview_returnsBadRequestWhenEscalatedHasForbiddenNextReviewDueDate() {
    PatchAccountsRolesOwnerRoleCodePoaReviewRequest request = new PatchAccountsRolesOwnerRoleCodePoaReviewRequest("ESCALATED", LocalDate.now().plusDays(3).toString(), null, "USER123");

    ResponseEntity<?> response = capstoneTest12ServiceWrapper.patchAccountsRolesOwnerRoleCodePoaReview("1", "2", "3", "ROLE1", request);

    assertEquals(400, response.getStatusCodeValue());
    ErrorResponse body = (ErrorResponse) response.getBody();
    assertEquals("VALIDATION_ERROR", body.getCode());
    verify(acctRolePoaRepository, never()).findById(any(AcctRolePoaId.class));
    }

}
