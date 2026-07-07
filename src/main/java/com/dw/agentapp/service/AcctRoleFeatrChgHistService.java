package com.dw.agentapp.service;

import com.dw.agentapp.domain.AcctRoleFeatrChgHist;
import com.dw.agentapp.domain.AcctRoleFeatrChgHistId;
import com.dw.agentapp.repository.AcctRoleFeatrChgHistRepository;
import com.dw.agentapp.service.dto.AcctRoleFeatrChgHistDTO;
import com.dw.agentapp.service.mapper.AcctRoleFeatrChgHistMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link AcctRoleFeatrChgHist}.
 */
@Service
@Transactional
public class AcctRoleFeatrChgHistService {

    private final Logger log = LoggerFactory.getLogger(AcctRoleFeatrChgHistService.class);

    private final AcctRoleFeatrChgHistRepository acctRoleFeatrChgHistRepository;

    private final AcctRoleFeatrChgHistMapper acctRoleFeatrChgHistMapper;

    public AcctRoleFeatrChgHistService(
        AcctRoleFeatrChgHistRepository acctRoleFeatrChgHistRepository,
        AcctRoleFeatrChgHistMapper acctRoleFeatrChgHistMapper
    ) {
        this.acctRoleFeatrChgHistRepository = acctRoleFeatrChgHistRepository;
        this.acctRoleFeatrChgHistMapper = acctRoleFeatrChgHistMapper;
    }

    /**
     * Save a acctRoleFeatrChgHist.
     *
     * @param acctRoleFeatrChgHistDTO the entity to save.
     * @return the persisted entity.
     */
    public AcctRoleFeatrChgHistDTO save(AcctRoleFeatrChgHistDTO acctRoleFeatrChgHistDTO) {
        log.debug("Request to save AcctRoleFeatrChgHist : {}", acctRoleFeatrChgHistDTO);
        AcctRoleFeatrChgHist acctRoleFeatrChgHist = acctRoleFeatrChgHistMapper.toEntity(acctRoleFeatrChgHistDTO);
        acctRoleFeatrChgHist = acctRoleFeatrChgHistRepository.save(acctRoleFeatrChgHist);
        return acctRoleFeatrChgHistMapper.toDto(acctRoleFeatrChgHist);
    }

    /**
     * Partially update a acctRoleFeatrChgHist.
     *
     * @param acctRoleFeatrChgHistDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<AcctRoleFeatrChgHistDTO> partialUpdate(AcctRoleFeatrChgHistDTO acctRoleFeatrChgHistDTO) {
        log.debug("Request to partially update AcctRoleFeatrChgHist : {}", acctRoleFeatrChgHistDTO);

        return acctRoleFeatrChgHistRepository
            .findById(acctRoleFeatrChgHistMapper.toEntity(acctRoleFeatrChgHistDTO).getId())
            .map(existingAcctRoleFeatrChgHist -> {
                acctRoleFeatrChgHistMapper.partialUpdate(existingAcctRoleFeatrChgHist, acctRoleFeatrChgHistDTO);
                return existingAcctRoleFeatrChgHist;
            })
            .map(acctRoleFeatrChgHistRepository::save)
            .map(acctRoleFeatrChgHistMapper::toDto);
    }

    /**
     * Get all the acctRoleFeatrChgHists.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<AcctRoleFeatrChgHistDTO> findAll(Pageable pageable) {
        log.debug("Request to get all AcctRoleFeatrChgHists");
        return acctRoleFeatrChgHistRepository.findAll(pageable).map(acctRoleFeatrChgHistMapper::toDto);
    }

    /**
     * Get one acctRoleFeatrChgHist by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<AcctRoleFeatrChgHistDTO> findOne(AcctRoleFeatrChgHistId id) {
        log.debug("Request to get AcctRoleFeatrChgHist : {}", id);
        return acctRoleFeatrChgHistRepository.findById(id).map(acctRoleFeatrChgHistMapper::toDto);
    }

    /**
     * Delete the acctRoleFeatrChgHist by id.
     *
     * @param id the id of the entity.
     */
    public void delete(AcctRoleFeatrChgHistId id) {
        log.debug("Request to delete AcctRoleFeatrChgHist : {}", id);
        acctRoleFeatrChgHistRepository.deleteById(id);
    }
}
