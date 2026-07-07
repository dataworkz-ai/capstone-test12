package com.dw.agentapp.service;

import com.dw.agentapp.domain.AcctRolePoa;
import com.dw.agentapp.domain.AcctRolePoaId;
import com.dw.agentapp.repository.AcctRolePoaRepository;
import com.dw.agentapp.service.dto.AcctRolePoaDTO;
import com.dw.agentapp.service.mapper.AcctRolePoaMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link AcctRolePoa}.
 */
@Service
@Transactional
public class AcctRolePoaService {

    private final Logger log = LoggerFactory.getLogger(AcctRolePoaService.class);

    private final AcctRolePoaRepository acctRolePoaRepository;

    private final AcctRolePoaMapper acctRolePoaMapper;

    public AcctRolePoaService(AcctRolePoaRepository acctRolePoaRepository, AcctRolePoaMapper acctRolePoaMapper) {
        this.acctRolePoaRepository = acctRolePoaRepository;
        this.acctRolePoaMapper = acctRolePoaMapper;
    }

    /**
     * Save a acctRolePoa.
     *
     * @param acctRolePoaDTO the entity to save.
     * @return the persisted entity.
     */
    public AcctRolePoaDTO save(AcctRolePoaDTO acctRolePoaDTO) {
        log.debug("Request to save AcctRolePoa : {}", acctRolePoaDTO);
        AcctRolePoa acctRolePoa = acctRolePoaMapper.toEntity(acctRolePoaDTO);
        acctRolePoa = acctRolePoaRepository.save(acctRolePoa);
        return acctRolePoaMapper.toDto(acctRolePoa);
    }

    /**
     * Partially update a acctRolePoa.
     *
     * @param acctRolePoaDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<AcctRolePoaDTO> partialUpdate(AcctRolePoaDTO acctRolePoaDTO) {
        log.debug("Request to partially update AcctRolePoa : {}", acctRolePoaDTO);

        return acctRolePoaRepository
            .findById(acctRolePoaMapper.toEntity(acctRolePoaDTO).getId())
            .map(existingAcctRolePoa -> {
                acctRolePoaMapper.partialUpdate(existingAcctRolePoa, acctRolePoaDTO);
                return existingAcctRolePoa;
            })
            .map(acctRolePoaRepository::save)
            .map(acctRolePoaMapper::toDto);
    }

    /**
     * Get all the acctRolePoas.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<AcctRolePoaDTO> findAll(Pageable pageable) {
        log.debug("Request to get all AcctRolePoas");
        return acctRolePoaRepository.findAll(pageable).map(acctRolePoaMapper::toDto);
    }

    /**
     * Get one acctRolePoa by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<AcctRolePoaDTO> findOne(AcctRolePoaId id) {
        log.debug("Request to get AcctRolePoa : {}", id);
        return acctRolePoaRepository.findById(id).map(acctRolePoaMapper::toDto);
    }

    /**
     * Delete the acctRolePoa by id.
     *
     * @param id the id of the entity.
     */
    public void delete(AcctRolePoaId id) {
        log.debug("Request to delete AcctRolePoa : {}", id);
        acctRolePoaRepository.deleteById(id);
    }
}
