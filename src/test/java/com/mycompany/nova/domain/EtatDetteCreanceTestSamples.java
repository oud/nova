package com.mycompany.nova.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class EtatDetteCreanceTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static EtatDetteCreance getEtatDetteCreanceSample1() {
        return new EtatDetteCreance().id(1L).userCreation("userCreation1");
    }

    public static EtatDetteCreance getEtatDetteCreanceSample2() {
        return new EtatDetteCreance().id(2L).userCreation("userCreation2");
    }

    public static EtatDetteCreance getEtatDetteCreanceRandomSampleGenerator() {
        return new EtatDetteCreance().id(longCount.incrementAndGet()).userCreation(UUID.randomUUID().toString());
    }
}
