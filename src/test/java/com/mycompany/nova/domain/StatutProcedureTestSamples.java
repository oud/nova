package com.mycompany.nova.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class StatutProcedureTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static StatutProcedure getStatutProcedureSample1() {
        return new StatutProcedure()
            .id(1L)
            .commentaire("commentaire1")
            .motifDetailCloPro("motifDetailCloPro1")
            .cdAgent("cdAgent1")
            .userCreation("userCreation1")
            .userMaj("userMaj1")
            .numMaj(1);
    }

    public static StatutProcedure getStatutProcedureSample2() {
        return new StatutProcedure()
            .id(2L)
            .commentaire("commentaire2")
            .motifDetailCloPro("motifDetailCloPro2")
            .cdAgent("cdAgent2")
            .userCreation("userCreation2")
            .userMaj("userMaj2")
            .numMaj(2);
    }

    public static StatutProcedure getStatutProcedureRandomSampleGenerator() {
        return new StatutProcedure()
            .id(longCount.incrementAndGet())
            .commentaire(UUID.randomUUID().toString())
            .motifDetailCloPro(UUID.randomUUID().toString())
            .cdAgent(UUID.randomUUID().toString())
            .userCreation(UUID.randomUUID().toString())
            .userMaj(UUID.randomUUID().toString())
            .numMaj(intCount.incrementAndGet());
    }
}
