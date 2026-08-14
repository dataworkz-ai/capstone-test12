package com.dw.agentapp.web.rest;

import com.dw.agentapp.model.SuccessResponse;
import com.dw.agentapp.repository.AgentTestAccountRepository;
import com.dw.agentapp.service.AgentTestAccountService;
import com.dw.agentapp.service.dto.AgentTestAccountDTO;
import com.dw.agentapp.errors.BadRequestAlertException;
import jakarta.validation.Valid;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;

/**
 * REST controller for managing {@link com.dw.agentapp.domain.AgentTestAccount}.
 */
@RestController
@RequestMapping("/api/v1")
public class AgentTestAccountResource {

    private final Logger log = LoggerFactory.getLogger(AgentTestAccountResource.class);

    private static final String ENTITY_NAME = "agentTestAccount";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final AgentTestAccountService agentTestAccountService;

    private final AgentTestAccountRepository agentTestAccountRepository;

    public AgentTestAccountResource(
        AgentTestAccountService agentTestAccountService,
        AgentTestAccountRepository agentTestAccountRepository
    ) {
        this.agentTestAccountService = agentTestAccountService;
        this.agentTestAccountRepository = agentTestAccountRepository;
    }

    /**
     * {@code POST  /agent-test-accounts} : Create a new agentTestAccount.
     *
     * @param agentTestAccountDTO the agentTestAccountDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new agentTestAccountDTO, or with status {@code 400 (Bad Request)} if the agentTestAccount has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping(value = "/agent-test-accounts", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessResponse<AgentTestAccountDTO>> createAgentTestAccount(
        @Valid @RequestBody AgentTestAccountDTO agentTestAccountDTO
    ) throws URISyntaxException {
        log.debug("REST request to save AgentTestAccount : {}", agentTestAccountDTO);
        if (agentTestAccountDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (agentTestAccountService.findOne(agentTestAccountDTO.getId()).isPresent()) {
            throw new BadRequestAlertException("This agentTestAccount already exists", ENTITY_NAME, "idexists");
        }
        AgentTestAccountDTO result = agentTestAccountService.save(agentTestAccountDTO);
        return ResponseEntity.created(new URI("/api/v1/agent-test-accounts/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(SuccessResponse.of(result));
    }

    /**
     * {@code GET  /agent-test-accounts} : get all the agentTestAccounts.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of agentTestAccounts in body.
     */
    @GetMapping(value = "/agent-test-accounts", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessResponse<List<AgentTestAccountDTO>>> getAllAgentTestAccounts(Pageable pageable) {
        log.debug("REST request to get a page of AgentTestAccounts");
        Page<AgentTestAccountDTO> page = agentTestAccountService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(SuccessResponse.of(page.getContent()));
    }
}
