package com.dw.agentapp.web.rest;

import com.dw.agentapp.domain.AcctRoleFeatrChgHistId;
import com.dw.agentapp.domain.AcctRoleFeatrChgHistId;
import com.dw.agentapp.repository.AcctRoleFeatrChgHistRepository;
import com.dw.agentapp.service.AcctRoleFeatrChgHistService;
import com.dw.agentapp.service.dto.AcctRoleFeatrChgHistDTO;
import com.dw.agentapp.service.mapper.AcctRoleFeatrChgHistMapper;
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
 * REST controller for managing {@link com.dw.agentapp.domain.AcctRoleFeatrChgHist}.
 */
@RestController
@RequestMapping("/api")
public class AcctRoleFeatrChgHistResource {

    private final Logger log = LoggerFactory.getLogger(AcctRoleFeatrChgHistResource.class);

    private static final String ENTITY_NAME = "acctRoleFeatrChgHist";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final AcctRoleFeatrChgHistService acctRoleFeatrChgHistService;

    private final AcctRoleFeatrChgHistRepository acctRoleFeatrChgHistRepository;

    private final AcctRoleFeatrChgHistMapper acctRoleFeatrChgHistMapper;

    public AcctRoleFeatrChgHistResource(
        AcctRoleFeatrChgHistService acctRoleFeatrChgHistService,
        AcctRoleFeatrChgHistRepository acctRoleFeatrChgHistRepository,
        AcctRoleFeatrChgHistMapper acctRoleFeatrChgHistMapper
    ) {
        this.acctRoleFeatrChgHistService = acctRoleFeatrChgHistService;
        this.acctRoleFeatrChgHistRepository = acctRoleFeatrChgHistRepository;
        this.acctRoleFeatrChgHistMapper = acctRoleFeatrChgHistMapper;
    }

    private AcctRoleFeatrChgHistId buildAcctRoleFeatrChgHistId(Long acctId, Long roleConId, String acctRoleCd, Long chgSerNo) {
        AcctRoleFeatrChgHistId id = new AcctRoleFeatrChgHistId();
        id.setAcctId(acctId);
        id.setRoleConId(roleConId);
        id.setAcctRoleCd(acctRoleCd);
        id.setChgSerNo(chgSerNo);
        return id;
    }

