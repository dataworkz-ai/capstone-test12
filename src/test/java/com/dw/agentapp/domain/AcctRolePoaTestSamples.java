package com.dw.agentapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AcctRolePoaTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static AcctRolePoa getAcctRolePoaSample1() {
        return new AcctRolePoa()
            .acctId(1L)
            .ownConId(1L)
            .poaConId(1L)
            .roleCd("roleCd1")
            .poaTyCd("poaTyCd1")
            .speclInstrInd("speclInstrInd1")
            .springingPoaTrgrEvtCd("springingPoaTrgrEvtCd1")
            .springingPoaTrgrOthEvtTxt("springingPoaTrgrOthEvtTxt1")
            .crePgmNa("crePgmNa1")
            .creUidCd("creUidCd1")
            .revsnPgmNa("revsnPgmNa1")
            .revsnUidCd("revsnUidCd1");
    }

    public static AcctRolePoa getAcctRolePoaSample2() {
        return new AcctRolePoa()
            .acctId(2L)
            .ownConId(2L)
            .poaConId(2L)
            .roleCd("roleCd2")
            .poaTyCd("poaTyCd2")
            .speclInstrInd("speclInstrInd2")
            .springingPoaTrgrEvtCd("springingPoaTrgrEvtCd2")
            .springingPoaTrgrOthEvtTxt("springingPoaTrgrOthEvtTxt2")
            .crePgmNa("crePgmNa2")
            .creUidCd("creUidCd2")
            .revsnPgmNa("revsnPgmNa2")
            .revsnUidCd("revsnUidCd2");
    }

    public static AcctRolePoa getAcctRolePoaRandomSampleGenerator() {
        return new AcctRolePoa()
            .acctId(longCount.incrementAndGet())
            .ownConId(longCount.incrementAndGet())
            .poaConId(longCount.incrementAndGet())
            .roleCd(UUID.randomUUID().toString())
            .poaTyCd(UUID.randomUUID().toString())
            .speclInstrInd(UUID.randomUUID().toString())
            .springingPoaTrgrEvtCd(UUID.randomUUID().toString())
            .springingPoaTrgrOthEvtTxt(UUID.randomUUID().toString())
            .crePgmNa(UUID.randomUUID().toString())
            .creUidCd(UUID.randomUUID().toString())
            .revsnPgmNa(UUID.randomUUID().toString())
            .revsnUidCd(UUID.randomUUID().toString());
    }
}
