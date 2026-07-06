package com.dw.agentapp.service;

import com.dw.agentapp.domain.PoaSpeclInstr;
import com.dw.agentapp.domain.PoaSpeclInstrId;
import com.dw.agentapp.repository.PoaSpeclInstrRepository;
import com.dw.agentapp.service.dto.PoaSpeclInstrDTO;
import com.dw.agentapp.service.mapper.PoaSpeclInstrMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link PoaSpeclInstr}.
 */
@Service
@Transactional
public class PoaSpeclInstrService {

    private final Logger log = LoggerFactory.getLogger(PoaSpeclInstrService.class);

    private final PoaSpeclInstrRepository poaSpeclInstrRepository;

    private final PoaSpeclInstrMapper poaSpeclInstrMapper;

    public PoaSpeclInstrService(PoaSpeclInstrRepository poaSpeclInstrRepository, PoaSpeclInstrMapper poaSpeclInstrMapper) {
        this.poaSpeclInstrRepository = poaSpeclInstrRepository;
        this.poaSpeclInstrMapper = poaSpeclInstrMapper;
    }

    /**
     * Save a poaSpeclInstr.
     *
     * @param poaSpeclInstrDTO the entity to save.
     * @return the persisted entity.
     */
    public PoaSpeclInstrDTO save(PoaSpeclInstrDTO poaSpeclInstrDTO) {
        log.debug("Request to save PoaSpeclInstr : {}", poaSpeclInstrDTO);
        PoaSpeclInstr poaSpeclInstr = poaSpeclInstrMapper.toEntity(poaSpeclInstrDTO);
        poaSpeclInstr = poaSpeclInstrRepository.save(poaSpeclInstr);
        return poaSpeclInstrMapper.toDto(poaSpeclInstr);
    }

    /**
     * Partially update a poaSpeclInstr.
     *
     * @param poaSpeclInstrDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<PoaSpeclInstrDTO> partialUpdate(PoaSpeclInstrDTO poaSpeclInstrDTO) {
        log.debug("Request to partially update PoaSpeclInstr : {}", poaSpeclInstrDTO);

        return poaSpeclInstrRepository
            .findById(poaSpeclInstrMapper.toEntity(poaSpeclInstrDTO).getId())
            .map(existingPoaSpeclInstr -> {
                poaSpeclInstrMapper.partialUpdate(existingPoaSpeclInstr, poaSpeclInstrDTO);
                return existingPoaSpeclInstr;
            })
            .map(poaSpeclInstrRepository::save)
            .map(poaSpeclInstrMapper::toDto);
    }

    /**
     * Get all the poaSpeclInstrs.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<PoaSpeclInstrDTO> findAll(Pageable pageable) {
        log.debug("Request to get all PoaSpeclInstrs");
        return poaSpeclInstrRepository.findAll(pageable).map(poaSpeclInstrMapper::toDto);
    }

    /**
     * Get one poaSpeclInstr by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<PoaSpeclInstrDTO> findOne(PoaSpeclInstrId id) {
        log.debug("Request to get PoaSpeclInstr : {}", id);
        return poaSpeclInstrRepository.findById(id).map(poaSpeclInstrMapper::toDto);
    }

    /**
     * Delete the poaSpeclInstr by id.
     *
     * @param id the id of the entity.
     */
    public void delete(PoaSpeclInstrId id) {
        log.debug("Request to delete PoaSpeclInstr : {}", id);
        poaSpeclInstrRepository.deleteById(id);
    }
}
