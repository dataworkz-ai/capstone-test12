package com.dw.agentapp.web.rest;

import com.dw.agentapp.domain.AcctRolePoaId;
import com.dw.agentapp.domain.AcctRolePoaId;
import com.dw.agentapp.repository.AcctRolePoaRepository;
import com.dw.agentapp.service.AcctRolePoaService;
import com.dw.agentapp.service.dto.AcctRolePoaDTO;
import com.dw.agentapp.service.mapper.AcctRolePoaMapper;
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
 * REST controller for managing {@link com.dw.agentapp.domain.AcctRolePoa}.
 */
@RestController
@RequestMapping("/api")
public class AcctRolePoaResource {

    private final Logger log = LoggerFactory.getLogger(AcctRolePoaResource.class);

    private static final String ENTITY_NAME = "acctRolePoa";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final AcctRolePoaService acctRolePoaService;

    private final AcctRolePoaRepository acctRolePoaRepository;

    private final AcctRolePoaMapper acctRolePoaMapper;

    public AcctRolePoaResource(
        AcctRolePoaService acctRolePoaService,
        AcctRolePoaRepository acctRolePoaRepository,
        AcctRolePoaMapper acctRolePoaMapper
    ) {
        this.acctRolePoaService = acctRolePoaService;
        this.acctRolePoaRepository = acctRolePoaRepository;
        this.acctRolePoaMapper = acctRolePoaMapper;
    }

    private AcctRolePoaId buildAcctRolePoaId(Long acctId, Long ownConId, Long poaConId, String roleCd) {
        AcctRolePoaId id = new AcctRolePoaId();
        id.setAcctId(acctId);
        id.setOwnConId(ownConId);
        id.setPoaConId(poaConId);
        id.setRoleCd(roleCd);
        return id;
    }

