package com.dw.agentapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AcctRoleFeatrChgHistTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static AcctRoleFeatrChgHist getAcctRoleFeatrChgHistSample1() {
        return new AcctRoleFeatrChgHist()
            .acctId(1L)
            .roleConId(1L)
            .acctRoleCd("acctRoleCd1")
            .chgSerNo(1L)
            .ownConId(1L)
            .acctRoleFeatrChgrsnCd("acctRoleFeatrChgrsnCd1")
            .acctFeatrChgDocDa("acctFeatrChgDocDa1");
    }

    public static AcctRoleFeatrChgHist getAcctRoleFeatrChgHistSample2() {
        return new AcctRoleFeatrChgHist()
            .acctId(2L)
            .roleConId(2L)
            .acctRoleCd("acctRoleCd2")
            .chgSerNo(2L)
            .ownConId(2L)
            .acctRoleFeatrChgrsnCd("acctRoleFeatrChgrsnCd2")
            .acctFeatrChgDocDa("acctFeatrChgDocDa2");
    }

    public static AcctRoleFeatrChgHist getAcctRoleFeatrChgHistRandomSampleGenerator() {
        return new AcctRoleFeatrChgHist()
            .acctId(longCount.incrementAndGet())
            .roleConId(longCount.incrementAndGet())
            .acctRoleCd(UUID.randomUUID().toString())
            .chgSerNo(longCount.incrementAndGet())
            .ownConId(longCount.incrementAndGet())
            .acctRoleFeatrChgrsnCd(UUID.randomUUID().toString())
            .acctFeatrChgDocDa(UUID.randomUUID().toString());
    }
}
