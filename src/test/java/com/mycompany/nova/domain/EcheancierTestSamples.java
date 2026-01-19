package com.mycompany.nova.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class EcheancierTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static Echeancier getEcheancierSample1() {
        return new Echeancier().id(1L).userMaj("userMaj1").numMaj(1);
    }

    public static Echeancier getEcheancierSample2() {
        return new Echeancier().id(2L).userMaj("userMaj2").numMaj(2);
    }

    public static Echeancier getEcheancierRandomSampleGenerator() {
        return new Echeancier().id(longCount.incrementAndGet()).userMaj(UUID.randomUUID().toString()).numMaj(intCount.incrementAndGet());
    }
}
