package com.dw.agentapp.service;

import com.dw.agentapp.domain.TestUserReferral;
import com.dw.agentapp.repository.TestUserReferralRepository;
import com.dw.agentapp.service.dto.TestUserReferralDTO;
import com.dw.agentapp.service.mapper.TestUserReferralMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link TestUserReferral}.
 */
@Service
@Transactional
public class TestUserReferralService {

    private final Logger log = LoggerFactory.getLogger(TestUserReferralService.class);

    private final TestUserReferralRepository testUserReferralRepository;

    private final TestUserReferralMapper testUserReferralMapper;

    public TestUserReferralService(TestUserReferralRepository testUserReferralRepository, TestUserReferralMapper testUserReferralMapper) {
        this.testUserReferralRepository = testUserReferralRepository;
        this.testUserReferralMapper = testUserReferralMapper;
    }

    /**
     * Save a testUserReferral.
     *
     * @param testUserReferralDTO the entity to save.
     * @return the persisted entity.
     */
    public TestUserReferralDTO save(TestUserReferralDTO testUserReferralDTO) {
        log.debug("Request to save TestUserReferral : {}", testUserReferralDTO);
        TestUserReferral testUserReferral = testUserReferralMapper.toEntity(testUserReferralDTO);
        if (testUserReferral.getReferrerId() != null && testUserReferralRepository.existsById(testUserReferral.getReferrerId())) {
            testUserReferral = testUserReferralRepository
                .findById(testUserReferral.getReferrerId())
                .map(existing -> {
                    testUserReferralMapper.partialUpdate(existing, testUserReferralDTO);
                    return existing;
                })
                .orElse(testUserReferral);
        }
        testUserReferral = testUserReferralRepository.save(testUserReferral);
        return testUserReferralMapper.toDto(testUserReferral);
    }

    /**
     * Partially update a testUserReferral.
     *
     * @param testUserReferralDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<TestUserReferralDTO> partialUpdate(TestUserReferralDTO testUserReferralDTO) {
        log.debug("Request to partially update TestUserReferral : {}", testUserReferralDTO);

        return testUserReferralRepository
            .findById(testUserReferralMapper.toEntity(testUserReferralDTO).getReferrerId())
            .map(existingTestUserReferral -> {
                testUserReferralMapper.partialUpdate(existingTestUserReferral, testUserReferralDTO);
                return existingTestUserReferral;
            })
            .map(testUserReferralRepository::save)
            .map(testUserReferralMapper::toDto);
    }

    /**
     * Get all the testUserReferrals.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<TestUserReferralDTO> findAll(Pageable pageable) {
        log.debug("Request to get all TestUserReferrals");
        return testUserReferralRepository.findAll(pageable).map(testUserReferralMapper::toDto);
    }

    /**
     * Get one testUserReferral by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<TestUserReferralDTO> findOne(Long id) {
        log.debug("Request to get TestUserReferral : {}", id);
        return testUserReferralRepository.findById(id).map(testUserReferralMapper::toDto);
    }

    /**
     * Delete the testUserReferral by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete TestUserReferral : {}", id);
        testUserReferralRepository.deleteById(id);
    }
}
