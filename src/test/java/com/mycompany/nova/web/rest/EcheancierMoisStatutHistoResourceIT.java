package com.mycompany.nova.web.rest;

import static com.mycompany.nova.domain.EcheancierMoisStatutHistoAsserts.*;
import static com.mycompany.nova.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.is;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.nova.IntegrationTest;
import com.mycompany.nova.domain.EcheancierMoisStatutHisto;
import com.mycompany.nova.domain.enumeration.StatutEcheancierMois;
import com.mycompany.nova.repository.EcheancierMoisStatutHistoRepository;
import com.mycompany.nova.repository.EntityManager;
import com.mycompany.nova.service.dto.EcheancierMoisStatutHistoDTO;
import com.mycompany.nova.service.mapper.EcheancierMoisStatutHistoMapper;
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
 * Integration tests for the {@link EcheancierMoisStatutHistoResource} REST controller.
 */
@IntegrationTest
@AutoConfigureWebTestClient(timeout = IntegrationTest.DEFAULT_ENTITY_TIMEOUT)
@WithMockUser
class EcheancierMoisStatutHistoResourceIT {

    private static final StatutEcheancierMois DEFAULT_CD_STATUT = StatutEcheancierMois.ACTIF;
    private static final StatutEcheancierMois UPDATED_CD_STATUT = StatutEcheancierMois.SUSPENDU;

    private static final String DEFAULT_USER_CREATION = "AAAAAAAAAA";
    private static final String UPDATED_USER_CREATION = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/echeancier-mois-statut-histos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private EcheancierMoisStatutHistoRepository echeancierMoisStatutHistoRepository;

    @Autowired
    private EcheancierMoisStatutHistoMapper echeancierMoisStatutHistoMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private WebTestClient webTestClient;

    private EcheancierMoisStatutHisto echeancierMoisStatutHisto;

    private EcheancierMoisStatutHisto insertedEcheancierMoisStatutHisto;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EcheancierMoisStatutHisto createEntity() {
        return new EcheancierMoisStatutHisto().cdStatut(DEFAULT_CD_STATUT).userCreation(DEFAULT_USER_CREATION);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EcheancierMoisStatutHisto createUpdatedEntity() {
        return new EcheancierMoisStatutHisto().cdStatut(UPDATED_CD_STATUT).userCreation(UPDATED_USER_CREATION);
    }

    public static void deleteEntities(EntityManager em) {
        try {
            em.deleteAll(EcheancierMoisStatutHisto.class).block();
        } catch (Exception e) {
            // It can fail, if other entities are still referring this - it will be removed later.
        }
    }

    @BeforeEach
    void initTest() {
        echeancierMoisStatutHisto = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedEcheancierMoisStatutHisto != null) {
            echeancierMoisStatutHistoRepository.delete(insertedEcheancierMoisStatutHisto).block();
            insertedEcheancierMoisStatutHisto = null;
        }
        deleteEntities(em);
    }

