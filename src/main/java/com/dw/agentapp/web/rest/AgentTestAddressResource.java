package com.dw.agentapp.web.rest;

import com.dw.agentapp.repository.AgentTestAddressRepository;
import com.dw.agentapp.service.AgentTestAddressService;
import com.dw.agentapp.service.dto.AgentTestAddressDTO;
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
 * REST controller for managing {@link com.dw.agentapp.domain.AgentTestAddress}.
 */
@RestController
@RequestMapping("/api")
public class AgentTestAddressResource {

    private final Logger log = LoggerFactory.getLogger(AgentTestAddressResource.class);

    private static final String ENTITY_NAME = "agentTestAddress";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final AgentTestAddressService agentTestAddressService;

    private final AgentTestAddressRepository agentTestAddressRepository;

    public AgentTestAddressResource(
        AgentTestAddressService agentTestAddressService,
        AgentTestAddressRepository agentTestAddressRepository
    ) {
        this.agentTestAddressService = agentTestAddressService;
        this.agentTestAddressRepository = agentTestAddressRepository;
    }

    /**
     * {@code POST  /agent-test-addresses} : Create a new agentTestAddress.
     *
     * @param agentTestAddressDTO the agentTestAddressDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new agentTestAddressDTO, or with status {@code 400 (Bad Request)} if the agentTestAddress has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/agent-test-addresses")
    public ResponseEntity<AgentTestAddressDTO> createAgentTestAddress(@RequestBody AgentTestAddressDTO agentTestAddressDTO)
        throws URISyntaxException {
        log.debug("REST request to save AgentTestAddress : {}", agentTestAddressDTO);
        if (agentTestAddressDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (agentTestAddressService.findOne(agentTestAddressDTO.getId()).isPresent()) {
            throw new BadRequestAlertException("This agentTestAddress already exists", ENTITY_NAME, "idexists");
        }
        AgentTestAddressDTO result = agentTestAddressService.save(agentTestAddressDTO);
        return ResponseEntity.created(new URI("/api/agent-test-addresses/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /agent-test-addresses} : Updates an existing agentTestAddress.
     *
     * @param agentTestAddressDTO the agentTestAddressDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated agentTestAddressDTO,
     * or with status {@code 400 (Bad Request)} if the agentTestAddressDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the agentTestAddressDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/agent-test-addresses/{id}")
    public ResponseEntity<AgentTestAddressDTO> updateAgentTestAddress(
        @PathVariable Long id,
        @RequestBody AgentTestAddressDTO agentTestAddressDTO
    ) throws URISyntaxException {
        log.debug("REST request to update AgentTestAddress : {}, {}", id, agentTestAddressDTO);
        if (agentTestAddressDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, agentTestAddressDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!agentTestAddressRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }
        AgentTestAddressDTO result = agentTestAddressService.save(agentTestAddressDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, agentTestAddressDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /agent-test-addresses/:id} : Partial updates given fields of an existing agentTestAddress, field will ignore if it is null
     *
     * @param agentTestAddressDTO the agentTestAddressDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated agentTestAddressDTO,
     * or with status {@code 400 (Bad Request)} if the agentTestAddressDTO is not valid,
     * or with status {@code 404 (Not Found)} if the agentTestAddressDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the agentTestAddressDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/agent-test-addresses/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<AgentTestAddressDTO> partialUpdateAgentTestAddress(
        @PathVariable Long id,
        @RequestBody AgentTestAddressDTO agentTestAddressDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update AgentTestAddress partially : {}, {}", id, agentTestAddressDTO);
        if (agentTestAddressDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, agentTestAddressDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!agentTestAddressRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<AgentTestAddressDTO> result = agentTestAddressService.partialUpdate(agentTestAddressDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, agentTestAddressDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /agent-test-addresses} : get all the agentTestAddresses.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of agentTestAddresses in body.
     */
    @GetMapping("/agent-test-addresses")
    public ResponseEntity<List<AgentTestAddressDTO>> getAllAgentTestAddresses(Pageable pageable) {
        log.debug("REST request to get a page of AgentTestAddresses");
        Page<AgentTestAddressDTO> page = agentTestAddressService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /agent-test-addresses/:id} : get the "id" agentTestAddress.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the agentTestAddressDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/agent-test-addresses/{id}")
    public ResponseEntity<AgentTestAddressDTO> getAgentTestAddress(@PathVariable Long id) {
        log.debug("REST request to get AgentTestAddress : {}", id);

        Optional<AgentTestAddressDTO> agentTestAddressDTO = agentTestAddressService.findOne(id);
        return ResponseUtil.wrapOrNotFound(agentTestAddressDTO);
    }

    /**
     * {@code DELETE  /agent-test-addresses/:id} : delete the "id" agentTestAddress.
     *
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/agent-test-addresses/{id}")
    public ResponseEntity<Void> deleteAgentTestAddress(@PathVariable Long id) {
        log.debug("REST request to delete AgentTestAddress : {}", id);
        agentTestAddressService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
