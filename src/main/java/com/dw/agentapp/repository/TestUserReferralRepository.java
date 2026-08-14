package com.dw.agentapp.repository;

import com.dw.agentapp.domain.TestUserReferral;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data SQL repository for the TestUserReferral entity.
 */
@SuppressWarnings("unused")
@Repository
public interface TestUserReferralRepository extends JpaRepository<TestUserReferral, Long> {}