    /**
     * {@code POST  /acct-role-featr-chg-hists} : Create a new acctRoleFeatrChgHist.
     *
     * @param acctRoleFeatrChgHistDTO the acctRoleFeatrChgHistDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new acctRoleFeatrChgHistDTO, or with status {@code 400 (Bad Request)} if the acctRoleFeatrChgHist has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/acct-role-featr-chg-hists")
    public ResponseEntity<AcctRoleFeatrChgHistDTO> createAcctRoleFeatrChgHist(@RequestBody AcctRoleFeatrChgHistDTO acctRoleFeatrChgHistDTO)
        throws URISyntaxException {
        log.debug("REST request to save AcctRoleFeatrChgHist : {}", acctRoleFeatrChgHistDTO);
        AcctRoleFeatrChgHistId id = acctRoleFeatrChgHistMapper.toEntity(acctRoleFeatrChgHistDTO).getId();
        if (id == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (acctRoleFeatrChgHistService.findOne(id).isPresent()) {
            throw new BadRequestAlertException("This acctRoleFeatrChgHist already exists", ENTITY_NAME, "idexists");
        }
        AcctRoleFeatrChgHistDTO result = acctRoleFeatrChgHistService.save(acctRoleFeatrChgHistDTO);
        return ResponseEntity.created(
            new URI(
                "/api/acct-role-featr-chg-hists/" +
                result.getAcctId() +
                "/" +
                result.getRoleConId() +
                "/" +
                result.getAcctRoleCd() +
                "/" +
                result.getChgSerNo()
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
                    "roleConId=" +
                    result.getRoleConId() +
                    ";" +
                    "acctRoleCd=" +
                    result.getAcctRoleCd() +
                    ";" +
                    "chgSerNo=" +
                    result.getChgSerNo()
                )
            )
            .body(result);
    }

    /**
     * {@code PUT  /acct-role-featr-chg-hists} : Updates an existing acctRoleFeatrChgHist.
     *
     * @param acctRoleFeatrChgHistDTO the acctRoleFeatrChgHistDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated acctRoleFeatrChgHistDTO,
     * or with status {@code 400 (Bad Request)} if the acctRoleFeatrChgHistDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the acctRoleFeatrChgHistDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/acct-role-featr-chg-hists/{acctId}/{roleConId}/{acctRoleCd}/{chgSerNo}")
    public ResponseEntity<AcctRoleFeatrChgHistDTO> updateAcctRoleFeatrChgHist(
        @PathVariable Long acctId,
        @PathVariable Long roleConId,
        @PathVariable String acctRoleCd,
        @PathVariable Long chgSerNo,
        @RequestBody AcctRoleFeatrChgHistDTO acctRoleFeatrChgHistDTO
    ) throws URISyntaxException {
        if (acctRoleFeatrChgHistDTO.getAcctId() == null) {
            acctRoleFeatrChgHistDTO.setAcctId(acctId);
        }
        if (acctRoleFeatrChgHistDTO.getRoleConId() == null) {
            acctRoleFeatrChgHistDTO.setRoleConId(roleConId);
        }
        if (acctRoleFeatrChgHistDTO.getAcctRoleCd() == null) {
            acctRoleFeatrChgHistDTO.setAcctRoleCd(acctRoleCd);
        }
        if (acctRoleFeatrChgHistDTO.getChgSerNo() == null) {
            acctRoleFeatrChgHistDTO.setChgSerNo(chgSerNo);
        }
        final AcctRoleFeatrChgHistId id = buildAcctRoleFeatrChgHistId(acctId, roleConId, acctRoleCd, chgSerNo);
        final AcctRoleFeatrChgHistId dtoId = buildAcctRoleFeatrChgHistId(
            acctRoleFeatrChgHistDTO.getAcctId(),
            acctRoleFeatrChgHistDTO.getRoleConId(),
            acctRoleFeatrChgHistDTO.getAcctRoleCd(),
            acctRoleFeatrChgHistDTO.getChgSerNo()
        );
        log.debug("REST request to update AcctRoleFeatrChgHist : {}, {}", id, acctRoleFeatrChgHistDTO);
        if (!Objects.equals(id, dtoId)) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!acctRoleFeatrChgHistRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }
        AcctRoleFeatrChgHistDTO result = acctRoleFeatrChgHistService.save(acctRoleFeatrChgHistDTO);
        return ResponseEntity.ok()
            .headers(
                HeaderUtil.createEntityUpdateAlert(
                    applicationName,
                    true,
                    ENTITY_NAME,
                    "acctId=" +
                    acctRoleFeatrChgHistDTO.getAcctId() +
                    ";" +
                    "roleConId=" +
                    acctRoleFeatrChgHistDTO.getRoleConId() +
                    ";" +
                    "acctRoleCd=" +
                    acctRoleFeatrChgHistDTO.getAcctRoleCd() +
                    ";" +
                    "chgSerNo=" +
                    acctRoleFeatrChgHistDTO.getChgSerNo()
                )
            )
            .body(result);
    }

    /**
     * {@code PATCH  /acct-role-featr-chg-hists/:id} : Partial updates given fields of an existing acctRoleFeatrChgHist, field will ignore if it is null
     *
     * @param acctRoleFeatrChgHistDTO the acctRoleFeatrChgHistDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated acctRoleFeatrChgHistDTO,
     * or with status {@code 400 (Bad Request)} if the acctRoleFeatrChgHistDTO is not valid,
     * or with status {@code 404 (Not Found)} if the acctRoleFeatrChgHistDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the acctRoleFeatrChgHistDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(
        value = "/acct-role-featr-chg-hists/{acctId}/{roleConId}/{acctRoleCd}/{chgSerNo}",
        consumes = "application/merge-patch+json"
    )
    public ResponseEntity<AcctRoleFeatrChgHistDTO> partialUpdateAcctRoleFeatrChgHist(
        @PathVariable Long acctId,
        @PathVariable Long roleConId,
        @PathVariable String acctRoleCd,
        @PathVariable Long chgSerNo,
        @RequestBody AcctRoleFeatrChgHistDTO acctRoleFeatrChgHistDTO
    ) throws URISyntaxException {
        if (acctRoleFeatrChgHistDTO.getAcctId() == null) {
            acctRoleFeatrChgHistDTO.setAcctId(acctId);
        }
        if (acctRoleFeatrChgHistDTO.getRoleConId() == null) {
            acctRoleFeatrChgHistDTO.setRoleConId(roleConId);
        }
        if (acctRoleFeatrChgHistDTO.getAcctRoleCd() == null) {
            acctRoleFeatrChgHistDTO.setAcctRoleCd(acctRoleCd);
        }
        if (acctRoleFeatrChgHistDTO.getChgSerNo() == null) {
            acctRoleFeatrChgHistDTO.setChgSerNo(chgSerNo);
        }
        final AcctRoleFeatrChgHistId id = buildAcctRoleFeatrChgHistId(acctId, roleConId, acctRoleCd, chgSerNo);
        final AcctRoleFeatrChgHistId dtoId = buildAcctRoleFeatrChgHistId(
            acctRoleFeatrChgHistDTO.getAcctId(),
            acctRoleFeatrChgHistDTO.getRoleConId(),
            acctRoleFeatrChgHistDTO.getAcctRoleCd(),
            acctRoleFeatrChgHistDTO.getChgSerNo()
        );
        log.debug("REST request to partial update AcctRoleFeatrChgHist partially : {}, {}", id, acctRoleFeatrChgHistDTO);
        if (!Objects.equals(id, dtoId)) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!acctRoleFeatrChgHistRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<AcctRoleFeatrChgHistDTO> result = acctRoleFeatrChgHistService.partialUpdate(acctRoleFeatrChgHistDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(
                applicationName,
                true,
                ENTITY_NAME,
                "acctId=" +
                acctRoleFeatrChgHistDTO.getAcctId() +
                ";" +
                "roleConId=" +
                acctRoleFeatrChgHistDTO.getRoleConId() +
                ";" +
                "acctRoleCd=" +
                acctRoleFeatrChgHistDTO.getAcctRoleCd() +
                ";" +
                "chgSerNo=" +
                acctRoleFeatrChgHistDTO.getChgSerNo()
            )
        );
    }

    /**
     * {@code GET  /acct-role-featr-chg-hists} : get all the acctRoleFeatrChgHists.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of acctRoleFeatrChgHists in body.
     */
    @GetMapping("/acct-role-featr-chg-hists")
    public ResponseEntity<List<AcctRoleFeatrChgHistDTO>> getAllAcctRoleFeatrChgHists(Pageable pageable) {
        log.debug("REST request to get a page of AcctRoleFeatrChgHists");
        Page<AcctRoleFeatrChgHistDTO> page = acctRoleFeatrChgHistService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /acct-role-featr-chg-hists/:id} : get the "id" acctRoleFeatrChgHist.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the acctRoleFeatrChgHistDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/acct-role-featr-chg-hists/{acctId}/{roleConId}/{acctRoleCd}/{chgSerNo}")
    public ResponseEntity<AcctRoleFeatrChgHistDTO> getAcctRoleFeatrChgHist(
        @PathVariable Long acctId,
        @PathVariable Long roleConId,
        @PathVariable String acctRoleCd,
        @PathVariable Long chgSerNo
    ) {
        final AcctRoleFeatrChgHistId id = buildAcctRoleFeatrChgHistId(acctId, roleConId, acctRoleCd, chgSerNo);
        log.debug("REST request to get AcctRoleFeatrChgHist : {}", id);

        Optional<AcctRoleFeatrChgHistDTO> acctRoleFeatrChgHistDTO = acctRoleFeatrChgHistService.findOne(id);
        return ResponseUtil.wrapOrNotFound(acctRoleFeatrChgHistDTO);
    }

