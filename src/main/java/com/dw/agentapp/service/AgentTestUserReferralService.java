package com.dw.agentapp.service;

import com.dw.agentapp.domain.AgentTestUserReferral;
import com.dw.agentapp.repository.AgentTestUserReferralRepository;
import com.dw.agentapp.service.dto.AgentTestUserReferralDTO;
import com.dw.agentapp.service.mapper.AgentTestUserReferralMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link AgentTestUserReferral}.
 */
@Service
@Transactional
public class AgentTestUserReferralService {

    private final Logger log = LoggerFactory.getLogger(AgentTestUserReferralService.class);

    private final AgentTestUserReferralRepository agentTestUserReferralRepository;

    private final AgentTestUserReferralMapper agentTestUserReferralMapper;

    public AgentTestUserReferralService(
        AgentTestUserReferralRepository agentTestUserReferralRepository,
        AgentTestUserReferralMapper agentTestUserReferralMapper
    ) {
        this.agentTestUserReferralRepository = agentTestUserReferralRepository;
        this.agentTestUserReferralMapper = agentTestUserReferralMapper;
    }

    /**
     * Save a agentTestUserReferral.
     *
     * @param agentTestUserReferralDTO the entity to save.
     * @return the persisted entity.
     */
    public AgentTestUserReferralDTO save(AgentTestUserReferralDTO agentTestUserReferralDTO) {
        log.debug("Request to save AgentTestUserReferral : {}", agentTestUserReferralDTO);
        AgentTestUserReferral agentTestUserReferral = agentTestUserReferralMapper.toEntity(agentTestUserReferralDTO);
        if (
            agentTestUserReferral.getReferrerId() != null &&
            agentTestUserReferralRepository.existsById(agentTestUserReferral.getReferrerId())
        ) {
            agentTestUserReferral = agentTestUserReferralRepository
                .findById(agentTestUserReferral.getReferrerId())
                .map(existing -> {
                    agentTestUserReferralMapper.partialUpdate(existing, agentTestUserReferralDTO);
                    return existing;
                })
                .orElse(agentTestUserReferral);
        }
        agentTestUserReferral = agentTestUserReferralRepository.save(agentTestUserReferral);
        return agentTestUserReferralMapper.toDto(agentTestUserReferral);
    }

    /**
     * Partially update a agentTestUserReferral.
     *
     * @param agentTestUserReferralDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<AgentTestUserReferralDTO> partialUpdate(AgentTestUserReferralDTO agentTestUserReferralDTO) {
        log.debug("Request to partially update AgentTestUserReferral : {}", agentTestUserReferralDTO);

        return agentTestUserReferralRepository
            .findById(agentTestUserReferralMapper.toEntity(agentTestUserReferralDTO).getReferrerId())
            .map(existingAgentTestUserReferral -> {
                agentTestUserReferralMapper.partialUpdate(existingAgentTestUserReferral, agentTestUserReferralDTO);
                return existingAgentTestUserReferral;
            })
            .map(agentTestUserReferralRepository::save)
            .map(agentTestUserReferralMapper::toDto);
    }

    /**
     * Get all the agentTestUserReferrals.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<AgentTestUserReferralDTO> findAll(Pageable pageable) {
        log.debug("Request to get all AgentTestUserReferrals");
        return agentTestUserReferralRepository.findAll(pageable).map(agentTestUserReferralMapper::toDto);
    }

    /**
     * Get one agentTestUserReferral by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<AgentTestUserReferralDTO> findOne(Long id) {
        log.debug("Request to get AgentTestUserReferral : {}", id);
        return agentTestUserReferralRepository.findById(id).map(agentTestUserReferralMapper::toDto);
    }

    /**
     * Delete the agentTestUserReferral by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete AgentTestUserReferral : {}", id);
        agentTestUserReferralRepository.deleteById(id);
    }
}
