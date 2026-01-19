package com.mycompany.nova.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class VerificationTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static Verification getVerificationSample1() {
        return new Verification()
            .id(1L)
            .scoreVerif(1)
            .codeAgentVerif("codeAgentVerif1")
            .cdAgent("cdAgent1")
            .userCreation("userCreation1")
            .userMaj("userMaj1")
            .numMaj(1);
    }

    public static Verification getVerificationSample2() {
        return new Verification()
            .id(2L)
            .scoreVerif(2)
            .codeAgentVerif("codeAgentVerif2")
            .cdAgent("cdAgent2")
            .userCreation("userCreation2")
            .userMaj("userMaj2")
            .numMaj(2);
    }

    public static Verification getVerificationRandomSampleGenerator() {
        return new Verification()
            .id(longCount.incrementAndGet())
            .scoreVerif(intCount.incrementAndGet())
            .codeAgentVerif(UUID.randomUUID().toString())
            .cdAgent(UUID.randomUUID().toString())
            .userCreation(UUID.randomUUID().toString())
            .userMaj(UUID.randomUUID().toString())
            .numMaj(intCount.incrementAndGet());
    }
}
