package com.mycompany.nova.web.rest;

import static com.mycompany.nova.domain.EtatDetteMoisAsserts.*;
import static com.mycompany.nova.web.rest.TestUtil.createUpdateProxyForBean;
import static com.mycompany.nova.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.is;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.nova.IntegrationTest;
import com.mycompany.nova.domain.EtatDetteMois;
import com.mycompany.nova.repository.EntityManager;
import com.mycompany.nova.repository.EtatDetteMoisRepository;
import com.mycompany.nova.service.dto.EtatDetteMoisDTO;
import com.mycompany.nova.service.mapper.EtatDetteMoisMapper;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.reactive.server.WebTestClient;

/**
 * Integration tests for the {@link EtatDetteMoisResource} REST controller.
 */
@IntegrationTest
@AutoConfigureWebTestClient(timeout = IntegrationTest.DEFAULT_ENTITY_TIMEOUT)
@WithMockUser
class EtatDetteMoisResourceIT {

    private static final DateTimeFormatter LOCAL_DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final LocalDate DEFAULT_MOIS = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_MOIS = LocalDate.now(ZoneId.systemDefault());

    private static final BigDecimal DEFAULT_MONTANT_PA_DU = new BigDecimal(1);
    private static final BigDecimal UPDATED_MONTANT_PA_DU = new BigDecimal(2);

    private static final BigDecimal DEFAULT_MONTANT_PA_VERSE = new BigDecimal(1);
    private static final BigDecimal UPDATED_MONTANT_PA_VERSE = new BigDecimal(2);

    private static final BigDecimal DEFAULT_MONTANT_ASFR = new BigDecimal(1);
    private static final BigDecimal UPDATED_MONTANT_ASFR = new BigDecimal(2);

    private static final Boolean DEFAULT_ASFR_SAISIE = false;
    private static final Boolean UPDATED_ASFR_SAISIE = true;

    private static final String DEFAULT_USER_MAJ = "AAAAAAAAAA";
    private static final String UPDATED_USER_MAJ = "BBBBBBBBBB";

    private static final LocalTime DEFAULT_TIME_MAJ = LocalTime.NOON;
    private static final LocalTime UPDATED_TIME_MAJ = LocalTime.MAX.withNano(0);

    private static final Integer DEFAULT_NUM_MAJ = 1;
    private static final Integer UPDATED_NUM_MAJ = 2;

    private static final String ENTITY_API_URL = "/api/etat-dette-mois";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private EtatDetteMoisRepository etatDetteMoisRepository;

    @Autowired
    private EtatDetteMoisMapper etatDetteMoisMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private WebTestClient webTestClient;

    private EtatDetteMois etatDetteMois;

    private EtatDetteMois insertedEtatDetteMois;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EtatDetteMois createEntity() {
        return new EtatDetteMois()
            .mois(DEFAULT_MOIS)
            .montantPADu(DEFAULT_MONTANT_PA_DU)
            .montantPAVerse(DEFAULT_MONTANT_PA_VERSE)
            .montantASFR(DEFAULT_MONTANT_ASFR)
            .asfrSaisie(DEFAULT_ASFR_SAISIE)
            .userMaj(DEFAULT_USER_MAJ)
            .timeMaj(DEFAULT_TIME_MAJ)
            .numMaj(DEFAULT_NUM_MAJ);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EtatDetteMois createUpdatedEntity() {
        return new EtatDetteMois()
            .mois(UPDATED_MOIS)
            .montantPADu(UPDATED_MONTANT_PA_DU)
            .montantPAVerse(UPDATED_MONTANT_PA_VERSE)
            .montantASFR(UPDATED_MONTANT_ASFR)
            .asfrSaisie(UPDATED_ASFR_SAISIE)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);
    }

    public static void deleteEntities(EntityManager em) {
        try {
            em.deleteAll(EtatDetteMois.class).block();
        } catch (Exception e) {
            // It can fail, if other entities are still referring this - it will be removed later.
        }
    }

