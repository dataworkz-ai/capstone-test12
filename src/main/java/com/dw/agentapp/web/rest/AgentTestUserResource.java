package com.dw.agentapp.web.rest;

import com.dw.agentapp.repository.AgentTestUserRepository;
import com.dw.agentapp.service.AgentTestUserService;
import com.dw.agentapp.service.dto.AgentTestUserDTO;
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
 * REST controller for managing {@link com.dw.agentapp.domain.AgentTestUser}.
 */
@RestController
@RequestMapping("/api")
public class AgentTestUserResource {

    private final Logger log = LoggerFactory.getLogger(AgentTestUserResource.class);

    private static final String ENTITY_NAME = "agentTestUser";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final AgentTestUserService agentTestUserService;

    private final AgentTestUserRepository agentTestUserRepository;

    public AgentTestUserResource(AgentTestUserService agentTestUserService, AgentTestUserRepository agentTestUserRepository) {
        this.agentTestUserService = agentTestUserService;
        this.agentTestUserRepository = agentTestUserRepository;
    }

    /**
     * {@code POST  /agent-test-users} : Create a new agentTestUser.
     *
     * @param agentTestUserDTO the agentTestUserDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new agentTestUserDTO, or with status {@code 400 (Bad Request)} if the agentTestUser has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/agent-test-users")
    public ResponseEntity<AgentTestUserDTO> createAgentTestUser(@RequestBody AgentTestUserDTO agentTestUserDTO) throws URISyntaxException {
        log.debug("REST request to save AgentTestUser : {}", agentTestUserDTO);
        if (agentTestUserDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (agentTestUserService.findOne(agentTestUserDTO.getId()).isPresent()) {
            throw new BadRequestAlertException("This agentTestUser already exists", ENTITY_NAME, "idexists");
        }
        AgentTestUserDTO result = agentTestUserService.save(agentTestUserDTO);
        return ResponseEntity.created(new URI("/api/agent-test-users/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /agent-test-users} : Updates an existing agentTestUser.
     *
     * @param agentTestUserDTO the agentTestUserDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated agentTestUserDTO,
     * or with status {@code 400 (Bad Request)} if the agentTestUserDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the agentTestUserDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/agent-test-users/{id}")
    public ResponseEntity<AgentTestUserDTO> updateAgentTestUser(@PathVariable Long id, @RequestBody AgentTestUserDTO agentTestUserDTO)
        throws URISyntaxException {
        log.debug("REST request to update AgentTestUser : {}, {}", id, agentTestUserDTO);
        if (agentTestUserDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, agentTestUserDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!agentTestUserRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }
        AgentTestUserDTO result = agentTestUserService.save(agentTestUserDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, agentTestUserDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /agent-test-users/:id} : Partial updates given fields of an existing agentTestUser, field will ignore if it is null
     *
     * @param agentTestUserDTO the agentTestUserDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated agentTestUserDTO,
     * or with status {@code 400 (Bad Request)} if the agentTestUserDTO is not valid,
     * or with status {@code 404 (Not Found)} if the agentTestUserDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the agentTestUserDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/agent-test-users/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<AgentTestUserDTO> partialUpdateAgentTestUser(
        @PathVariable Long id,
        @RequestBody AgentTestUserDTO agentTestUserDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update AgentTestUser partially : {}, {}", id, agentTestUserDTO);
        if (agentTestUserDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, agentTestUserDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!agentTestUserRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<AgentTestUserDTO> result = agentTestUserService.partialUpdate(agentTestUserDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, agentTestUserDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /agent-test-users} : get all the agentTestUsers.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of agentTestUsers in body.
     */
    @GetMapping("/agent-test-users")
    public ResponseEntity<List<AgentTestUserDTO>> getAllAgentTestUsers(Pageable pageable) {
        log.debug("REST request to get a page of AgentTestUsers");
        Page<AgentTestUserDTO> page = agentTestUserService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /agent-test-users/:id} : get the "id" agentTestUser.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the agentTestUserDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/agent-test-users/{id}")
    public ResponseEntity<AgentTestUserDTO> getAgentTestUser(@PathVariable Long id) {
        log.debug("REST request to get AgentTestUser : {}", id);

        Optional<AgentTestUserDTO> agentTestUserDTO = agentTestUserService.findOne(id);
        return ResponseUtil.wrapOrNotFound(agentTestUserDTO);
    }

    /**
     * {@code DELETE  /agent-test-users/:id} : delete the "id" agentTestUser.
     *
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/agent-test-users/{id}")
    public ResponseEntity<Void> deleteAgentTestUser(@PathVariable Long id) {
        log.debug("REST request to delete AgentTestUser : {}", id);
        agentTestUserService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
