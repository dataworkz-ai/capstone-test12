package com.dw.agentapp.service;

import com.dw.agentapp.domain.TestBookings;
import com.dw.agentapp.repository.TestBookingsRepository;
import com.dw.agentapp.service.dto.TestBookingsDTO;
import com.dw.agentapp.service.mapper.TestBookingsMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link TestBookings}.
 */
@Service
@Transactional
public class TestBookingsService {

    private final Logger log = LoggerFactory.getLogger(TestBookingsService.class);

    private final TestBookingsRepository testBookingsRepository;

    private final TestBookingsMapper testBookingsMapper;

    public TestBookingsService(TestBookingsRepository testBookingsRepository, TestBookingsMapper testBookingsMapper) {
        this.testBookingsRepository = testBookingsRepository;
        this.testBookingsMapper = testBookingsMapper;
    }

    /**
     * Save a testBookings.
     *
     * @param testBookingsDTO the entity to save.
     * @return the persisted entity.
     */
    public TestBookingsDTO save(TestBookingsDTO testBookingsDTO) {
        log.debug("Request to save TestBookings : {}", testBookingsDTO);
        TestBookings testBookings = testBookingsMapper.toEntity(testBookingsDTO);
        if (testBookings.getBookingId() != null && testBookingsRepository.existsById(testBookings.getBookingId())) {
            testBookings = testBookingsRepository
                .findById(testBookings.getBookingId())
                .map(existing -> {
                    testBookingsMapper.partialUpdate(existing, testBookingsDTO);
                    return existing;
                })
                .orElse(testBookings);
        }
        testBookings = testBookingsRepository.save(testBookings);
        return testBookingsMapper.toDto(testBookings);
    }

    /**
     * Partially update a testBookings.
     *
     * @param testBookingsDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<TestBookingsDTO> partialUpdate(TestBookingsDTO testBookingsDTO) {
        log.debug("Request to partially update TestBookings : {}", testBookingsDTO);

        return testBookingsRepository
            .findById(testBookingsMapper.toEntity(testBookingsDTO).getBookingId())
            .map(existingTestBookings -> {
                testBookingsMapper.partialUpdate(existingTestBookings, testBookingsDTO);
                return existingTestBookings;
            })
            .map(testBookingsRepository::save)
            .map(testBookingsMapper::toDto);
    }

    /**
     * Get all the testBookings.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<TestBookingsDTO> findAll(Pageable pageable) {
        log.debug("Request to get all TestBookings");
        return testBookingsRepository.findAll(pageable).map(testBookingsMapper::toDto);
    }

    /**
     * Get one testBookings by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<TestBookingsDTO> findOne(Long id) {
        log.debug("Request to get TestBookings : {}", id);
        return testBookingsRepository.findById(id).map(testBookingsMapper::toDto);
    }

    /**
     * Delete the testBookings by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete TestBookings : {}", id);
        testBookingsRepository.deleteById(id);
    }
}
