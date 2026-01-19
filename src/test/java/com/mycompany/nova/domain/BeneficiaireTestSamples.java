package com.mycompany.nova.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class BeneficiaireTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static Beneficiaire getBeneficiaireSample1() {
        return new Beneficiaire().id(1L).userMaj("userMaj1").numMaj(1);
    }

    public static Beneficiaire getBeneficiaireSample2() {
        return new Beneficiaire().id(2L).userMaj("userMaj2").numMaj(2);
    }

    public static Beneficiaire getBeneficiaireRandomSampleGenerator() {
        return new Beneficiaire().id(longCount.incrementAndGet()).userMaj(UUID.randomUUID().toString()).numMaj(intCount.incrementAndGet());
    }
}
