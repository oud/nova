package com.mycompany.nova.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class HistoriqueActionTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static HistoriqueAction getHistoriqueActionSample1() {
        return new HistoriqueAction()
            .id(1L)
            .codeOrga("codeOrga1")
            .libelle("libelle1")
            .detail("detail1")
            .valeurAv("valeurAv1")
            .valeurAp("valeurAp1")
            .cdAgent("cdAgent1")
            .userCreation("userCreation1")
            .userMaj("userMaj1")
            .numMaj(1);
    }

    public static HistoriqueAction getHistoriqueActionSample2() {
        return new HistoriqueAction()
            .id(2L)
            .codeOrga("codeOrga2")
            .libelle("libelle2")
            .detail("detail2")
            .valeurAv("valeurAv2")
            .valeurAp("valeurAp2")
            .cdAgent("cdAgent2")
            .userCreation("userCreation2")
            .userMaj("userMaj2")
            .numMaj(2);
    }

    public static HistoriqueAction getHistoriqueActionRandomSampleGenerator() {
        return new HistoriqueAction()
            .id(longCount.incrementAndGet())
            .codeOrga(UUID.randomUUID().toString())
            .libelle(UUID.randomUUID().toString())
            .detail(UUID.randomUUID().toString())
            .valeurAv(UUID.randomUUID().toString())
            .valeurAp(UUID.randomUUID().toString())
            .cdAgent(UUID.randomUUID().toString())
            .userCreation(UUID.randomUUID().toString())
            .userMaj(UUID.randomUUID().toString())
            .numMaj(intCount.incrementAndGet());
    }
}
