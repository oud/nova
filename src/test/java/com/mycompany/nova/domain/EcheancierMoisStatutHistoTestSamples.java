package com.mycompany.nova.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class EcheancierMoisStatutHistoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static EcheancierMoisStatutHisto getEcheancierMoisStatutHistoSample1() {
        return new EcheancierMoisStatutHisto().id(1L).userCreation("userCreation1");
    }

    public static EcheancierMoisStatutHisto getEcheancierMoisStatutHistoSample2() {
        return new EcheancierMoisStatutHisto().id(2L).userCreation("userCreation2");
    }

    public static EcheancierMoisStatutHisto getEcheancierMoisStatutHistoRandomSampleGenerator() {
        return new EcheancierMoisStatutHisto().id(longCount.incrementAndGet()).userCreation(UUID.randomUUID().toString());
    }
}
