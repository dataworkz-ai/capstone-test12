package com.dw.agentapp.web.rest;

import com.dw.agentapp.model.SuccessResponse;
import com.dw.agentapp.repository.AgentTestAccountsRepository;
import com.dw.agentapp.service.AgentTestAccountsService;
import com.dw.agentapp.service.dto.AgentTestAccountsDTO;
import com.dw.agentapp.errors.BadRequestAlertException;
import jakarta.validation.Valid;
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
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;

/**
 * REST controller for managing {@link com.dw.agentapp.domain.AgentTestAccounts}.
 */
@RestController
@RequestMapping("/api/v1")
public class AgentTestAccountsResource {

    private final Logger log = LoggerFactory.getLogger(AgentTestAccountsResource.class);

    private static final String ENTITY_NAME = "agentTestAccounts";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final AgentTestAccountsService agentTestAccountsService;

    private final AgentTestAccountsRepository agentTestAccountsRepository;

    public AgentTestAccountsResource(
        AgentTestAccountsService agentTestAccountsService,
        AgentTestAccountsRepository agentTestAccountsRepository
    ) {
        this.agentTestAccountsService = agentTestAccountsService;
        this.agentTestAccountsRepository = agentTestAccountsRepository;
    }

    /**
     * {@code POST  /agent-test-accounts} : Create a new agentTestAccounts.
     *
     * @param agentTestAccountsDTO the agentTestAccountsDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new agentTestAccountsDTO, or with status {@code 400 (Bad Request)} if the agentTestAccounts has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping(value = "/agent-test-accounts", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessResponse<AgentTestAccountsDTO>> createAgentTestAccounts(
        @Valid @RequestBody AgentTestAccountsDTO agentTestAccountsDTO
    ) throws URISyntaxException {
        log.debug("REST request to save AgentTestAccounts : {}", agentTestAccountsDTO);
        if (agentTestAccountsDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (agentTestAccountsService.findOne(agentTestAccountsDTO.getId()).isPresent()) {
            throw new BadRequestAlertException("This agentTestAccounts already exists", ENTITY_NAME, "idexists");
        }
        AgentTestAccountsDTO result = agentTestAccountsService.save(agentTestAccountsDTO);
        return ResponseEntity.created(new URI("/api/v1/agent-test-accounts/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(SuccessResponse.of(result));
    }

    /**
     * {@code PUT  /agent-test-accounts} : Updates an existing agentTestAccounts.
     *
     * @param agentTestAccountsDTO the agentTestAccountsDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated agentTestAccountsDTO,
     * or with status {@code 400 (Bad Request)} if the agentTestAccountsDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the agentTestAccountsDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping(
        value = "/agent-test-accounts/{id}",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<SuccessResponse<AgentTestAccountsDTO>> updateAgentTestAccounts(
        @PathVariable Long id,
        @Valid @RequestBody AgentTestAccountsDTO agentTestAccountsDTO
    ) throws URISyntaxException {
        log.debug("REST request to update AgentTestAccounts : {}, {}", id, agentTestAccountsDTO);
        if (agentTestAccountsDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, agentTestAccountsDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!agentTestAccountsRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }
        AgentTestAccountsDTO result = agentTestAccountsService.save(agentTestAccountsDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, agentTestAccountsDTO.getId().toString()))
            .body(SuccessResponse.of(result));
    }

    /**
     * {@code PATCH  /agent-test-accounts/:id} : Partial updates given fields of an existing agentTestAccounts, field will ignore if it is null
     *
     * @param agentTestAccountsDTO the agentTestAccountsDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated agentTestAccountsDTO,
     * or with status {@code 400 (Bad Request)} if the agentTestAccountsDTO is not valid,
     * or with status {@code 404 (Not Found)} if the agentTestAccountsDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the agentTestAccountsDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(
        value = "/agent-test-accounts/{id}",
        consumes = "application/merge-patch+json",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<SuccessResponse<AgentTestAccountsDTO>> partialUpdateAgentTestAccounts(
        @PathVariable Long id,
        @RequestBody AgentTestAccountsDTO agentTestAccountsDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update AgentTestAccounts partially : {}, {}", id, agentTestAccountsDTO);
        if (agentTestAccountsDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, agentTestAccountsDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!agentTestAccountsRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<AgentTestAccountsDTO> result = agentTestAccountsService.partialUpdate(agentTestAccountsDTO);

        return result
            .map(value ->
                ResponseEntity.ok()
                    .headers(
                        HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, agentTestAccountsDTO.getId().toString())
                    )
                    .body(SuccessResponse.of(value))
            )
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "AgentTestAccounts not found"));
    }

    /**
     * {@code GET  /agent-test-accounts} : get all the agentTestAccounts.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of agentTestAccounts in body.
     */
    @GetMapping(value = "/agent-test-accounts", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessResponse<List<AgentTestAccountsDTO>>> getAllAgentTestAccounts(Pageable pageable) {
        log.debug("REST request to get a page of AgentTestAccounts");
        Page<AgentTestAccountsDTO> page = agentTestAccountsService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(SuccessResponse.of(page.getContent()));
    }

    /**
     * {@code GET  /agent-test-accounts/:id} : get the "id" agentTestAccounts.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the agentTestAccountsDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping(value = "/agent-test-accounts/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessResponse<AgentTestAccountsDTO>> getAgentTestAccounts(@PathVariable Long id) {
        log.debug("REST request to get AgentTestAccounts : {}", id);

        Optional<AgentTestAccountsDTO> agentTestAccountsDTO = agentTestAccountsService.findOne(id);
        return agentTestAccountsDTO
            .map(value -> ResponseEntity.ok(SuccessResponse.of(value)))
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "AgentTestAccounts not found"));
    }

    /**
     * {@code DELETE  /agent-test-accounts/:id} : delete the "id" agentTestAccounts.
     *
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/agent-test-accounts/{id}")
    public ResponseEntity<Void> deleteAgentTestAccounts(@PathVariable Long id) {
        log.debug("REST request to delete AgentTestAccounts : {}", id);
        agentTestAccountsService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
