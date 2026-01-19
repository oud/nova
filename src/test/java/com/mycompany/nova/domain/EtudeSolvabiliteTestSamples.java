package com.mycompany.nova.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class EtudeSolvabiliteTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static EtudeSolvabilite getEtudeSolvabiliteSample1() {
        return new EtudeSolvabilite().id(1L).userCreation("userCreation1");
    }

    public static EtudeSolvabilite getEtudeSolvabiliteSample2() {
        return new EtudeSolvabilite().id(2L).userCreation("userCreation2");
    }

    public static EtudeSolvabilite getEtudeSolvabiliteRandomSampleGenerator() {
        return new EtudeSolvabilite().id(longCount.incrementAndGet()).userCreation(UUID.randomUUID().toString());
    }
}