    /**
     * {@code DELETE  /acct-role-featr-chg-hists/:id} : delete the "id" acctRoleFeatrChgHist.
     *
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/acct-role-featr-chg-hists/{acctId}/{roleConId}/{acctRoleCd}/{chgSerNo}")
    public ResponseEntity<Void> deleteAcctRoleFeatrChgHist(
        @PathVariable Long acctId,
        @PathVariable Long roleConId,
        @PathVariable String acctRoleCd,
        @PathVariable Long chgSerNo
    ) {
        final AcctRoleFeatrChgHistId id = buildAcctRoleFeatrChgHistId(acctId, roleConId, acctRoleCd, chgSerNo);
        log.debug("REST request to delete AcctRoleFeatrChgHist : {}", id);
        acctRoleFeatrChgHistService.delete(id);
        return ResponseEntity.noContent()
            .headers(
                HeaderUtil.createEntityDeletionAlert(
                    applicationName,
                    true,
                    ENTITY_NAME,
                    "acctId=" +
                    id.getAcctId() +
                    ";" +
                    "roleConId=" +
                    id.getRoleConId() +
                    ";" +
                    "acctRoleCd=" +
                    id.getAcctRoleCd() +
                    ";" +
                    "chgSerNo=" +
                    id.getChgSerNo()
                )
            )
            .build();
    }
}