    @Test
    void createEcheancierMoisStatutHisto() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the EcheancierMoisStatutHisto
        EcheancierMoisStatutHistoDTO echeancierMoisStatutHistoDTO = echeancierMoisStatutHistoMapper.toDto(echeancierMoisStatutHisto);
        var returnedEcheancierMoisStatutHistoDTO = webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(echeancierMoisStatutHistoDTO))
            .exchange()
            .expectStatus()
            .isCreated()
            .expectBody(EcheancierMoisStatutHistoDTO.class)
            .returnResult()
            .getResponseBody();

        // Validate the EcheancierMoisStatutHisto in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedEcheancierMoisStatutHisto = echeancierMoisStatutHistoMapper.toEntity(returnedEcheancierMoisStatutHistoDTO);
        assertEcheancierMoisStatutHistoUpdatableFieldsEquals(
            returnedEcheancierMoisStatutHisto,
            getPersistedEcheancierMoisStatutHisto(returnedEcheancierMoisStatutHisto)
        );

        insertedEcheancierMoisStatutHisto = returnedEcheancierMoisStatutHisto;
    }

    @Test
    void createEcheancierMoisStatutHistoWithExistingId() throws Exception {
        // Create the EcheancierMoisStatutHisto with an existing ID
        echeancierMoisStatutHisto.setId(1L);
        EcheancierMoisStatutHistoDTO echeancierMoisStatutHistoDTO = echeancierMoisStatutHistoMapper.toDto(echeancierMoisStatutHisto);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(echeancierMoisStatutHistoDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the EcheancierMoisStatutHisto in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    void getAllEcheancierMoisStatutHistos() {
        // Initialize the database
        insertedEcheancierMoisStatutHisto = echeancierMoisStatutHistoRepository.save(echeancierMoisStatutHisto).block();

        // Get all the echeancierMoisStatutHistoList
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
            .value(hasItem(echeancierMoisStatutHisto.getId().intValue()))
            .jsonPath("$.[*].cdStatut")
            .value(hasItem(DEFAULT_CD_STATUT.toString()))
            .jsonPath("$.[*].userCreation")
            .value(hasItem(DEFAULT_USER_CREATION));
    }

    @Test
    void getEcheancierMoisStatutHisto() {
        // Initialize the database
        insertedEcheancierMoisStatutHisto = echeancierMoisStatutHistoRepository.save(echeancierMoisStatutHisto).block();

        // Get the echeancierMoisStatutHisto
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, echeancierMoisStatutHisto.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isOk()
            .expectHeader()
            .contentType(MediaType.APPLICATION_JSON)
            .expectBody()
            .jsonPath("$.id")
            .value(is(echeancierMoisStatutHisto.getId().intValue()))
            .jsonPath("$.cdStatut")
            .value(is(DEFAULT_CD_STATUT.toString()))
            .jsonPath("$.userCreation")
            .value(is(DEFAULT_USER_CREATION));
    }

    @Test
    void getNonExistingEcheancierMoisStatutHisto() {
        // Get the echeancierMoisStatutHisto
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, Long.MAX_VALUE)
            .accept(MediaType.APPLICATION_PROBLEM_JSON)
            .exchange()
            .expectStatus()
            .isNotFound();
    }

    @Test
    void putExistingEcheancierMoisStatutHisto() throws Exception {
        // Initialize the database
        insertedEcheancierMoisStatutHisto = echeancierMoisStatutHistoRepository.save(echeancierMoisStatutHisto).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the echeancierMoisStatutHisto
        EcheancierMoisStatutHisto updatedEcheancierMoisStatutHisto = echeancierMoisStatutHistoRepository
            .findById(echeancierMoisStatutHisto.getId())
            .block();
        updatedEcheancierMoisStatutHisto.cdStatut(UPDATED_CD_STATUT).userCreation(UPDATED_USER_CREATION);
        EcheancierMoisStatutHistoDTO echeancierMoisStatutHistoDTO = echeancierMoisStatutHistoMapper.toDto(updatedEcheancierMoisStatutHisto);

        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, echeancierMoisStatutHistoDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(echeancierMoisStatutHistoDTO))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the EcheancierMoisStatutHisto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedEcheancierMoisStatutHistoToMatchAllProperties(updatedEcheancierMoisStatutHisto);
    }

    @Test
    void putNonExistingEcheancierMoisStatutHisto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        echeancierMoisStatutHisto.setId(longCount.incrementAndGet());

        // Create the EcheancierMoisStatutHisto
        EcheancierMoisStatutHistoDTO echeancierMoisStatutHistoDTO = echeancierMoisStatutHistoMapper.toDto(echeancierMoisStatutHisto);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, echeancierMoisStatutHistoDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(echeancierMoisStatutHistoDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the EcheancierMoisStatutHisto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithIdMismatchEcheancierMoisStatutHisto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        echeancierMoisStatutHisto.setId(longCount.incrementAndGet());

        // Create the EcheancierMoisStatutHisto
        EcheancierMoisStatutHistoDTO echeancierMoisStatutHistoDTO = echeancierMoisStatutHistoMapper.toDto(echeancierMoisStatutHisto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(echeancierMoisStatutHistoDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the EcheancierMoisStatutHisto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithMissingIdPathParamEcheancierMoisStatutHisto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        echeancierMoisStatutHisto.setId(longCount.incrementAndGet());

        // Create the EcheancierMoisStatutHisto
        EcheancierMoisStatutHistoDTO echeancierMoisStatutHistoDTO = echeancierMoisStatutHistoMapper.toDto(echeancierMoisStatutHisto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(echeancierMoisStatutHistoDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the EcheancierMoisStatutHisto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void partialUpdateEcheancierMoisStatutHistoWithPatch() throws Exception {
        // Initialize the database
        insertedEcheancierMoisStatutHisto = echeancierMoisStatutHistoRepository.save(echeancierMoisStatutHisto).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the echeancierMoisStatutHisto using partial update
        EcheancierMoisStatutHisto partialUpdatedEcheancierMoisStatutHisto = new EcheancierMoisStatutHisto();
        partialUpdatedEcheancierMoisStatutHisto.setId(echeancierMoisStatutHisto.getId());

        partialUpdatedEcheancierMoisStatutHisto.cdStatut(UPDATED_CD_STATUT);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedEcheancierMoisStatutHisto.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedEcheancierMoisStatutHisto))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the EcheancierMoisStatutHisto in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEcheancierMoisStatutHistoUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedEcheancierMoisStatutHisto, echeancierMoisStatutHisto),
            getPersistedEcheancierMoisStatutHisto(echeancierMoisStatutHisto)
        );
    }

    @Test
    void fullUpdateEcheancierMoisStatutHistoWithPatch() throws Exception {
        // Initialize the database
        insertedEcheancierMoisStatutHisto = echeancierMoisStatutHistoRepository.save(echeancierMoisStatutHisto).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the echeancierMoisStatutHisto using partial update
        EcheancierMoisStatutHisto partialUpdatedEcheancierMoisStatutHisto = new EcheancierMoisStatutHisto();
        partialUpdatedEcheancierMoisStatutHisto.setId(echeancierMoisStatutHisto.getId());

        partialUpdatedEcheancierMoisStatutHisto.cdStatut(UPDATED_CD_STATUT).userCreation(UPDATED_USER_CREATION);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedEcheancierMoisStatutHisto.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedEcheancierMoisStatutHisto))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the EcheancierMoisStatutHisto in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEcheancierMoisStatutHistoUpdatableFieldsEquals(
            partialUpdatedEcheancierMoisStatutHisto,
            getPersistedEcheancierMoisStatutHisto(partialUpdatedEcheancierMoisStatutHisto)
        );
    }

    @Test
    void patchNonExistingEcheancierMoisStatutHisto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        echeancierMoisStatutHisto.setId(longCount.incrementAndGet());

        // Create the EcheancierMoisStatutHisto
        EcheancierMoisStatutHistoDTO echeancierMoisStatutHistoDTO = echeancierMoisStatutHistoMapper.toDto(echeancierMoisStatutHisto);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, echeancierMoisStatutHistoDTO.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(echeancierMoisStatutHistoDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the EcheancierMoisStatutHisto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithIdMismatchEcheancierMoisStatutHisto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        echeancierMoisStatutHisto.setId(longCount.incrementAndGet());

        // Create the EcheancierMoisStatutHisto
        EcheancierMoisStatutHistoDTO echeancierMoisStatutHistoDTO = echeancierMoisStatutHistoMapper.toDto(echeancierMoisStatutHisto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(echeancierMoisStatutHistoDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the EcheancierMoisStatutHisto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithMissingIdPathParamEcheancierMoisStatutHisto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        echeancierMoisStatutHisto.setId(longCount.incrementAndGet());

        // Create the EcheancierMoisStatutHisto
        EcheancierMoisStatutHistoDTO echeancierMoisStatutHistoDTO = echeancierMoisStatutHistoMapper.toDto(echeancierMoisStatutHisto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(echeancierMoisStatutHistoDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the EcheancierMoisStatutHisto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void deleteEcheancierMoisStatutHisto() {
        // Initialize the database
        insertedEcheancierMoisStatutHisto = echeancierMoisStatutHistoRepository.save(echeancierMoisStatutHisto).block();

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the echeancierMoisStatutHisto
        webTestClient
            .delete()
            .uri(ENTITY_API_URL_ID, echeancierMoisStatutHisto.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isNoContent();

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return echeancierMoisStatutHistoRepository.count().block();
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

    protected EcheancierMoisStatutHisto getPersistedEcheancierMoisStatutHisto(EcheancierMoisStatutHisto echeancierMoisStatutHisto) {
        return echeancierMoisStatutHistoRepository.findById(echeancierMoisStatutHisto.getId()).block();
    }

    protected void assertPersistedEcheancierMoisStatutHistoToMatchAllProperties(
        EcheancierMoisStatutHisto expectedEcheancierMoisStatutHisto
    ) {
        // Test fails because reactive api returns an empty object instead of null
        // assertEcheancierMoisStatutHistoAllPropertiesEquals(expectedEcheancierMoisStatutHisto, getPersistedEcheancierMoisStatutHisto(expectedEcheancierMoisStatutHisto));
        assertEcheancierMoisStatutHistoUpdatableFieldsEquals(
            expectedEcheancierMoisStatutHisto,
            getPersistedEcheancierMoisStatutHisto(expectedEcheancierMoisStatutHisto)
        );
    }

    protected void assertPersistedEcheancierMoisStatutHistoToMatchUpdatableProperties(
        EcheancierMoisStatutHisto expectedEcheancierMoisStatutHisto
    ) {
        // Test fails because reactive api returns an empty object instead of null
        // assertEcheancierMoisStatutHistoAllUpdatablePropertiesEquals(expectedEcheancierMoisStatutHisto, getPersistedEcheancierMoisStatutHisto(expectedEcheancierMoisStatutHisto));
        assertEcheancierMoisStatutHistoUpdatableFieldsEquals(
            expectedEcheancierMoisStatutHisto,
            getPersistedEcheancierMoisStatutHisto(expectedEcheancierMoisStatutHisto)
        );
    }
}
