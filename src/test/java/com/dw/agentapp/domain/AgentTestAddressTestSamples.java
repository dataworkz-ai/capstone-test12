package com.dw.agentapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AgentTestAddressTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static AgentTestAddress getAgentTestAddressSample1() {
        return new AgentTestAddress().id(1L).city("city1").country("country1").line1("line11").line2("line21").state("state1").zip("zip1");
    }

    public static AgentTestAddress getAgentTestAddressSample2() {
        return new AgentTestAddress().id(2L).city("city2").country("country2").line1("line12").line2("line22").state("state2").zip("zip2");
    }

    public static AgentTestAddress getAgentTestAddressRandomSampleGenerator() {
        return new AgentTestAddress()
            .id(longCount.incrementAndGet())
            .city(UUID.randomUUID().toString())
            .country(UUID.randomUUID().toString())
            .line1(UUID.randomUUID().toString())
            .line2(UUID.randomUUID().toString())
            .state(UUID.randomUUID().toString())
            .zip(UUID.randomUUID().toString());
    }
}
