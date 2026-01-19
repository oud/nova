package com.mycompany.nova.web.rest;

import static com.mycompany.nova.domain.EcheancierMoisAsserts.*;
import static com.mycompany.nova.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.is;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.nova.IntegrationTest;
import com.mycompany.nova.domain.EcheancierMois;
import com.mycompany.nova.domain.enumeration.StatutEcheancierMois;
import com.mycompany.nova.repository.EcheancierMoisRepository;
import com.mycompany.nova.repository.EntityManager;
import com.mycompany.nova.service.dto.EcheancierMoisDTO;
import com.mycompany.nova.service.mapper.EcheancierMoisMapper;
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
 * Integration tests for the {@link EcheancierMoisResource} REST controller.
 */
@IntegrationTest
@AutoConfigureWebTestClient(timeout = IntegrationTest.DEFAULT_ENTITY_TIMEOUT)
@WithMockUser
class EcheancierMoisResourceIT {

    private static final DateTimeFormatter LOCAL_DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final LocalDate DEFAULT_MOIS = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_MOIS = LocalDate.now(ZoneId.systemDefault());

    private static final Boolean DEFAULT_CREANCES_VISIBLES_RECOUVREES = false;
    private static final Boolean UPDATED_CREANCES_VISIBLES_RECOUVREES = true;

    private static final StatutEcheancierMois DEFAULT_CD_STATUT_ACTUEL = StatutEcheancierMois.ACTIF;
    private static final StatutEcheancierMois UPDATED_CD_STATUT_ACTUEL = StatutEcheancierMois.SUSPENDU;

    private static final String DEFAULT_USER_MAJ = "AAAAAAAAAA";
    private static final String UPDATED_USER_MAJ = "BBBBBBBBBB";

    private static final LocalTime DEFAULT_TIME_MAJ = LocalTime.NOON;
    private static final LocalTime UPDATED_TIME_MAJ = LocalTime.MAX.withNano(0);

    private static final Integer DEFAULT_NUM_MAJ = 1;
    private static final Integer UPDATED_NUM_MAJ = 2;

    private static final String ENTITY_API_URL = "/api/echeancier-mois";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private EcheancierMoisRepository echeancierMoisRepository;

    @Autowired
    private EcheancierMoisMapper echeancierMoisMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private WebTestClient webTestClient;

    private EcheancierMois echeancierMois;

    private EcheancierMois insertedEcheancierMois;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EcheancierMois createEntity() {
        return new EcheancierMois()
            .mois(DEFAULT_MOIS)
            .creancesVisiblesRecouvrees(DEFAULT_CREANCES_VISIBLES_RECOUVREES)
            .cdStatutActuel(DEFAULT_CD_STATUT_ACTUEL)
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
    public static EcheancierMois createUpdatedEntity() {
        return new EcheancierMois()
            .mois(UPDATED_MOIS)
            .creancesVisiblesRecouvrees(UPDATED_CREANCES_VISIBLES_RECOUVREES)
            .cdStatutActuel(UPDATED_CD_STATUT_ACTUEL)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);
    }

    public static void deleteEntities(EntityManager em) {
        try {
            em.deleteAll(EcheancierMois.class).block();
        } catch (Exception e) {
            // It can fail, if other entities are still referring this - it will be removed later.
        }
    }

