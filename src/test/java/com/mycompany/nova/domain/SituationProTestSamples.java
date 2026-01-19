package com.mycompany.nova.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class SituationProTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static SituationPro getSituationProSample1() {
        return new SituationPro()
            .id(1L)
            .code("code1")
            .commentaire("commentaire1")
            .idDebiteur(1L)
            .cdAgent("cdAgent1")
            .userCreation("userCreation1")
            .userMaj("userMaj1")
            .numMaj(1);
    }

    public static SituationPro getSituationProSample2() {
        return new SituationPro()
            .id(2L)
            .code("code2")
            .commentaire("commentaire2")
            .idDebiteur(2L)
            .cdAgent("cdAgent2")
            .userCreation("userCreation2")
            .userMaj("userMaj2")
            .numMaj(2);
    }

    public static SituationPro getSituationProRandomSampleGenerator() {
        return new SituationPro()
            .id(longCount.incrementAndGet())
            .code(UUID.randomUUID().toString())
            .commentaire(UUID.randomUUID().toString())
            .idDebiteur(longCount.incrementAndGet())
            .cdAgent(UUID.randomUUID().toString())
            .userCreation(UUID.randomUUID().toString())
            .userMaj(UUID.randomUUID().toString())
            .numMaj(intCount.incrementAndGet());
    }
}
