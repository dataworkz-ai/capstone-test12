package com.dw.agentapp.service;

import com.dw.agentapp.domain.AgentTestBooking;
import com.dw.agentapp.repository.AgentTestBookingRepository;
import com.dw.agentapp.service.dto.AgentTestBookingDTO;
import com.dw.agentapp.service.mapper.AgentTestBookingMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link AgentTestBooking}.
 */
@Service
@Transactional
public class AgentTestBookingService {

    private final Logger log = LoggerFactory.getLogger(AgentTestBookingService.class);

    private final AgentTestBookingRepository agentTestBookingRepository;

    private final AgentTestBookingMapper agentTestBookingMapper;

    public AgentTestBookingService(AgentTestBookingRepository agentTestBookingRepository, AgentTestBookingMapper agentTestBookingMapper) {
        this.agentTestBookingRepository = agentTestBookingRepository;
        this.agentTestBookingMapper = agentTestBookingMapper;
    }

    /**
     * Save a agentTestBooking.
     *
     * @param agentTestBookingDTO the entity to save.
     * @return the persisted entity.
     */
    public AgentTestBookingDTO save(AgentTestBookingDTO agentTestBookingDTO) {
        log.debug("Request to save AgentTestBooking : {}", agentTestBookingDTO);
        AgentTestBooking agentTestBooking = agentTestBookingMapper.toEntity(agentTestBookingDTO);
        if (agentTestBooking.getBookingId() != null && agentTestBookingRepository.existsById(agentTestBooking.getBookingId())) {
            agentTestBooking = agentTestBookingRepository
                .findById(agentTestBooking.getBookingId())
                .map(existing -> {
                    agentTestBookingMapper.partialUpdate(existing, agentTestBookingDTO);
                    return existing;
                })
                .orElse(agentTestBooking);
        }
        agentTestBooking = agentTestBookingRepository.save(agentTestBooking);
        return agentTestBookingMapper.toDto(agentTestBooking);
    }

    /**
     * Partially update a agentTestBooking.
     *
     * @param agentTestBookingDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<AgentTestBookingDTO> partialUpdate(AgentTestBookingDTO agentTestBookingDTO) {
        log.debug("Request to partially update AgentTestBooking : {}", agentTestBookingDTO);

        return agentTestBookingRepository
            .findById(agentTestBookingMapper.toEntity(agentTestBookingDTO).getBookingId())
            .map(existingAgentTestBooking -> {
                agentTestBookingMapper.partialUpdate(existingAgentTestBooking, agentTestBookingDTO);
                return existingAgentTestBooking;
            })
            .map(agentTestBookingRepository::save)
            .map(agentTestBookingMapper::toDto);
    }

    /**
     * Get all the agentTestBookings.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<AgentTestBookingDTO> findAll(Pageable pageable) {
        log.debug("Request to get all AgentTestBookings");
        return agentTestBookingRepository.findAll(pageable).map(agentTestBookingMapper::toDto);
    }

    /**
     * Get one agentTestBooking by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<AgentTestBookingDTO> findOne(Long id) {
        log.debug("Request to get AgentTestBooking : {}", id);
        return agentTestBookingRepository.findById(id).map(agentTestBookingMapper::toDto);
    }

    /**
     * Delete the agentTestBooking by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete AgentTestBooking : {}", id);
        agentTestBookingRepository.deleteById(id);
    }
}
