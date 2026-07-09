package com.dw.agentapp.web.rest;

import com.dw.agentapp.service.CapstoneTest12ServiceWrapper;
import com.dw.agentapp.model.PatchAccountsRolesRoleCodeNotesRequest;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.util.List;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * Custom REST controller for endpoints declared via additional_attribute.endpoints
 * (endpointType: "custom"). Each method delegates to a service wrapper shared by every
 * endpoint that operates on the same set of entities.
 */
@RestController
@RequestMapping("/api/v1")
@Validated
public class CapstoneTest12Resource {

    private final CapstoneTest12ServiceWrapper capstoneTest12ServiceWrapper;

    public CapstoneTest12Resource(
        CapstoneTest12ServiceWrapper capstoneTest12ServiceWrapper
    ) {
        this.capstoneTest12ServiceWrapper = capstoneTest12ServiceWrapper;
    }

    /**
     * {@code PATCH /accounts/{accountIdentifier}/roles/{roleContactIdentifier}/role-code/{roleCode}/notes}
     */
    @PatchMapping(value = "/accounts/{accountIdentifier}/roles/{roleContactIdentifier}/role-code/{roleCode}/notes", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> patchAccountsRolesRoleCodeNotes(
        @Pattern(regexp = "^[1-9][0-9]{0,14}$") @PathVariable String accountIdentifier,
        @Pattern(regexp = "^[1-9][0-9]{0,10}$") @PathVariable String roleContactIdentifier,
        @Pattern(regexp = "^[A-Z]{2}$") @PathVariable String roleCode,
        @Valid @RequestBody List<PatchAccountsRolesRoleCodeNotesRequest> requests
    ) {
        return capstoneTest12ServiceWrapper.patchAccountsRolesRoleCodeNotes(accountIdentifier, roleContactIdentifier, roleCode, requests);
    }

}
