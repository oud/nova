package com.mycompany.nova.web.rest;

import static com.mycompany.nova.domain.BeneficiaireAsserts.*;
import static com.mycompany.nova.web.rest.TestUtil.createUpdateProxyForBean;
import static com.mycompany.nova.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.is;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.nova.IntegrationTest;
import com.mycompany.nova.domain.Beneficiaire;
import com.mycompany.nova.repository.BeneficiaireRepository;
import com.mycompany.nova.repository.EntityManager;
import com.mycompany.nova.service.dto.BeneficiaireDTO;
import com.mycompany.nova.service.mapper.BeneficiaireMapper;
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
 * Integration tests for the {@link BeneficiaireResource} REST controller.
 */
@IntegrationTest
@AutoConfigureWebTestClient(timeout = IntegrationTest.DEFAULT_ENTITY_TIMEOUT)
@WithMockUser
class BeneficiaireResourceIT {

    private static final DateTimeFormatter LOCAL_DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final BigDecimal DEFAULT_MONTANT_BASE_PA = new BigDecimal(1);
    private static final BigDecimal UPDATED_MONTANT_BASE_PA = new BigDecimal(2);

    private static final LocalDate DEFAULT_DATE_SORTIE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DATE_SORTIE = LocalDate.now(ZoneId.systemDefault());

    private static final String DEFAULT_USER_MAJ = "AAAAAAAAAA";
    private static final String UPDATED_USER_MAJ = "BBBBBBBBBB";

    private static final LocalTime DEFAULT_TIME_MAJ = LocalTime.NOON;
    private static final LocalTime UPDATED_TIME_MAJ = LocalTime.MAX.withNano(0);

    private static final Integer DEFAULT_NUM_MAJ = 1;
    private static final Integer UPDATED_NUM_MAJ = 2;

    private static final String ENTITY_API_URL = "/api/beneficiaires";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private BeneficiaireRepository beneficiaireRepository;

    @Autowired
    private BeneficiaireMapper beneficiaireMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private WebTestClient webTestClient;

    private Beneficiaire beneficiaire;

    private Beneficiaire insertedBeneficiaire;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Beneficiaire createEntity() {
        return new Beneficiaire()
            .montantBasePA(DEFAULT_MONTANT_BASE_PA)
            .dateSortie(DEFAULT_DATE_SORTIE)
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
    public static Beneficiaire createUpdatedEntity() {
        return new Beneficiaire()
            .montantBasePA(UPDATED_MONTANT_BASE_PA)
            .dateSortie(UPDATED_DATE_SORTIE)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);
    }

    public static void deleteEntities(EntityManager em) {
        try {
            em.deleteAll(Beneficiaire.class).block();
        } catch (Exception e) {
            // It can fail, if other entities are still referring this - it will be removed later.
        }
    }