    @BeforeEach
    void initTest() {
        etatDetteMois = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedEtatDetteMois != null) {
            etatDetteMoisRepository.delete(insertedEtatDetteMois).block();
            insertedEtatDetteMois = null;
        }
        deleteEntities(em);
    }

    @Test
    void createEtatDetteMois() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the EtatDetteMois
        EtatDetteMoisDTO etatDetteMoisDTO = etatDetteMoisMapper.toDto(etatDetteMois);
        var returnedEtatDetteMoisDTO = webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(etatDetteMoisDTO))
            .exchange()
            .expectStatus()
            .isCreated()
            .expectBody(EtatDetteMoisDTO.class)
            .returnResult()
            .getResponseBody();

        // Validate the EtatDetteMois in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedEtatDetteMois = etatDetteMoisMapper.toEntity(returnedEtatDetteMoisDTO);
        assertEtatDetteMoisUpdatableFieldsEquals(returnedEtatDetteMois, getPersistedEtatDetteMois(returnedEtatDetteMois));

        insertedEtatDetteMois = returnedEtatDetteMois;
    }

    @Test
    void createEtatDetteMoisWithExistingId() throws Exception {
        // Create the EtatDetteMois with an existing ID
        etatDetteMois.setId(1L);
        EtatDetteMoisDTO etatDetteMoisDTO = etatDetteMoisMapper.toDto(etatDetteMois);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(etatDetteMoisDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the EtatDetteMois in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    void getAllEtatDetteMois() {
        // Initialize the database
        insertedEtatDetteMois = etatDetteMoisRepository.save(etatDetteMois).block();

        // Get all the etatDetteMoisList
        webTestClient
            .get()
            .uri(ENTITY_API_URL + "?sort=id,desc")
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isOk()
            .expectHeader()
            .contentType(MediaType.APPLICATION_JSON)
            .expectBody()
            .jsonPath("$.[*].id")
            .value(hasItem(etatDetteMois.getId().intValue()))
            .jsonPath("$.[*].mois")
            .value(hasItem(DEFAULT_MOIS.toString()))
            .jsonPath("$.[*].montantPADu")
            .value(hasItem(sameNumber(DEFAULT_MONTANT_PA_DU)))
            .jsonPath("$.[*].montantPAVerse")
            .value(hasItem(sameNumber(DEFAULT_MONTANT_PA_VERSE)))
            .jsonPath("$.[*].montantASFR")
            .value(hasItem(sameNumber(DEFAULT_MONTANT_ASFR)))
            .jsonPath("$.[*].asfrSaisie")
            .value(hasItem(DEFAULT_ASFR_SAISIE))
            .jsonPath("$.[*].userMaj")
            .value(hasItem(DEFAULT_USER_MAJ))
            .jsonPath("$.[*].timeMaj")
            .value(hasItem(DEFAULT_TIME_MAJ.format(LOCAL_DATE_TIME_FORMAT)))
            .jsonPath("$.[*].numMaj")
            .value(hasItem(DEFAULT_NUM_MAJ));
    }

    @Test
    void getEtatDetteMois() {
        // Initialize the database
        insertedEtatDetteMois = etatDetteMoisRepository.save(etatDetteMois).block();

        // Get the etatDetteMois
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, etatDetteMois.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isOk()
            .expectHeader()
            .contentType(MediaType.APPLICATION_JSON)
            .expectBody()
            .jsonPath("$.id")
            .value(is(etatDetteMois.getId().intValue()))
            .jsonPath("$.mois")
            .value(is(DEFAULT_MOIS.toString()))
            .jsonPath("$.montantPADu")
            .value(is(sameNumber(DEFAULT_MONTANT_PA_DU)))
            .jsonPath("$.montantPAVerse")
            .value(is(sameNumber(DEFAULT_MONTANT_PA_VERSE)))
            .jsonPath("$.montantASFR")
            .value(is(sameNumber(DEFAULT_MONTANT_ASFR)))
            .jsonPath("$.asfrSaisie")
            .value(is(DEFAULT_ASFR_SAISIE))
            .jsonPath("$.userMaj")
            .value(is(DEFAULT_USER_MAJ))
            .jsonPath("$.timeMaj")
            .value(is(DEFAULT_TIME_MAJ.format(LOCAL_DATE_TIME_FORMAT)))
            .jsonPath("$.numMaj")
            .value(is(DEFAULT_NUM_MAJ));
    }

    @Test
    void getNonExistingEtatDetteMois() {
        // Get the etatDetteMois
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, Long.MAX_VALUE)
            .accept(MediaType.APPLICATION_PROBLEM_JSON)
            .exchange()
            .expectStatus()
            .isNotFound();
    }

    @Test
    void putExistingEtatDetteMois() throws Exception {
        // Initialize the database
        insertedEtatDetteMois = etatDetteMoisRepository.save(etatDetteMois).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the etatDetteMois
        EtatDetteMois updatedEtatDetteMois = etatDetteMoisRepository.findById(etatDetteMois.getId()).block();
        updatedEtatDetteMois
            .mois(UPDATED_MOIS)
            .montantPADu(UPDATED_MONTANT_PA_DU)
            .montantPAVerse(UPDATED_MONTANT_PA_VERSE)
            .montantASFR(UPDATED_MONTANT_ASFR)
            .asfrSaisie(UPDATED_ASFR_SAISIE)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);
        EtatDetteMoisDTO etatDetteMoisDTO = etatDetteMoisMapper.toDto(updatedEtatDetteMois);

        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, etatDetteMoisDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(etatDetteMoisDTO))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the EtatDetteMois in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedEtatDetteMoisToMatchAllProperties(updatedEtatDetteMois);
    }

    @Test
    void putNonExistingEtatDetteMois() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        etatDetteMois.setId(longCount.incrementAndGet());

        // Create the EtatDetteMois
        EtatDetteMoisDTO etatDetteMoisDTO = etatDetteMoisMapper.toDto(etatDetteMois);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, etatDetteMoisDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(etatDetteMoisDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the EtatDetteMois in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithIdMismatchEtatDetteMois() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        etatDetteMois.setId(longCount.incrementAndGet());

        // Create the EtatDetteMois
        EtatDetteMoisDTO etatDetteMoisDTO = etatDetteMoisMapper.toDto(etatDetteMois);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(etatDetteMoisDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the EtatDetteMois in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithMissingIdPathParamEtatDetteMois() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        etatDetteMois.setId(longCount.incrementAndGet());

        // Create the EtatDetteMois
        EtatDetteMoisDTO etatDetteMoisDTO = etatDetteMoisMapper.toDto(etatDetteMois);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(etatDetteMoisDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the EtatDetteMois in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void partialUpdateEtatDetteMoisWithPatch() throws Exception {
        // Initialize the database
        insertedEtatDetteMois = etatDetteMoisRepository.save(etatDetteMois).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the etatDetteMois using partial update
        EtatDetteMois partialUpdatedEtatDetteMois = new EtatDetteMois();
        partialUpdatedEtatDetteMois.setId(etatDetteMois.getId());

        partialUpdatedEtatDetteMois.montantPADu(UPDATED_MONTANT_PA_DU).montantASFR(UPDATED_MONTANT_ASFR).numMaj(UPDATED_NUM_MAJ);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedEtatDetteMois.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedEtatDetteMois))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the EtatDetteMois in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEtatDetteMoisUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedEtatDetteMois, etatDetteMois),
            getPersistedEtatDetteMois(etatDetteMois)
        );
    }

    @Test
    void fullUpdateEtatDetteMoisWithPatch() throws Exception {
        // Initialize the database
        insertedEtatDetteMois = etatDetteMoisRepository.save(etatDetteMois).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the etatDetteMois using partial update
        EtatDetteMois partialUpdatedEtatDetteMois = new EtatDetteMois();
        partialUpdatedEtatDetteMois.setId(etatDetteMois.getId());

        partialUpdatedEtatDetteMois
            .mois(UPDATED_MOIS)
            .montantPADu(UPDATED_MONTANT_PA_DU)
            .montantPAVerse(UPDATED_MONTANT_PA_VERSE)
            .montantASFR(UPDATED_MONTANT_ASFR)
            .asfrSaisie(UPDATED_ASFR_SAISIE)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedEtatDetteMois.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedEtatDetteMois))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the EtatDetteMois in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEtatDetteMoisUpdatableFieldsEquals(partialUpdatedEtatDetteMois, getPersistedEtatDetteMois(partialUpdatedEtatDetteMois));
    }

    @Test
    void patchNonExistingEtatDetteMois() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        etatDetteMois.setId(longCount.incrementAndGet());

        // Create the EtatDetteMois
        EtatDetteMoisDTO etatDetteMoisDTO = etatDetteMoisMapper.toDto(etatDetteMois);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, etatDetteMoisDTO.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(etatDetteMoisDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the EtatDetteMois in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithIdMismatchEtatDetteMois() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        etatDetteMois.setId(longCount.incrementAndGet());

        // Create the EtatDetteMois
        EtatDetteMoisDTO etatDetteMoisDTO = etatDetteMoisMapper.toDto(etatDetteMois);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(etatDetteMoisDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the EtatDetteMois in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithMissingIdPathParamEtatDetteMois() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        etatDetteMois.setId(longCount.incrementAndGet());

        // Create the EtatDetteMois
        EtatDetteMoisDTO etatDetteMoisDTO = etatDetteMoisMapper.toDto(etatDetteMois);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(etatDetteMoisDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the EtatDetteMois in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void deleteEtatDetteMois() {
        // Initialize the database
        insertedEtatDetteMois = etatDetteMoisRepository.save(etatDetteMois).block();

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the etatDetteMois
        webTestClient
            .delete()
            .uri(ENTITY_API_URL_ID, etatDetteMois.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isNoContent();

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return etatDetteMoisRepository.count().block();
    }

    protected void assertIncrementedRepositoryCount(long countBefore) {
        assertThat(countBefore + 1).isEqualTo(getRepositoryCount());
    }

    protected void assertDecrementedRepositoryCount(long countBefore) {
        assertThat(countBefore - 1).isEqualTo(getRepositoryCount());
    }

    protected void assertSameRepositoryCount(long countBefore) {
        assertThat(countBefore).isEqualTo(getRepositoryCount());
    }

    protected EtatDetteMois getPersistedEtatDetteMois(EtatDetteMois etatDetteMois) {
        return etatDetteMoisRepository.findById(etatDetteMois.getId()).block();
    }

    protected void assertPersistedEtatDetteMoisToMatchAllProperties(EtatDetteMois expectedEtatDetteMois) {
        // Test fails because reactive api returns an empty object instead of null
        // assertEtatDetteMoisAllPropertiesEquals(expectedEtatDetteMois, getPersistedEtatDetteMois(expectedEtatDetteMois));
        assertEtatDetteMoisUpdatableFieldsEquals(expectedEtatDetteMois, getPersistedEtatDetteMois(expectedEtatDetteMois));
    }

    protected void assertPersistedEtatDetteMoisToMatchUpdatableProperties(EtatDetteMois expectedEtatDetteMois) {
        // Test fails because reactive api returns an empty object instead of null
        // assertEtatDetteMoisAllUpdatablePropertiesEquals(expectedEtatDetteMois, getPersistedEtatDetteMois(expectedEtatDetteMois));
        assertEtatDetteMoisUpdatableFieldsEquals(expectedEtatDetteMois, getPersistedEtatDetteMois(expectedEtatDetteMois));
    }
}
