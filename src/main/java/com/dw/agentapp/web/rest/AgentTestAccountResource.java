package com.dw.agentapp.web.rest;

import com.dw.agentapp.repository.AgentTestAccountRepository;
import com.dw.agentapp.service.AgentTestAccountService;
import com.dw.agentapp.service.dto.AgentTestAccountDTO;
import com.dw.agentapp.web.rest.errors.BadRequestAlertException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.dw.agentapp.domain.AgentTestAccount}.
 */
@RestController
@RequestMapping("/api")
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
    @PostMapping("/agent-test-accounts")
    public ResponseEntity<AgentTestAccountDTO> createAgentTestAccount(@RequestBody AgentTestAccountDTO agentTestAccountDTO)
        throws URISyntaxException {
        log.debug("REST request to save AgentTestAccount : {}", agentTestAccountDTO);
        if (agentTestAccountDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (agentTestAccountService.findOne(agentTestAccountDTO.getId()).isPresent()) {
            throw new BadRequestAlertException("This agentTestAccount already exists", ENTITY_NAME, "idexists");
        }
        AgentTestAccountDTO result = agentTestAccountService.save(agentTestAccountDTO);
        return ResponseEntity.created(new URI("/api/agent-test-accounts/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /agent-test-accounts} : Updates an existing agentTestAccount.
     *
     * @param agentTestAccountDTO the agentTestAccountDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated agentTestAccountDTO,
     * or with status {@code 400 (Bad Request)} if the agentTestAccountDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the agentTestAccountDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/agent-test-accounts/{id}")
    public ResponseEntity<AgentTestAccountDTO> updateAgentTestAccount(
        @PathVariable Long id,
        @RequestBody AgentTestAccountDTO agentTestAccountDTO
    ) throws URISyntaxException {
        log.debug("REST request to update AgentTestAccount : {}, {}", id, agentTestAccountDTO);
        if (agentTestAccountDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, agentTestAccountDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!agentTestAccountRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }
        AgentTestAccountDTO result = agentTestAccountService.save(agentTestAccountDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, agentTestAccountDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /agent-test-accounts/:id} : Partial updates given fields of an existing agentTestAccount, field will ignore if it is null
     *
     * @param agentTestAccountDTO the agentTestAccountDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated agentTestAccountDTO,
     * or with status {@code 400 (Bad Request)} if the agentTestAccountDTO is not valid,
     * or with status {@code 404 (Not Found)} if the agentTestAccountDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the agentTestAccountDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/agent-test-accounts/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<AgentTestAccountDTO> partialUpdateAgentTestAccount(
        @PathVariable Long id,
        @RequestBody AgentTestAccountDTO agentTestAccountDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update AgentTestAccount partially : {}, {}", id, agentTestAccountDTO);
        if (agentTestAccountDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, agentTestAccountDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!agentTestAccountRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<AgentTestAccountDTO> result = agentTestAccountService.partialUpdate(agentTestAccountDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, agentTestAccountDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /agent-test-accounts} : get all the agentTestAccounts.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of agentTestAccounts in body.
     */
    @GetMapping("/agent-test-accounts")
    public ResponseEntity<List<AgentTestAccountDTO>> getAllAgentTestAccounts(Pageable pageable) {
        log.debug("REST request to get a page of AgentTestAccounts");
        Page<AgentTestAccountDTO> page = agentTestAccountService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /agent-test-accounts/:id} : get the "id" agentTestAccount.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the agentTestAccountDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/agent-test-accounts/{id}")
    public ResponseEntity<AgentTestAccountDTO> getAgentTestAccount(@PathVariable Long id) {
        log.debug("REST request to get AgentTestAccount : {}", id);

        Optional<AgentTestAccountDTO> agentTestAccountDTO = agentTestAccountService.findOne(id);
        return ResponseUtil.wrapOrNotFound(agentTestAccountDTO);
    }

    /**
     * {@code DELETE  /agent-test-accounts/:id} : delete the "id" agentTestAccount.
     *
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/agent-test-accounts/{id}")
    public ResponseEntity<Void> deleteAgentTestAccount(@PathVariable Long id) {
        log.debug("REST request to delete AgentTestAccount : {}", id);
        agentTestAccountService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
