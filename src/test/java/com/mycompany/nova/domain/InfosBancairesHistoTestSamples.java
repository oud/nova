package com.mycompany.nova.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class InfosBancairesHistoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static InfosBancairesHisto getInfosBancairesHistoSample1() {
        return new InfosBancairesHisto()
            .id(1L)
            .titulaireCompteDebite("titulaireCompteDebite1")
            .bic("bic1")
            .iban("iban1")
            .rumSepa("rumSepa1")
            .userCreation("userCreation1");
    }

    public static InfosBancairesHisto getInfosBancairesHistoSample2() {
        return new InfosBancairesHisto()
            .id(2L)
            .titulaireCompteDebite("titulaireCompteDebite2")
            .bic("bic2")
            .iban("iban2")
            .rumSepa("rumSepa2")
            .userCreation("userCreation2");
    }

    public static InfosBancairesHisto getInfosBancairesHistoRandomSampleGenerator() {
        return new InfosBancairesHisto()
            .id(longCount.incrementAndGet())
            .titulaireCompteDebite(UUID.randomUUID().toString())
            .bic(UUID.randomUUID().toString())
            .iban(UUID.randomUUID().toString())
            .rumSepa(UUID.randomUUID().toString())
            .userCreation(UUID.randomUUID().toString());
    }
}
