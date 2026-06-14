package com.dw.agentapp.service;

import com.dw.agentapp.domain.AgentTestUser;
import com.dw.agentapp.repository.AgentTestUserRepository;
import com.dw.agentapp.service.dto.AgentTestUserDTO;
import com.dw.agentapp.service.mapper.AgentTestUserMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link AgentTestUser}.
 */
@Service
@Transactional
public class AgentTestUserService {

    private final Logger log = LoggerFactory.getLogger(AgentTestUserService.class);

    private final AgentTestUserRepository agentTestUserRepository;

    private final AgentTestUserMapper agentTestUserMapper;

    public AgentTestUserService(AgentTestUserRepository agentTestUserRepository, AgentTestUserMapper agentTestUserMapper) {
        this.agentTestUserRepository = agentTestUserRepository;
        this.agentTestUserMapper = agentTestUserMapper;
    }

    /**
     * Save a agentTestUser.
     *
     * @param agentTestUserDTO the entity to save.
     * @return the persisted entity.
     */
    public AgentTestUserDTO save(AgentTestUserDTO agentTestUserDTO) {
        log.debug("Request to save AgentTestUser : {}", agentTestUserDTO);
        AgentTestUser agentTestUser = agentTestUserMapper.toEntity(agentTestUserDTO);
        if (agentTestUser.getId() != null && agentTestUserRepository.existsById(agentTestUser.getId())) {
            agentTestUser = agentTestUserRepository
                .findById(agentTestUser.getId())
                .map(existing -> {
                    agentTestUserMapper.partialUpdate(existing, agentTestUserDTO);
                    return existing;
                })
                .orElse(agentTestUser);
        }
        agentTestUser = agentTestUserRepository.save(agentTestUser);
        return agentTestUserMapper.toDto(agentTestUser);
    }

    /**
     * Partially update a agentTestUser.
     *
     * @param agentTestUserDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<AgentTestUserDTO> partialUpdate(AgentTestUserDTO agentTestUserDTO) {
        log.debug("Request to partially update AgentTestUser : {}", agentTestUserDTO);

        return agentTestUserRepository
            .findById(agentTestUserMapper.toEntity(agentTestUserDTO).getId())
            .map(existingAgentTestUser -> {
                agentTestUserMapper.partialUpdate(existingAgentTestUser, agentTestUserDTO);
                return existingAgentTestUser;
            })
            .map(agentTestUserRepository::save)
            .map(agentTestUserMapper::toDto);
    }

    /**
     * Get all the agentTestUsers.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<AgentTestUserDTO> findAll(Pageable pageable) {
        log.debug("Request to get all AgentTestUsers");
        return agentTestUserRepository.findAll(pageable).map(agentTestUserMapper::toDto);
    }

    /**
     * Get one agentTestUser by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<AgentTestUserDTO> findOne(Long id) {
        log.debug("Request to get AgentTestUser : {}", id);
        return agentTestUserRepository.findById(id).map(agentTestUserMapper::toDto);
    }

    /**
     * Delete the agentTestUser by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete AgentTestUser : {}", id);
        agentTestUserRepository.deleteById(id);
    }
}
