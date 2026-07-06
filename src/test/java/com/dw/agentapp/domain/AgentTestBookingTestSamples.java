package com.dw.agentapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AgentTestBookingTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static AgentTestBooking getAgentTestBookingSample1() {
        return new AgentTestBooking().id(1L).bookingId(1L).bookingdtl("bookingdtl1").bookingtype("bookingtype1").createdby("createdby1");
    }

    public static AgentTestBooking getAgentTestBookingSample2() {
        return new AgentTestBooking().id(2L).bookingId(2L).bookingdtl("bookingdtl2").bookingtype("bookingtype2").createdby("createdby2");
    }

    public static AgentTestBooking getAgentTestBookingRandomSampleGenerator() {
        return new AgentTestBooking()
            .id(longCount.incrementAndGet())
            .bookingId(longCount.incrementAndGet())
            .bookingdtl(UUID.randomUUID().toString())
            .bookingtype(UUID.randomUUID().toString())
            .createdby(UUID.randomUUID().toString());
    }
}
