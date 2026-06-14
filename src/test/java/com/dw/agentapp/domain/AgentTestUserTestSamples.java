package com.dw.agentapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AgentTestUserTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static AgentTestUser getAgentTestUserSample1() {
        return new AgentTestUser().id(1L).email("email1").firstName("firstName1").lastName("lastName1");
    }

    public static AgentTestUser getAgentTestUserSample2() {
        return new AgentTestUser().id(2L).email("email2").firstName("firstName2").lastName("lastName2");
    }

    public static AgentTestUser getAgentTestUserRandomSampleGenerator() {
        return new AgentTestUser()
            .id(longCount.incrementAndGet())
            .email(UUID.randomUUID().toString())
            .firstName(UUID.randomUUID().toString())
            .lastName(UUID.randomUUID().toString());
    }
}