    /**
     * {@code POST  /acct-role-poas} : Create a new acctRolePoa.
     *
     * @param acctRolePoaDTO the acctRolePoaDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new acctRolePoaDTO, or with status {@code 400 (Bad Request)} if the acctRolePoa has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/acct-role-poas")
    public ResponseEntity<AcctRolePoaDTO> createAcctRolePoa(@RequestBody AcctRolePoaDTO acctRolePoaDTO) throws URISyntaxException {
        log.debug("REST request to save AcctRolePoa : {}", acctRolePoaDTO);
        AcctRolePoaId id = acctRolePoaMapper.toEntity(acctRolePoaDTO).getId();
        if (id == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (acctRolePoaService.findOne(id).isPresent()) {
            throw new BadRequestAlertException("This acctRolePoa already exists", ENTITY_NAME, "idexists");
        }
        AcctRolePoaDTO result = acctRolePoaService.save(acctRolePoaDTO);
        return ResponseEntity.created(
            new URI(
                "/api/acct-role-poas/" +
                result.getAcctId() +
                "/" +
                result.getOwnConId() +
                "/" +
                result.getPoaConId() +
                "/" +
                result.getRoleCd()
            )
        )
            .headers(
                HeaderUtil.createEntityCreationAlert(
                    applicationName,
                    true,
                    ENTITY_NAME,
                    "acctId=" +
                    result.getAcctId() +
                    ";" +
                    "ownConId=" +
                    result.getOwnConId() +
                    ";" +
                    "poaConId=" +
                    result.getPoaConId() +
                    ";" +
                    "roleCd=" +
                    result.getRoleCd()
                )
            )
            .body(result);
    }

    /**
     * {@code PUT  /acct-role-poas} : Updates an existing acctRolePoa.
     *
     * @param acctRolePoaDTO the acctRolePoaDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated acctRolePoaDTO,
     * or with status {@code 400 (Bad Request)} if the acctRolePoaDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the acctRolePoaDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/acct-role-poas/{acctId}/{ownConId}/{poaConId}/{roleCd}")
    public ResponseEntity<AcctRolePoaDTO> updateAcctRolePoa(
        @PathVariable Long acctId,
        @PathVariable Long ownConId,
        @PathVariable Long poaConId,
        @PathVariable String roleCd,
        @RequestBody AcctRolePoaDTO acctRolePoaDTO
    ) throws URISyntaxException {
        if (acctRolePoaDTO.getAcctId() == null) {
            acctRolePoaDTO.setAcctId(acctId);
        }
        if (acctRolePoaDTO.getOwnConId() == null) {
            acctRolePoaDTO.setOwnConId(ownConId);
        }
        if (acctRolePoaDTO.getPoaConId() == null) {
            acctRolePoaDTO.setPoaConId(poaConId);
        }
        if (acctRolePoaDTO.getRoleCd() == null) {
            acctRolePoaDTO.setRoleCd(roleCd);
        }
        final AcctRolePoaId id = buildAcctRolePoaId(acctId, ownConId, poaConId, roleCd);
        final AcctRolePoaId dtoId = buildAcctRolePoaId(
            acctRolePoaDTO.getAcctId(),
            acctRolePoaDTO.getOwnConId(),
            acctRolePoaDTO.getPoaConId(),
            acctRolePoaDTO.getRoleCd()
        );
        log.debug("REST request to update AcctRolePoa : {}, {}", id, acctRolePoaDTO);
        if (!Objects.equals(id, dtoId)) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!acctRolePoaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }
        AcctRolePoaDTO result = acctRolePoaService.save(acctRolePoaDTO);
        return ResponseEntity.ok()
            .headers(
                HeaderUtil.createEntityUpdateAlert(
                    applicationName,
                    true,
                    ENTITY_NAME,
                    "acctId=" +
                    acctRolePoaDTO.getAcctId() +
                    ";" +
                    "ownConId=" +
                    acctRolePoaDTO.getOwnConId() +
                    ";" +
                    "poaConId=" +
                    acctRolePoaDTO.getPoaConId() +
                    ";" +
                    "roleCd=" +
                    acctRolePoaDTO.getRoleCd()
                )
            )
            .body(result);
    }

    /**
     * {@code PATCH  /acct-role-poas/:id} : Partial updates given fields of an existing acctRolePoa, field will ignore if it is null
     *
     * @param acctRolePoaDTO the acctRolePoaDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated acctRolePoaDTO,
     * or with status {@code 400 (Bad Request)} if the acctRolePoaDTO is not valid,
     * or with status {@code 404 (Not Found)} if the acctRolePoaDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the acctRolePoaDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/acct-role-poas/{acctId}/{ownConId}/{poaConId}/{roleCd}", consumes = "application/merge-patch+json")
    public ResponseEntity<AcctRolePoaDTO> partialUpdateAcctRolePoa(
        @PathVariable Long acctId,
        @PathVariable Long ownConId,
        @PathVariable Long poaConId,
        @PathVariable String roleCd,
        @RequestBody AcctRolePoaDTO acctRolePoaDTO
    ) throws URISyntaxException {
        if (acctRolePoaDTO.getAcctId() == null) {
            acctRolePoaDTO.setAcctId(acctId);
        }
        if (acctRolePoaDTO.getOwnConId() == null) {
            acctRolePoaDTO.setOwnConId(ownConId);
        }
        if (acctRolePoaDTO.getPoaConId() == null) {
            acctRolePoaDTO.setPoaConId(poaConId);
        }
        if (acctRolePoaDTO.getRoleCd() == null) {
            acctRolePoaDTO.setRoleCd(roleCd);
        }
        final AcctRolePoaId id = buildAcctRolePoaId(acctId, ownConId, poaConId, roleCd);
        final AcctRolePoaId dtoId = buildAcctRolePoaId(
            acctRolePoaDTO.getAcctId(),
            acctRolePoaDTO.getOwnConId(),
            acctRolePoaDTO.getPoaConId(),
            acctRolePoaDTO.getRoleCd()
        );
        log.debug("REST request to partial update AcctRolePoa partially : {}, {}", id, acctRolePoaDTO);
        if (!Objects.equals(id, dtoId)) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!acctRolePoaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<AcctRolePoaDTO> result = acctRolePoaService.partialUpdate(acctRolePoaDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(
                applicationName,
                true,
                ENTITY_NAME,
                "acctId=" +
                acctRolePoaDTO.getAcctId() +
                ";" +
                "ownConId=" +
                acctRolePoaDTO.getOwnConId() +
                ";" +
                "poaConId=" +
                acctRolePoaDTO.getPoaConId() +
                ";" +
                "roleCd=" +
                acctRolePoaDTO.getRoleCd()
            )
        );
    }

    /**
     * {@code GET  /acct-role-poas} : get all the acctRolePoas.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of acctRolePoas in body.
     */
    @GetMapping("/acct-role-poas")
    public ResponseEntity<List<AcctRolePoaDTO>> getAllAcctRolePoas(Pageable pageable) {
        log.debug("REST request to get a page of AcctRolePoas");
        Page<AcctRolePoaDTO> page = acctRolePoaService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /acct-role-poas/:id} : get the "id" acctRolePoa.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the acctRolePoaDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/acct-role-poas/{acctId}/{ownConId}/{poaConId}/{roleCd}")
    public ResponseEntity<AcctRolePoaDTO> getAcctRolePoa(
        @PathVariable Long acctId,
        @PathVariable Long ownConId,
        @PathVariable Long poaConId,
        @PathVariable String roleCd
    ) {
        final AcctRolePoaId id = buildAcctRolePoaId(acctId, ownConId, poaConId, roleCd);
        log.debug("REST request to get AcctRolePoa : {}", id);

        Optional<AcctRolePoaDTO> acctRolePoaDTO = acctRolePoaService.findOne(id);
        return ResponseUtil.wrapOrNotFound(acctRolePoaDTO);
    }

    /**
     * {@code DELETE  /acct-role-poas/:id} : delete the "id" acctRolePoa.
     *
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/acct-role-poas/{acctId}/{ownConId}/{poaConId}/{roleCd}")
    public ResponseEntity<Void> deleteAcctRolePoa(
        @PathVariable Long acctId,
        @PathVariable Long ownConId,
        @PathVariable Long poaConId,
        @PathVariable String roleCd
    ) {
        final AcctRolePoaId id = buildAcctRolePoaId(acctId, ownConId, poaConId, roleCd);
        log.debug("REST request to delete AcctRolePoa : {}", id);
        acctRolePoaService.delete(id);
        return ResponseEntity.noContent()
            .headers(
                HeaderUtil.createEntityDeletionAlert(
                    applicationName,
                    true,
                    ENTITY_NAME,
                    "acctId=" +
                    id.getAcctId() +
                    ";" +
                    "ownConId=" +
                    id.getOwnConId() +
                    ";" +
                    "poaConId=" +
                    id.getPoaConId() +
                    ";" +
                    "roleCd=" +
                    id.getRoleCd()
                )
            )
            .build();
    }
}
