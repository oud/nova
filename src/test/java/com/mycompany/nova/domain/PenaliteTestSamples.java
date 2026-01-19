package com.mycompany.nova.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class PenaliteTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static Penalite getPenaliteSample1() {
        return new Penalite()
            .id(1L)
            .commentaireRemise("commentaireRemise1")
            .commentaireAnnulation("commentaireAnnulation1")
            .cdAgent("cdAgent1")
            .userCreation("userCreation1")
            .userMaj("userMaj1")
            .numMaj(1);
    }

    public static Penalite getPenaliteSample2() {
        return new Penalite()
            .id(2L)
            .commentaireRemise("commentaireRemise2")
            .commentaireAnnulation("commentaireAnnulation2")
            .cdAgent("cdAgent2")
            .userCreation("userCreation2")
            .userMaj("userMaj2")
            .numMaj(2);
    }

    public static Penalite getPenaliteRandomSampleGenerator() {
        return new Penalite()
            .id(longCount.incrementAndGet())
            .commentaireRemise(UUID.randomUUID().toString())
            .commentaireAnnulation(UUID.randomUUID().toString())
            .cdAgent(UUID.randomUUID().toString())
            .userCreation(UUID.randomUUID().toString())
            .userMaj(UUID.randomUUID().toString())
            .numMaj(intCount.incrementAndGet());
    }
}