    @BeforeEach
    void initTest() {
        beneficiaire = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedBeneficiaire != null) {
            beneficiaireRepository.delete(insertedBeneficiaire).block();
            insertedBeneficiaire = null;
        }
        deleteEntities(em);
    }

    @Test
    void createBeneficiaire() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Beneficiaire
        BeneficiaireDTO beneficiaireDTO = beneficiaireMapper.toDto(beneficiaire);
        var returnedBeneficiaireDTO = webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(beneficiaireDTO))
            .exchange()
            .expectStatus()
            .isCreated()
            .expectBody(BeneficiaireDTO.class)
            .returnResult()
            .getResponseBody();

        // Validate the Beneficiaire in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedBeneficiaire = beneficiaireMapper.toEntity(returnedBeneficiaireDTO);
        assertBeneficiaireUpdatableFieldsEquals(returnedBeneficiaire, getPersistedBeneficiaire(returnedBeneficiaire));

        insertedBeneficiaire = returnedBeneficiaire;
    }

    @Test
    void createBeneficiaireWithExistingId() throws Exception {
        // Create the Beneficiaire with an existing ID
        beneficiaire.setId(1L);
        BeneficiaireDTO beneficiaireDTO = beneficiaireMapper.toDto(beneficiaire);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(beneficiaireDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Beneficiaire in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    void getAllBeneficiaires() {
        // Initialize the database
        insertedBeneficiaire = beneficiaireRepository.save(beneficiaire).block();

        // Get all the beneficiaireList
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
            .value(hasItem(beneficiaire.getId().intValue()))
            .jsonPath("$.[*].montantBasePA")
            .value(hasItem(sameNumber(DEFAULT_MONTANT_BASE_PA)))
            .jsonPath("$.[*].dateSortie")
            .value(hasItem(DEFAULT_DATE_SORTIE.toString()))
            .jsonPath("$.[*].userMaj")
            .value(hasItem(DEFAULT_USER_MAJ))
            .jsonPath("$.[*].timeMaj")
            .value(hasItem(DEFAULT_TIME_MAJ.format(LOCAL_DATE_TIME_FORMAT)))
            .jsonPath("$.[*].numMaj")
            .value(hasItem(DEFAULT_NUM_MAJ));
    }

    @Test
    void getBeneficiaire() {
        // Initialize the database
        insertedBeneficiaire = beneficiaireRepository.save(beneficiaire).block();

        // Get the beneficiaire
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, beneficiaire.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isOk()
            .expectHeader()
            .contentType(MediaType.APPLICATION_JSON)
            .expectBody()
            .jsonPath("$.id")
            .value(is(beneficiaire.getId().intValue()))
            .jsonPath("$.montantBasePA")
            .value(is(sameNumber(DEFAULT_MONTANT_BASE_PA)))
            .jsonPath("$.dateSortie")
            .value(is(DEFAULT_DATE_SORTIE.toString()))
            .jsonPath("$.userMaj")
            .value(is(DEFAULT_USER_MAJ))
            .jsonPath("$.timeMaj")
            .value(is(DEFAULT_TIME_MAJ.format(LOCAL_DATE_TIME_FORMAT)))
            .jsonPath("$.numMaj")
            .value(is(DEFAULT_NUM_MAJ));
    }

    @Test
    void getNonExistingBeneficiaire() {
        // Get the beneficiaire
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, Long.MAX_VALUE)
            .accept(MediaType.APPLICATION_PROBLEM_JSON)
            .exchange()
            .expectStatus()
            .isNotFound();
    }

    @Test
    void putExistingBeneficiaire() throws Exception {
        // Initialize the database
        insertedBeneficiaire = beneficiaireRepository.save(beneficiaire).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the beneficiaire
        Beneficiaire updatedBeneficiaire = beneficiaireRepository.findById(beneficiaire.getId()).block();
        updatedBeneficiaire
            .montantBasePA(UPDATED_MONTANT_BASE_PA)
            .dateSortie(UPDATED_DATE_SORTIE)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);
        BeneficiaireDTO beneficiaireDTO = beneficiaireMapper.toDto(updatedBeneficiaire);

        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, beneficiaireDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(beneficiaireDTO))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the Beneficiaire in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedBeneficiaireToMatchAllProperties(updatedBeneficiaire);
    }

    @Test
    void putNonExistingBeneficiaire() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        beneficiaire.setId(longCount.incrementAndGet());

        // Create the Beneficiaire
        BeneficiaireDTO beneficiaireDTO = beneficiaireMapper.toDto(beneficiaire);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, beneficiaireDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(beneficiaireDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Beneficiaire in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithIdMismatchBeneficiaire() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        beneficiaire.setId(longCount.incrementAndGet());

        // Create the Beneficiaire
        BeneficiaireDTO beneficiaireDTO = beneficiaireMapper.toDto(beneficiaire);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(beneficiaireDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Beneficiaire in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithMissingIdPathParamBeneficiaire() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        beneficiaire.setId(longCount.incrementAndGet());

        // Create the Beneficiaire
        BeneficiaireDTO beneficiaireDTO = beneficiaireMapper.toDto(beneficiaire);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(beneficiaireDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the Beneficiaire in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void partialUpdateBeneficiaireWithPatch() throws Exception {
        // Initialize the database
        insertedBeneficiaire = beneficiaireRepository.save(beneficiaire).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the beneficiaire using partial update
        Beneficiaire partialUpdatedBeneficiaire = new Beneficiaire();
        partialUpdatedBeneficiaire.setId(beneficiaire.getId());

        partialUpdatedBeneficiaire.dateSortie(UPDATED_DATE_SORTIE);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedBeneficiaire.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedBeneficiaire))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the Beneficiaire in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertBeneficiaireUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedBeneficiaire, beneficiaire),
            getPersistedBeneficiaire(beneficiaire)
        );
    }

    @Test
    void fullUpdateBeneficiaireWithPatch() throws Exception {
        // Initialize the database
        insertedBeneficiaire = beneficiaireRepository.save(beneficiaire).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the beneficiaire using partial update
        Beneficiaire partialUpdatedBeneficiaire = new Beneficiaire();
        partialUpdatedBeneficiaire.setId(beneficiaire.getId());

        partialUpdatedBeneficiaire
            .montantBasePA(UPDATED_MONTANT_BASE_PA)
            .dateSortie(UPDATED_DATE_SORTIE)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedBeneficiaire.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedBeneficiaire))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the Beneficiaire in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertBeneficiaireUpdatableFieldsEquals(partialUpdatedBeneficiaire, getPersistedBeneficiaire(partialUpdatedBeneficiaire));
    }

    @Test
    void patchNonExistingBeneficiaire() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        beneficiaire.setId(longCount.incrementAndGet());

        // Create the Beneficiaire
        BeneficiaireDTO beneficiaireDTO = beneficiaireMapper.toDto(beneficiaire);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, beneficiaireDTO.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(beneficiaireDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Beneficiaire in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithIdMismatchBeneficiaire() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        beneficiaire.setId(longCount.incrementAndGet());

        // Create the Beneficiaire
        BeneficiaireDTO beneficiaireDTO = beneficiaireMapper.toDto(beneficiaire);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(beneficiaireDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Beneficiaire in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithMissingIdPathParamBeneficiaire() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        beneficiaire.setId(longCount.incrementAndGet());

        // Create the Beneficiaire
        BeneficiaireDTO beneficiaireDTO = beneficiaireMapper.toDto(beneficiaire);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(beneficiaireDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the Beneficiaire in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void deleteBeneficiaire() {
        // Initialize the database
        insertedBeneficiaire = beneficiaireRepository.save(beneficiaire).block();

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the beneficiaire
        webTestClient
            .delete()
            .uri(ENTITY_API_URL_ID, beneficiaire.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isNoContent();

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return beneficiaireRepository.count().block();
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

    protected Beneficiaire getPersistedBeneficiaire(Beneficiaire beneficiaire) {
        return beneficiaireRepository.findById(beneficiaire.getId()).block();
    }

    protected void assertPersistedBeneficiaireToMatchAllProperties(Beneficiaire expectedBeneficiaire) {
        // Test fails because reactive api returns an empty object instead of null
        // assertBeneficiaireAllPropertiesEquals(expectedBeneficiaire, getPersistedBeneficiaire(expectedBeneficiaire));
        assertBeneficiaireUpdatableFieldsEquals(expectedBeneficiaire, getPersistedBeneficiaire(expectedBeneficiaire));
    }

    protected void assertPersistedBeneficiaireToMatchUpdatableProperties(Beneficiaire expectedBeneficiaire) {
        // Test fails because reactive api returns an empty object instead of null
        // assertBeneficiaireAllUpdatablePropertiesEquals(expectedBeneficiaire, getPersistedBeneficiaire(expectedBeneficiaire));
        assertBeneficiaireUpdatableFieldsEquals(expectedBeneficiaire, getPersistedBeneficiaire(expectedBeneficiaire));
    }
}
