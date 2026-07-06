package com.dw.agentapp.repository;

import com.dw.agentapp.domain.AgentTestUserReferral;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data SQL repository for the AgentTestUserReferral entity.
 */
@SuppressWarnings("unused")
@Repository
public interface AgentTestUserReferralRepository extends JpaRepository<AgentTestUserReferral, Long> {}
