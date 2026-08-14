package com.dw.agentapp.repository;

import com.dw.agentapp.domain.AgentTestBooking;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data SQL repository for the AgentTestBooking entity.
 */
@SuppressWarnings("unused")
@Repository
public interface AgentTestBookingRepository extends JpaRepository<AgentTestBooking, Long> {}
