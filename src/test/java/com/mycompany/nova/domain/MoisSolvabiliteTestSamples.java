package com.mycompany.nova.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class MoisSolvabiliteTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static MoisSolvabilite getMoisSolvabiliteSample1() {
        return new MoisSolvabilite().id(1L).cdAgent("cdAgent1").userCreation("userCreation1").userMaj("userMaj1").numMaj(1);
    }

    public static MoisSolvabilite getMoisSolvabiliteSample2() {
        return new MoisSolvabilite().id(2L).cdAgent("cdAgent2").userCreation("userCreation2").userMaj("userMaj2").numMaj(2);
    }

    public static MoisSolvabilite getMoisSolvabiliteRandomSampleGenerator() {
        return new MoisSolvabilite()
            .id(longCount.incrementAndGet())
            .cdAgent(UUID.randomUUID().toString())
            .userCreation(UUID.randomUUID().toString())
            .userMaj(UUID.randomUUID().toString())
            .numMaj(intCount.incrementAndGet());
    }
}
