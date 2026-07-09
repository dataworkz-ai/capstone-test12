package com.dw.agentapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class PoaSpeclInstrTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static PoaSpeclInstr getPoaSpeclInstrSample1() {
        return new PoaSpeclInstr()
            .acctId(1L)
            .ownConId(1L)
            .poaConId(1L)
            .roleCd("roleCd1")
            .speclInstrSerNo(1L)
            .speclInstrTxt("speclInstrTxt1");
    }

    public static PoaSpeclInstr getPoaSpeclInstrSample2() {
        return new PoaSpeclInstr()
            .acctId(2L)
            .ownConId(2L)
            .poaConId(2L)
            .roleCd("roleCd2")
            .speclInstrSerNo(2L)
            .speclInstrTxt("speclInstrTxt2");
    }

    public static PoaSpeclInstr getPoaSpeclInstrRandomSampleGenerator() {
        return new PoaSpeclInstr()
            .acctId(longCount.incrementAndGet())
            .ownConId(longCount.incrementAndGet())
            .poaConId(longCount.incrementAndGet())
            .roleCd(UUID.randomUUID().toString())
            .speclInstrSerNo(longCount.incrementAndGet())
            .speclInstrTxt(UUID.randomUUID().toString());
    }
}
