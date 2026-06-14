package com.dw.agentapp.web.rest;

import com.dw.agentapp.repository.AgentTestUserReferralRepository;
import com.dw.agentapp.service.AgentTestUserReferralService;
import com.dw.agentapp.service.dto.AgentTestUserReferralDTO;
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
 * REST controller for managing {@link com.dw.agentapp.domain.AgentTestUserReferral}.
 */
@RestController
@RequestMapping("/api")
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
    @PostMapping("/agent-test-user-referrals")
    public ResponseEntity<AgentTestUserReferralDTO> createAgentTestUserReferral(
        @RequestBody AgentTestUserReferralDTO agentTestUserReferralDTO
    ) throws URISyntaxException {
        log.debug("REST request to save AgentTestUserReferral : {}", agentTestUserReferralDTO);
        if (agentTestUserReferralDTO.getReferrerId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (agentTestUserReferralService.findOne(agentTestUserReferralDTO.getReferrerId()).isPresent()) {
            throw new BadRequestAlertException("This agentTestUserReferral already exists", ENTITY_NAME, "idexists");
        }
        AgentTestUserReferralDTO result = agentTestUserReferralService.save(agentTestUserReferralDTO);
        return ResponseEntity.created(new URI("/api/agent-test-user-referrals/" + result.getReferrerId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getReferrerId().toString()))
            .body(result);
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
    @PutMapping("/agent-test-user-referrals/{id}")
    public ResponseEntity<AgentTestUserReferralDTO> updateAgentTestUserReferral(
        @PathVariable Long id,
        @RequestBody AgentTestUserReferralDTO agentTestUserReferralDTO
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
            .body(result);
    }

    /**
     * {@code PATCH  /agent-test-user-referrals/:referrerId} : Partial updates given fields of an existing agentTestUserReferral, field will ignore if it is null
     *
     * @param agentTestUserReferralDTO the agentTestUserReferralDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated agentTestUserReferralDTO,
     * or with status {@code 400 (Bad Request)} if the agentTestUserReferralDTO is not valid,
     * or with status {@code 404 (Not Found)} if the agentTestUserReferralDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the agentTestUserReferralDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/agent-test-user-referrals/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<AgentTestUserReferralDTO> partialUpdateAgentTestUserReferral(
        @PathVariable Long id,
        @RequestBody AgentTestUserReferralDTO agentTestUserReferralDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update AgentTestUserReferral partially : {}, {}", id, agentTestUserReferralDTO);
        if (agentTestUserReferralDTO.getReferrerId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, agentTestUserReferralDTO.getReferrerId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!agentTestUserReferralRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<AgentTestUserReferralDTO> result = agentTestUserReferralService.partialUpdate(agentTestUserReferralDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, agentTestUserReferralDTO.getReferrerId().toString())
        );
    }

    /**
     * {@code GET  /agent-test-user-referrals} : get all the agentTestUserReferrals.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of agentTestUserReferrals in body.
     */
    @GetMapping("/agent-test-user-referrals")
    public ResponseEntity<List<AgentTestUserReferralDTO>> getAllAgentTestUserReferrals(Pageable pageable) {
        log.debug("REST request to get a page of AgentTestUserReferrals");
        Page<AgentTestUserReferralDTO> page = agentTestUserReferralService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /agent-test-user-referrals/:id} : get the "id" agentTestUserReferral.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the agentTestUserReferralDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/agent-test-user-referrals/{id}")
    public ResponseEntity<AgentTestUserReferralDTO> getAgentTestUserReferral(@PathVariable Long id) {
        log.debug("REST request to get AgentTestUserReferral : {}", id);

        Optional<AgentTestUserReferralDTO> agentTestUserReferralDTO = agentTestUserReferralService.findOne(id);
        return ResponseUtil.wrapOrNotFound(agentTestUserReferralDTO);
    }

    /**
     * {@code DELETE  /agent-test-user-referrals/:id} : delete the "id" agentTestUserReferral.
     *
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/agent-test-user-referrals/{id}")
    public ResponseEntity<Void> deleteAgentTestUserReferral(@PathVariable Long id) {
        log.debug("REST request to delete AgentTestUserReferral : {}", id);
        agentTestUserReferralService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
