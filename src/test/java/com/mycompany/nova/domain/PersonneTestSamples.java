package com.mycompany.nova.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class PersonneTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static Personne getPersonneSample1() {
        return new Personne()
            .id(1L)
            .nir("nir1")
            .cleNir("cleNir1")
            .numAllocCristal(1)
            .numPersCristal(1)
            .cdOrganisme("cdOrganisme1")
            .numInterneTiers(1)
            .numTiers(1)
            .rangFonctionTiers(1)
            .cdSitfam("cdSitfam1")
            .cdNationalite("cdNationalite1")
            .userMaj("userMaj1")
            .numMaj(1);
    }

    public static Personne getPersonneSample2() {
        return new Personne()
            .id(2L)
            .nir("nir2")
            .cleNir("cleNir2")
            .numAllocCristal(2)
            .numPersCristal(2)
            .cdOrganisme("cdOrganisme2")
            .numInterneTiers(2)
            .numTiers(2)
            .rangFonctionTiers(2)
            .cdSitfam("cdSitfam2")
            .cdNationalite("cdNationalite2")
            .userMaj("userMaj2")
            .numMaj(2);
    }

    public static Personne getPersonneRandomSampleGenerator() {
        return new Personne()
            .id(longCount.incrementAndGet())
            .nir(UUID.randomUUID().toString())
            .cleNir(UUID.randomUUID().toString())
            .numAllocCristal(intCount.incrementAndGet())
            .numPersCristal(intCount.incrementAndGet())
            .cdOrganisme(UUID.randomUUID().toString())
            .numInterneTiers(intCount.incrementAndGet())
            .numTiers(intCount.incrementAndGet())
            .rangFonctionTiers(intCount.incrementAndGet())
            .cdSitfam(UUID.randomUUID().toString())
            .cdNationalite(UUID.randomUUID().toString())
            .userMaj(UUID.randomUUID().toString())
            .numMaj(intCount.incrementAndGet());
    }
}
