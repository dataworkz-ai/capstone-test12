package com.dw.agentapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AgentTestBookingTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static AgentTestBooking getAgentTestBookingSample1() {
        return new AgentTestBooking().bookingId(1L).bookingDtl("bookingDtl1").bookingtype("bookingtype1").createdBy("createdBy1");
    }

    public static AgentTestBooking getAgentTestBookingSample2() {
        return new AgentTestBooking().bookingId(2L).bookingDtl("bookingDtl2").bookingtype("bookingtype2").createdBy("createdBy2");
    }

    public static AgentTestBooking getAgentTestBookingRandomSampleGenerator() {
        return new AgentTestBooking()
            .bookingId(longCount.incrementAndGet())
            .bookingDtl(UUID.randomUUID().toString())
            .bookingtype(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString());
    }
}
