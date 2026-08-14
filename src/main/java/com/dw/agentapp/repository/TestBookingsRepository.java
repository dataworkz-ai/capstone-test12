package com.dw.agentapp.repository;

import com.dw.agentapp.domain.TestBookings;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data SQL repository for the TestBookings entity.
 */
@SuppressWarnings("unused")
@Repository
public interface TestBookingsRepository extends JpaRepository<TestBookings, Long> {}
