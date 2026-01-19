package com.mycompany.nova.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class StatutDossierTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static StatutDossier getStatutDossierSample1() {
        return new StatutDossier().id(1L).cdAgent("cdAgent1").userCreation("userCreation1").userMaj("userMaj1").numMaj(1);
    }

    public static StatutDossier getStatutDossierSample2() {
        return new StatutDossier().id(2L).cdAgent("cdAgent2").userCreation("userCreation2").userMaj("userMaj2").numMaj(2);
    }

    public static StatutDossier getStatutDossierRandomSampleGenerator() {
        return new StatutDossier()
            .id(longCount.incrementAndGet())
            .cdAgent(UUID.randomUUID().toString())
            .userCreation(UUID.randomUUID().toString())
            .userMaj(UUID.randomUUID().toString())
            .numMaj(intCount.incrementAndGet());
    }
}
