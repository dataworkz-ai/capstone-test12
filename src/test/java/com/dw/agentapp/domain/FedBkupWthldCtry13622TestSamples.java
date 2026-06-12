package com.dw.agentapp.domain;

import java.util.UUID;

public class FedBkupWthldCtry13622TestSamples {

    public static FedBkupWthldCtry13622 getFedBkupWthldCtry13622Sample1() {
        return new FedBkupWthldCtry13622().fedBkupWthldCd("fedBkupWthldCd1").isoCtryCd("isoCtryCd1");
    }

    public static FedBkupWthldCtry13622 getFedBkupWthldCtry13622Sample2() {
        return new FedBkupWthldCtry13622().fedBkupWthldCd("fedBkupWthldCd2").isoCtryCd("isoCtryCd2");
    }

    public static FedBkupWthldCtry13622 getFedBkupWthldCtry13622RandomSampleGenerator() {
        return new FedBkupWthldCtry13622().fedBkupWthldCd(UUID.randomUUID().toString()).isoCtryCd(UUID.randomUUID().toString());
    }
}
