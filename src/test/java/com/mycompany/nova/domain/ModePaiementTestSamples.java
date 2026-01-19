package com.mycompany.nova.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class ModePaiementTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static ModePaiement getModePaiementSample1() {
        return new ModePaiement().id(1L).userMaj("userMaj1").numMaj(1);
    }

    public static ModePaiement getModePaiementSample2() {
        return new ModePaiement().id(2L).userMaj("userMaj2").numMaj(2);
    }

    public static ModePaiement getModePaiementRandomSampleGenerator() {
        return new ModePaiement().id(longCount.incrementAndGet()).userMaj(UUID.randomUUID().toString()).numMaj(intCount.incrementAndGet());
    }
}
