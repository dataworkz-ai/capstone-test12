package com.dw.agentapp.web.rest;

import com.dw.agentapp.domain.PoaSpeclInstrId;
import com.dw.agentapp.domain.PoaSpeclInstrId;
import com.dw.agentapp.repository.PoaSpeclInstrRepository;
import com.dw.agentapp.service.PoaSpeclInstrService;
import com.dw.agentapp.service.dto.PoaSpeclInstrDTO;
import com.dw.agentapp.service.mapper.PoaSpeclInstrMapper;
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
 * REST controller for managing {@link com.dw.agentapp.domain.PoaSpeclInstr}.
 */
@RestController
@RequestMapping("/api")
public class PoaSpeclInstrResource {

    private final Logger log = LoggerFactory.getLogger(PoaSpeclInstrResource.class);

    private static final String ENTITY_NAME = "poaSpeclInstr";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final PoaSpeclInstrService poaSpeclInstrService;

    private final PoaSpeclInstrRepository poaSpeclInstrRepository;

    private final PoaSpeclInstrMapper poaSpeclInstrMapper;

    public PoaSpeclInstrResource(
        PoaSpeclInstrService poaSpeclInstrService,
        PoaSpeclInstrRepository poaSpeclInstrRepository,
        PoaSpeclInstrMapper poaSpeclInstrMapper
    ) {
        this.poaSpeclInstrService = poaSpeclInstrService;
        this.poaSpeclInstrRepository = poaSpeclInstrRepository;
        this.poaSpeclInstrMapper = poaSpeclInstrMapper;
    }

    private PoaSpeclInstrId buildPoaSpeclInstrId(Long acctId, Long ownConId, Long poaConId, String roleCd, Long speclInstrSerNo) {
        PoaSpeclInstrId id = new PoaSpeclInstrId();
        id.setAcctId(acctId);
        id.setOwnConId(ownConId);
        id.setPoaConId(poaConId);
        id.setRoleCd(roleCd);
        id.setSpeclInstrSerNo(speclInstrSerNo);
        return id;
    }