    @BeforeEach
    void initTest() {
        echeancierMois = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedEcheancierMois != null) {
            echeancierMoisRepository.delete(insertedEcheancierMois).block();
            insertedEcheancierMois = null;
        }
        deleteEntities(em);
    }

    @Test
    void createEcheancierMois() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the EcheancierMois
        EcheancierMoisDTO echeancierMoisDTO = echeancierMoisMapper.toDto(echeancierMois);
        var returnedEcheancierMoisDTO = webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(echeancierMoisDTO))
            .exchange()
            .expectStatus()
            .isCreated()
            .expectBody(EcheancierMoisDTO.class)
            .returnResult()
            .getResponseBody();

        // Validate the EcheancierMois in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedEcheancierMois = echeancierMoisMapper.toEntity(returnedEcheancierMoisDTO);
        assertEcheancierMoisUpdatableFieldsEquals(returnedEcheancierMois, getPersistedEcheancierMois(returnedEcheancierMois));

        insertedEcheancierMois = returnedEcheancierMois;
    }

    @Test
    void createEcheancierMoisWithExistingId() throws Exception {
        // Create the EcheancierMois with an existing ID
        echeancierMois.setId(1L);
        EcheancierMoisDTO echeancierMoisDTO = echeancierMoisMapper.toDto(echeancierMois);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(echeancierMoisDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the EcheancierMois in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    void getAllEcheancierMois() {
        // Initialize the database
        insertedEcheancierMois = echeancierMoisRepository.save(echeancierMois).block();

        // Get all the echeancierMoisList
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
            .value(hasItem(echeancierMois.getId().intValue()))
            .jsonPath("$.[*].mois")
            .value(hasItem(DEFAULT_MOIS.toString()))
            .jsonPath("$.[*].creancesVisiblesRecouvrees")
            .value(hasItem(DEFAULT_CREANCES_VISIBLES_RECOUVREES))
            .jsonPath("$.[*].cdStatutActuel")
            .value(hasItem(DEFAULT_CD_STATUT_ACTUEL.toString()))
            .jsonPath("$.[*].userMaj")
            .value(hasItem(DEFAULT_USER_MAJ))
            .jsonPath("$.[*].timeMaj")
            .value(hasItem(DEFAULT_TIME_MAJ.format(LOCAL_DATE_TIME_FORMAT)))
            .jsonPath("$.[*].numMaj")
            .value(hasItem(DEFAULT_NUM_MAJ));
    }

    @Test
    void getEcheancierMois() {
        // Initialize the database
        insertedEcheancierMois = echeancierMoisRepository.save(echeancierMois).block();

        // Get the echeancierMois
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, echeancierMois.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isOk()
            .expectHeader()
            .contentType(MediaType.APPLICATION_JSON)
            .expectBody()
            .jsonPath("$.id")
            .value(is(echeancierMois.getId().intValue()))
            .jsonPath("$.mois")
            .value(is(DEFAULT_MOIS.toString()))
            .jsonPath("$.creancesVisiblesRecouvrees")
            .value(is(DEFAULT_CREANCES_VISIBLES_RECOUVREES))
            .jsonPath("$.cdStatutActuel")
            .value(is(DEFAULT_CD_STATUT_ACTUEL.toString()))
            .jsonPath("$.userMaj")
            .value(is(DEFAULT_USER_MAJ))
            .jsonPath("$.timeMaj")
            .value(is(DEFAULT_TIME_MAJ.format(LOCAL_DATE_TIME_FORMAT)))
            .jsonPath("$.numMaj")
            .value(is(DEFAULT_NUM_MAJ));
    }

    @Test
    void getNonExistingEcheancierMois() {
        // Get the echeancierMois
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, Long.MAX_VALUE)
            .accept(MediaType.APPLICATION_PROBLEM_JSON)
            .exchange()
            .expectStatus()
            .isNotFound();
    }

    @Test
    void putExistingEcheancierMois() throws Exception {
        // Initialize the database
        insertedEcheancierMois = echeancierMoisRepository.save(echeancierMois).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the echeancierMois
        EcheancierMois updatedEcheancierMois = echeancierMoisRepository.findById(echeancierMois.getId()).block();
        updatedEcheancierMois
            .mois(UPDATED_MOIS)
            .creancesVisiblesRecouvrees(UPDATED_CREANCES_VISIBLES_RECOUVREES)
            .cdStatutActuel(UPDATED_CD_STATUT_ACTUEL)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);
        EcheancierMoisDTO echeancierMoisDTO = echeancierMoisMapper.toDto(updatedEcheancierMois);

        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, echeancierMoisDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(echeancierMoisDTO))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the EcheancierMois in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedEcheancierMoisToMatchAllProperties(updatedEcheancierMois);
    }

    @Test
    void putNonExistingEcheancierMois() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        echeancierMois.setId(longCount.incrementAndGet());

        // Create the EcheancierMois
        EcheancierMoisDTO echeancierMoisDTO = echeancierMoisMapper.toDto(echeancierMois);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, echeancierMoisDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(echeancierMoisDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the EcheancierMois in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithIdMismatchEcheancierMois() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        echeancierMois.setId(longCount.incrementAndGet());

        // Create the EcheancierMois
        EcheancierMoisDTO echeancierMoisDTO = echeancierMoisMapper.toDto(echeancierMois);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(echeancierMoisDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the EcheancierMois in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithMissingIdPathParamEcheancierMois() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        echeancierMois.setId(longCount.incrementAndGet());

        // Create the EcheancierMois
        EcheancierMoisDTO echeancierMoisDTO = echeancierMoisMapper.toDto(echeancierMois);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(echeancierMoisDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the EcheancierMois in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void partialUpdateEcheancierMoisWithPatch() throws Exception {
        // Initialize the database
        insertedEcheancierMois = echeancierMoisRepository.save(echeancierMois).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the echeancierMois using partial update
        EcheancierMois partialUpdatedEcheancierMois = new EcheancierMois();
        partialUpdatedEcheancierMois.setId(echeancierMois.getId());

        partialUpdatedEcheancierMois
            .creancesVisiblesRecouvrees(UPDATED_CREANCES_VISIBLES_RECOUVREES)
            .userMaj(UPDATED_USER_MAJ)
            .numMaj(UPDATED_NUM_MAJ);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedEcheancierMois.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedEcheancierMois))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the EcheancierMois in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEcheancierMoisUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedEcheancierMois, echeancierMois),
            getPersistedEcheancierMois(echeancierMois)
        );
    }

    @Test
    void fullUpdateEcheancierMoisWithPatch() throws Exception {
        // Initialize the database
        insertedEcheancierMois = echeancierMoisRepository.save(echeancierMois).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the echeancierMois using partial update
        EcheancierMois partialUpdatedEcheancierMois = new EcheancierMois();
        partialUpdatedEcheancierMois.setId(echeancierMois.getId());

        partialUpdatedEcheancierMois
            .mois(UPDATED_MOIS)
            .creancesVisiblesRecouvrees(UPDATED_CREANCES_VISIBLES_RECOUVREES)
            .cdStatutActuel(UPDATED_CD_STATUT_ACTUEL)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedEcheancierMois.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedEcheancierMois))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the EcheancierMois in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEcheancierMoisUpdatableFieldsEquals(partialUpdatedEcheancierMois, getPersistedEcheancierMois(partialUpdatedEcheancierMois));
    }

    @Test
    void patchNonExistingEcheancierMois() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        echeancierMois.setId(longCount.incrementAndGet());

        // Create the EcheancierMois
        EcheancierMoisDTO echeancierMoisDTO = echeancierMoisMapper.toDto(echeancierMois);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, echeancierMoisDTO.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(echeancierMoisDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the EcheancierMois in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithIdMismatchEcheancierMois() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        echeancierMois.setId(longCount.incrementAndGet());

        // Create the EcheancierMois
        EcheancierMoisDTO echeancierMoisDTO = echeancierMoisMapper.toDto(echeancierMois);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(echeancierMoisDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the EcheancierMois in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithMissingIdPathParamEcheancierMois() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        echeancierMois.setId(longCount.incrementAndGet());

        // Create the EcheancierMois
        EcheancierMoisDTO echeancierMoisDTO = echeancierMoisMapper.toDto(echeancierMois);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(echeancierMoisDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the EcheancierMois in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void deleteEcheancierMois() {
        // Initialize the database
        insertedEcheancierMois = echeancierMoisRepository.save(echeancierMois).block();

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the echeancierMois
        webTestClient
            .delete()
            .uri(ENTITY_API_URL_ID, echeancierMois.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isNoContent();

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return echeancierMoisRepository.count().block();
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

    protected EcheancierMois getPersistedEcheancierMois(EcheancierMois echeancierMois) {
        return echeancierMoisRepository.findById(echeancierMois.getId()).block();
    }

    protected void assertPersistedEcheancierMoisToMatchAllProperties(EcheancierMois expectedEcheancierMois) {
        // Test fails because reactive api returns an empty object instead of null
        // assertEcheancierMoisAllPropertiesEquals(expectedEcheancierMois, getPersistedEcheancierMois(expectedEcheancierMois));
        assertEcheancierMoisUpdatableFieldsEquals(expectedEcheancierMois, getPersistedEcheancierMois(expectedEcheancierMois));
    }

    protected void assertPersistedEcheancierMoisToMatchUpdatableProperties(EcheancierMois expectedEcheancierMois) {
        // Test fails because reactive api returns an empty object instead of null
        // assertEcheancierMoisAllUpdatablePropertiesEquals(expectedEcheancierMois, getPersistedEcheancierMois(expectedEcheancierMois));
        assertEcheancierMoisUpdatableFieldsEquals(expectedEcheancierMois, getPersistedEcheancierMois(expectedEcheancierMois));
    }
}
