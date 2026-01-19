package com.mycompany.nova.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class ProcedureTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static Procedure getProcedureSample1() {
        return new Procedure().id(1L).rang(1).userMaj("userMaj1").numMaj(1);
    }

    public static Procedure getProcedureSample2() {
        return new Procedure().id(2L).rang(2).userMaj("userMaj2").numMaj(2);
    }

    public static Procedure getProcedureRandomSampleGenerator() {
        return new Procedure()
            .id(longCount.incrementAndGet())
            .rang(intCount.incrementAndGet())
            .userMaj(UUID.randomUUID().toString())
            .numMaj(intCount.incrementAndGet());
    }
}