    /**
     * {@code POST  /poa-specl-instrs} : Create a new poaSpeclInstr.
     *
     * @param poaSpeclInstrDTO the poaSpeclInstrDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new poaSpeclInstrDTO, or with status {@code 400 (Bad Request)} if the poaSpeclInstr has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/poa-specl-instrs")
    public ResponseEntity<PoaSpeclInstrDTO> createPoaSpeclInstr(@RequestBody PoaSpeclInstrDTO poaSpeclInstrDTO) throws URISyntaxException {
        log.debug("REST request to save PoaSpeclInstr : {}", poaSpeclInstrDTO);
        PoaSpeclInstrId id = poaSpeclInstrMapper.toEntity(poaSpeclInstrDTO).getId();
        if (id == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (poaSpeclInstrService.findOne(id).isPresent()) {
            throw new BadRequestAlertException("This poaSpeclInstr already exists", ENTITY_NAME, "idexists");
        }
        PoaSpeclInstrDTO result = poaSpeclInstrService.save(poaSpeclInstrDTO);
        return ResponseEntity.created(
            new URI(
                "/api/poa-specl-instrs/" +
                result.getAcctId() +
                "/" +
                result.getOwnConId() +
                "/" +
                result.getPoaConId() +
                "/" +
                result.getRoleCd() +
                "/" +
                result.getSpeclInstrSerNo()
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
                    result.getRoleCd() +
                    ";" +
                    "speclInstrSerNo=" +
                    result.getSpeclInstrSerNo()
                )
            )
            .body(result);
    }

    /**
     * {@code PUT  /poa-specl-instrs} : Updates an existing poaSpeclInstr.
     *
     * @param poaSpeclInstrDTO the poaSpeclInstrDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated poaSpeclInstrDTO,
     * or with status {@code 400 (Bad Request)} if the poaSpeclInstrDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the poaSpeclInstrDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/poa-specl-instrs/{acctId}/{ownConId}/{poaConId}/{roleCd}/{speclInstrSerNo}")
    public ResponseEntity<PoaSpeclInstrDTO> updatePoaSpeclInstr(
        @PathVariable Long acctId,
        @PathVariable Long ownConId,
        @PathVariable Long poaConId,
        @PathVariable String roleCd,
        @PathVariable Long speclInstrSerNo,
        @RequestBody PoaSpeclInstrDTO poaSpeclInstrDTO
    ) throws URISyntaxException {
        if (poaSpeclInstrDTO.getAcctId() == null) {
            poaSpeclInstrDTO.setAcctId(acctId);
        }
        if (poaSpeclInstrDTO.getOwnConId() == null) {
            poaSpeclInstrDTO.setOwnConId(ownConId);
        }
        if (poaSpeclInstrDTO.getPoaConId() == null) {
            poaSpeclInstrDTO.setPoaConId(poaConId);
        }
        if (poaSpeclInstrDTO.getRoleCd() == null) {
            poaSpeclInstrDTO.setRoleCd(roleCd);
        }
        if (poaSpeclInstrDTO.getSpeclInstrSerNo() == null) {
            poaSpeclInstrDTO.setSpeclInstrSerNo(speclInstrSerNo);
        }
        final PoaSpeclInstrId id = buildPoaSpeclInstrId(acctId, ownConId, poaConId, roleCd, speclInstrSerNo);
        final PoaSpeclInstrId dtoId = buildPoaSpeclInstrId(
            poaSpeclInstrDTO.getAcctId(),
            poaSpeclInstrDTO.getOwnConId(),
            poaSpeclInstrDTO.getPoaConId(),
            poaSpeclInstrDTO.getRoleCd(),
            poaSpeclInstrDTO.getSpeclInstrSerNo()
        );
        log.debug("REST request to update PoaSpeclInstr : {}, {}", id, poaSpeclInstrDTO);
        if (!Objects.equals(id, dtoId)) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!poaSpeclInstrRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }
        PoaSpeclInstrDTO result = poaSpeclInstrService.save(poaSpeclInstrDTO);
        return ResponseEntity.ok()
            .headers(
                HeaderUtil.createEntityUpdateAlert(
                    applicationName,
                    true,
                    ENTITY_NAME,
                    "acctId=" +
                    poaSpeclInstrDTO.getAcctId() +
                    ";" +
                    "ownConId=" +
                    poaSpeclInstrDTO.getOwnConId() +
                    ";" +
                    "poaConId=" +
                    poaSpeclInstrDTO.getPoaConId() +
                    ";" +
                    "roleCd=" +
                    poaSpeclInstrDTO.getRoleCd() +
                    ";" +
                    "speclInstrSerNo=" +
                    poaSpeclInstrDTO.getSpeclInstrSerNo()
                )
            )
            .body(result);
    }

    /**
     * {@code PATCH  /poa-specl-instrs/:id} : Partial updates given fields of an existing poaSpeclInstr, field will ignore if it is null
     *
     * @param poaSpeclInstrDTO the poaSpeclInstrDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated poaSpeclInstrDTO,
     * or with status {@code 400 (Bad Request)} if the poaSpeclInstrDTO is not valid,
     * or with status {@code 404 (Not Found)} if the poaSpeclInstrDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the poaSpeclInstrDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(
        value = "/poa-specl-instrs/{acctId}/{ownConId}/{poaConId}/{roleCd}/{speclInstrSerNo}",
        consumes = "application/merge-patch+json"
    )
    public ResponseEntity<PoaSpeclInstrDTO> partialUpdatePoaSpeclInstr(
        @PathVariable Long acctId,
        @PathVariable Long ownConId,
        @PathVariable Long poaConId,
        @PathVariable String roleCd,
        @PathVariable Long speclInstrSerNo,
        @RequestBody PoaSpeclInstrDTO poaSpeclInstrDTO
    ) throws URISyntaxException {
        if (poaSpeclInstrDTO.getAcctId() == null) {
            poaSpeclInstrDTO.setAcctId(acctId);
        }
        if (poaSpeclInstrDTO.getOwnConId() == null) {
            poaSpeclInstrDTO.setOwnConId(ownConId);
        }
        if (poaSpeclInstrDTO.getPoaConId() == null) {
            poaSpeclInstrDTO.setPoaConId(poaConId);
        }
        if (poaSpeclInstrDTO.getRoleCd() == null) {
            poaSpeclInstrDTO.setRoleCd(roleCd);
        }
        if (poaSpeclInstrDTO.getSpeclInstrSerNo() == null) {
            poaSpeclInstrDTO.setSpeclInstrSerNo(speclInstrSerNo);
        }
        final PoaSpeclInstrId id = buildPoaSpeclInstrId(acctId, ownConId, poaConId, roleCd, speclInstrSerNo);
        final PoaSpeclInstrId dtoId = buildPoaSpeclInstrId(
            poaSpeclInstrDTO.getAcctId(),
            poaSpeclInstrDTO.getOwnConId(),
            poaSpeclInstrDTO.getPoaConId(),
            poaSpeclInstrDTO.getRoleCd(),
            poaSpeclInstrDTO.getSpeclInstrSerNo()
        );
        log.debug("REST request to partial update PoaSpeclInstr partially : {}, {}", id, poaSpeclInstrDTO);
        if (!Objects.equals(id, dtoId)) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!poaSpeclInstrRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<PoaSpeclInstrDTO> result = poaSpeclInstrService.partialUpdate(poaSpeclInstrDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(
                applicationName,
                true,
                ENTITY_NAME,
                "acctId=" +
                poaSpeclInstrDTO.getAcctId() +
                ";" +
                "ownConId=" +
                poaSpeclInstrDTO.getOwnConId() +
                ";" +
                "poaConId=" +
                poaSpeclInstrDTO.getPoaConId() +
                ";" +
                "roleCd=" +
                poaSpeclInstrDTO.getRoleCd() +
                ";" +
                "speclInstrSerNo=" +
                poaSpeclInstrDTO.getSpeclInstrSerNo()
            )
        );
    }

    /**
     * {@code GET  /poa-specl-instrs} : get all the poaSpeclInstrs.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of poaSpeclInstrs in body.
     */
    @GetMapping("/poa-specl-instrs")
    public ResponseEntity<List<PoaSpeclInstrDTO>> getAllPoaSpeclInstrs(Pageable pageable) {
        log.debug("REST request to get a page of PoaSpeclInstrs");
        Page<PoaSpeclInstrDTO> page = poaSpeclInstrService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /poa-specl-instrs/:id} : get the "id" poaSpeclInstr.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the poaSpeclInstrDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/poa-specl-instrs/{acctId}/{ownConId}/{poaConId}/{roleCd}/{speclInstrSerNo}")
    public ResponseEntity<PoaSpeclInstrDTO> getPoaSpeclInstr(
        @PathVariable Long acctId,
        @PathVariable Long ownConId,
        @PathVariable Long poaConId,
        @PathVariable String roleCd,
        @PathVariable Long speclInstrSerNo
    ) {
        final PoaSpeclInstrId id = buildPoaSpeclInstrId(acctId, ownConId, poaConId, roleCd, speclInstrSerNo);
        log.debug("REST request to get PoaSpeclInstr : {}", id);

        Optional<PoaSpeclInstrDTO> poaSpeclInstrDTO = poaSpeclInstrService.findOne(id);
        return ResponseUtil.wrapOrNotFound(poaSpeclInstrDTO);
    }

    /**
     * {@code DELETE  /poa-specl-instrs/:id} : delete the "id" poaSpeclInstr.
     *
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/poa-specl-instrs/{acctId}/{ownConId}/{poaConId}/{roleCd}/{speclInstrSerNo}")
    public ResponseEntity<Void> deletePoaSpeclInstr(
        @PathVariable Long acctId,
        @PathVariable Long ownConId,
        @PathVariable Long poaConId,
        @PathVariable String roleCd,
        @PathVariable Long speclInstrSerNo
    ) {
        final PoaSpeclInstrId id = buildPoaSpeclInstrId(acctId, ownConId, poaConId, roleCd, speclInstrSerNo);
        log.debug("REST request to delete PoaSpeclInstr : {}", id);
        poaSpeclInstrService.delete(id);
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
                    id.getRoleCd() +
                    ";" +
                    "speclInstrSerNo=" +
                    id.getSpeclInstrSerNo()
                )
            )
            .build();
    }
}
