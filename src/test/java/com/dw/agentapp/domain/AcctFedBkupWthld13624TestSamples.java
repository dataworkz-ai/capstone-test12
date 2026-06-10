package com.dw.agentapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AcctFedBkupWthld13624TestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static AcctFedBkupWthld13624 getAcctFedBkupWthld13624Sample1() {
        return new AcctFedBkupWthld13624()
            .acctId(1L)
            .fedBkupWthldCd("fedBkupWthldCd1")
            .acctPartKey(1L)
            .crePgmNa("crePgmNa1")
            .creUidCd("creUidCd1")
            .isoCtryCd("isoCtryCd1")
            .lgclDelDa("lgclDelDa1")
            .revsnPgmNa("revsnPgmNa1")
            .revsnUidCd("revsnUidCd1")
            .revsnUt("revsnUt1");
    }

    public static AcctFedBkupWthld13624 getAcctFedBkupWthld13624Sample2() {
        return new AcctFedBkupWthld13624()
            .acctId(2L)
            .fedBkupWthldCd("fedBkupWthldCd2")
            .acctPartKey(2L)
            .crePgmNa("crePgmNa2")
            .creUidCd("creUidCd2")
            .isoCtryCd("isoCtryCd2")
            .lgclDelDa("lgclDelDa2")
            .revsnPgmNa("revsnPgmNa2")
            .revsnUidCd("revsnUidCd2")
            .revsnUt("revsnUt2");
    }

    public static AcctFedBkupWthld13624 getAcctFedBkupWthld13624RandomSampleGenerator() {
        return new AcctFedBkupWthld13624()
            .acctId(longCount.incrementAndGet())
            .fedBkupWthldCd(UUID.randomUUID().toString())
            .acctPartKey(longCount.incrementAndGet())
            .crePgmNa(UUID.randomUUID().toString())
            .creUidCd(UUID.randomUUID().toString())
            .isoCtryCd(UUID.randomUUID().toString())
            .lgclDelDa(UUID.randomUUID().toString())
            .revsnPgmNa(UUID.randomUUID().toString())
            .revsnUidCd(UUID.randomUUID().toString())
            .revsnUt(UUID.randomUUID().toString());
    }
}
