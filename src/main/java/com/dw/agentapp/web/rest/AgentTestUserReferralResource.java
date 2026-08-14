package com.dw.agentapp.web.rest;

import com.dw.agentapp.model.SuccessResponse;
import com.dw.agentapp.repository.AgentTestUserReferralRepository;
import com.dw.agentapp.service.AgentTestUserReferralService;
import com.dw.agentapp.service.dto.AgentTestUserReferralDTO;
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
 * REST controller for managing {@link com.dw.agentapp.domain.AgentTestUserReferral}.
 */
@RestController
@RequestMapping("/api/v1")
public class AgentTestUserReferralResource {

    private final Logger log = LoggerFactory.getLogger(AgentTestUserReferralResource.class);

    private static final String ENTITY_NAME = "agentTestUserReferral";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final AgentTestUserReferralService agentTestUserReferralService;

    private final AgentTestUserReferralRepository agentTestUserReferralRepository;

    public AgentTestUserReferralResource(
        AgentTestUserReferralService agentTestUserReferralService,
        AgentTestUserReferralRepository agentTestUserReferralRepository
    ) {
        this.agentTestUserReferralService = agentTestUserReferralService;
        this.agentTestUserReferralRepository = agentTestUserReferralRepository;
    }

    /**
     * {@code POST  /agent-test-user-referrals} : Create a new agentTestUserReferral.
     *
     * @param agentTestUserReferralDTO the agentTestUserReferralDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new agentTestUserReferralDTO, or with status {@code 400 (Bad Request)} if the agentTestUserReferral has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping(
        value = "/agent-test-user-referrals",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<SuccessResponse<AgentTestUserReferralDTO>> createAgentTestUserReferral(
        @Valid @RequestBody AgentTestUserReferralDTO agentTestUserReferralDTO
    ) throws URISyntaxException {
        log.debug("REST request to save AgentTestUserReferral : {}", agentTestUserReferralDTO);
        if (agentTestUserReferralDTO.getReferrerId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (agentTestUserReferralService.findOne(agentTestUserReferralDTO.getReferrerId()).isPresent()) {
            throw new BadRequestAlertException("This agentTestUserReferral already exists", ENTITY_NAME, "idexists");
        }
        AgentTestUserReferralDTO result = agentTestUserReferralService.save(agentTestUserReferralDTO);
        return ResponseEntity.created(new URI("/api/v1/agent-test-user-referrals/" + result.getReferrerId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getReferrerId().toString()))
            .body(SuccessResponse.of(result));
    }

    /**
     * {@code PUT  /agent-test-user-referrals} : Updates an existing agentTestUserReferral.
     *
     * @param agentTestUserReferralDTO the agentTestUserReferralDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated agentTestUserReferralDTO,
     * or with status {@code 400 (Bad Request)} if the agentTestUserReferralDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the agentTestUserReferralDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping(
        value = "/agent-test-user-referrals/{id}",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<SuccessResponse<AgentTestUserReferralDTO>> updateAgentTestUserReferral(
        @PathVariable Long id,
        @Valid @RequestBody AgentTestUserReferralDTO agentTestUserReferralDTO
    ) throws URISyntaxException {
        log.debug("REST request to update AgentTestUserReferral : {}, {}", id, agentTestUserReferralDTO);
        if (agentTestUserReferralDTO.getReferrerId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, agentTestUserReferralDTO.getReferrerId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!agentTestUserReferralRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }
        AgentTestUserReferralDTO result = agentTestUserReferralService.save(agentTestUserReferralDTO);
        return ResponseEntity.ok()
            .headers(
                HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, agentTestUserReferralDTO.getReferrerId().toString())
            )
            .body(SuccessResponse.of(result));
    }

    /**
     * {@code GET  /agent-test-user-referrals} : get all the agentTestUserReferrals.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of agentTestUserReferrals in body.
     */
    @GetMapping(value = "/agent-test-user-referrals", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessResponse<List<AgentTestUserReferralDTO>>> getAllAgentTestUserReferrals(Pageable pageable) {
        log.debug("REST request to get a page of AgentTestUserReferrals");
        Page<AgentTestUserReferralDTO> page = agentTestUserReferralService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(SuccessResponse.of(page.getContent()));
    }

    /**
     * {@code GET  /agent-test-user-referrals/:id} : get the "id" agentTestUserReferral.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the agentTestUserReferralDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping(value = "/agent-test-user-referrals/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessResponse<AgentTestUserReferralDTO>> getAgentTestUserReferral(@PathVariable Long id) {
        log.debug("REST request to get AgentTestUserReferral : {}", id);

        Optional<AgentTestUserReferralDTO> agentTestUserReferralDTO = agentTestUserReferralService.findOne(id);
        return agentTestUserReferralDTO
            .map(value -> ResponseEntity.ok(SuccessResponse.of(value)))
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "AgentTestUserReferral not found"));
    }
}
