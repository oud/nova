package com.mycompany.nova.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class EcheancierMoisCreanceTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static EcheancierMoisCreance getEcheancierMoisCreanceSample1() {
        return new EcheancierMoisCreance().id(1L).userCreation("userCreation1");
    }

    public static EcheancierMoisCreance getEcheancierMoisCreanceSample2() {
        return new EcheancierMoisCreance().id(2L).userCreation("userCreation2");
    }

    public static EcheancierMoisCreance getEcheancierMoisCreanceRandomSampleGenerator() {
        return new EcheancierMoisCreance().id(longCount.incrementAndGet()).userCreation(UUID.randomUUID().toString());
    }
}
