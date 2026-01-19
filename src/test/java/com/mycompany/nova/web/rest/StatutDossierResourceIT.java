package com.mycompany.nova.web.rest;

import static com.mycompany.nova.domain.StatutDossierAsserts.*;
import static com.mycompany.nova.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.is;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.nova.IntegrationTest;
import com.mycompany.nova.domain.StatutDossier;
import com.mycompany.nova.domain.enumeration.DossierStatut;
import com.mycompany.nova.domain.enumeration.StatutDossierMotif;
import com.mycompany.nova.repository.EntityManager;
import com.mycompany.nova.repository.StatutDossierRepository;
import com.mycompany.nova.service.dto.StatutDossierDTO;
import com.mycompany.nova.service.mapper.StatutDossierMapper;
import java.time.LocalTime;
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
 * Integration tests for the {@link StatutDossierResource} REST controller.
 */
@IntegrationTest
@AutoConfigureWebTestClient(timeout = IntegrationTest.DEFAULT_ENTITY_TIMEOUT)
@WithMockUser
class StatutDossierResourceIT {

    private static final DateTimeFormatter LOCAL_DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final LocalTime DEFAULT_DATE_DEBUT = LocalTime.NOON;
    private static final LocalTime UPDATED_DATE_DEBUT = LocalTime.MAX.withNano(0);

    private static final LocalTime DEFAULT_DATE_FIN = LocalTime.NOON;
    private static final LocalTime UPDATED_DATE_FIN = LocalTime.MAX.withNano(0);

    private static final DossierStatut DEFAULT_CODE_STATUT = DossierStatut.INI;
    private static final DossierStatut UPDATED_CODE_STATUT = DossierStatut.TRT;

    private static final StatutDossierMotif DEFAULT_MOTIF = StatutDossierMotif.INSOLVABILITE;
    private static final StatutDossierMotif UPDATED_MOTIF = StatutDossierMotif.IMP_ABS;

    private static final String DEFAULT_CD_AGENT = "AAAAAAAAAA";
    private static final String UPDATED_CD_AGENT = "BBBBBBBBBB";

    private static final String DEFAULT_USER_CREATION = "AAAAAAAAAA";
    private static final String UPDATED_USER_CREATION = "BBBBBBBBBB";

    private static final LocalTime DEFAULT_TIME_CREATION = LocalTime.NOON;
    private static final LocalTime UPDATED_TIME_CREATION = LocalTime.MAX.withNano(0);

    private static final String DEFAULT_USER_MAJ = "AAAAAAAAAA";
    private static final String UPDATED_USER_MAJ = "BBBBBBBBBB";

    private static final LocalTime DEFAULT_TIME_MAJ = LocalTime.NOON;
    private static final LocalTime UPDATED_TIME_MAJ = LocalTime.MAX.withNano(0);

    private static final Integer DEFAULT_NUM_MAJ = 1;
    private static final Integer UPDATED_NUM_MAJ = 2;

    private static final String ENTITY_API_URL = "/api/statut-dossiers";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private StatutDossierRepository statutDossierRepository;

    @Autowired
    private StatutDossierMapper statutDossierMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private WebTestClient webTestClient;

    private StatutDossier statutDossier;

    private StatutDossier insertedStatutDossier;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static StatutDossier createEntity() {
        return new StatutDossier()
            .dateDebut(DEFAULT_DATE_DEBUT)
            .dateFin(DEFAULT_DATE_FIN)
            .codeStatut(DEFAULT_CODE_STATUT)
            .motif(DEFAULT_MOTIF)
            .cdAgent(DEFAULT_CD_AGENT)
            .userCreation(DEFAULT_USER_CREATION)
            .timeCreation(DEFAULT_TIME_CREATION)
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
    public static StatutDossier createUpdatedEntity() {
        return new StatutDossier()
            .dateDebut(UPDATED_DATE_DEBUT)
            .dateFin(UPDATED_DATE_FIN)
            .codeStatut(UPDATED_CODE_STATUT)
            .motif(UPDATED_MOTIF)
            .cdAgent(UPDATED_CD_AGENT)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);
    }

    public static void deleteEntities(EntityManager em) {
        try {
            em.deleteAll(StatutDossier.class).block();
        } catch (Exception e) {
            // It can fail, if other entities are still referring this - it will be removed later.
        }
    }

    @BeforeEach
    void initTest() {
        statutDossier = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedStatutDossier != null) {
            statutDossierRepository.delete(insertedStatutDossier).block();
            insertedStatutDossier = null;
        }
        deleteEntities(em);
    }

    @Test
    void createStatutDossier() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the StatutDossier
        StatutDossierDTO statutDossierDTO = statutDossierMapper.toDto(statutDossier);
        var returnedStatutDossierDTO = webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(statutDossierDTO))
            .exchange()
            .expectStatus()
            .isCreated()
            .expectBody(StatutDossierDTO.class)
            .returnResult()
            .getResponseBody();

        // Validate the StatutDossier in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedStatutDossier = statutDossierMapper.toEntity(returnedStatutDossierDTO);
        assertStatutDossierUpdatableFieldsEquals(returnedStatutDossier, getPersistedStatutDossier(returnedStatutDossier));

        insertedStatutDossier = returnedStatutDossier;
    }

    @Test
    void createStatutDossierWithExistingId() throws Exception {
        // Create the StatutDossier with an existing ID
        statutDossier.setId(1L);
        StatutDossierDTO statutDossierDTO = statutDossierMapper.toDto(statutDossier);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(statutDossierDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the StatutDossier in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    void getAllStatutDossiers() {
        // Initialize the database
        insertedStatutDossier = statutDossierRepository.save(statutDossier).block();

        // Get all the statutDossierList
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
            .value(hasItem(statutDossier.getId().intValue()))
            .jsonPath("$.[*].dateDebut")
            .value(hasItem(DEFAULT_DATE_DEBUT.format(LOCAL_DATE_TIME_FORMAT)))
            .jsonPath("$.[*].dateFin")
            .value(hasItem(DEFAULT_DATE_FIN.format(LOCAL_DATE_TIME_FORMAT)))
            .jsonPath("$.[*].codeStatut")
            .value(hasItem(DEFAULT_CODE_STATUT.toString()))
            .jsonPath("$.[*].motif")
            .value(hasItem(DEFAULT_MOTIF.toString()))
            .jsonPath("$.[*].cdAgent")
            .value(hasItem(DEFAULT_CD_AGENT))
            .jsonPath("$.[*].userCreation")
            .value(hasItem(DEFAULT_USER_CREATION))
            .jsonPath("$.[*].timeCreation")
            .value(hasItem(DEFAULT_TIME_CREATION.format(LOCAL_DATE_TIME_FORMAT)))
            .jsonPath("$.[*].userMaj")
            .value(hasItem(DEFAULT_USER_MAJ))
            .jsonPath("$.[*].timeMaj")
            .value(hasItem(DEFAULT_TIME_MAJ.format(LOCAL_DATE_TIME_FORMAT)))
            .jsonPath("$.[*].numMaj")
            .value(hasItem(DEFAULT_NUM_MAJ));
    }

    @Test
    void getStatutDossier() {
        // Initialize the database
        insertedStatutDossier = statutDossierRepository.save(statutDossier).block();

        // Get the statutDossier
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, statutDossier.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isOk()
            .expectHeader()
            .contentType(MediaType.APPLICATION_JSON)
            .expectBody()
            .jsonPath("$.id")
            .value(is(statutDossier.getId().intValue()))
            .jsonPath("$.dateDebut")
            .value(is(DEFAULT_DATE_DEBUT.format(LOCAL_DATE_TIME_FORMAT)))
            .jsonPath("$.dateFin")
            .value(is(DEFAULT_DATE_FIN.format(LOCAL_DATE_TIME_FORMAT)))
            .jsonPath("$.codeStatut")
            .value(is(DEFAULT_CODE_STATUT.toString()))
            .jsonPath("$.motif")
            .value(is(DEFAULT_MOTIF.toString()))
            .jsonPath("$.cdAgent")
            .value(is(DEFAULT_CD_AGENT))
            .jsonPath("$.userCreation")
            .value(is(DEFAULT_USER_CREATION))
            .jsonPath("$.timeCreation")
            .value(is(DEFAULT_TIME_CREATION.format(LOCAL_DATE_TIME_FORMAT)))
            .jsonPath("$.userMaj")
            .value(is(DEFAULT_USER_MAJ))
            .jsonPath("$.timeMaj")
            .value(is(DEFAULT_TIME_MAJ.format(LOCAL_DATE_TIME_FORMAT)))
            .jsonPath("$.numMaj")
            .value(is(DEFAULT_NUM_MAJ));
    }

    @Test
    void getNonExistingStatutDossier() {
        // Get the statutDossier
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, Long.MAX_VALUE)
            .accept(MediaType.APPLICATION_PROBLEM_JSON)
            .exchange()
            .expectStatus()
            .isNotFound();
    }

    @Test
    void putExistingStatutDossier() throws Exception {
        // Initialize the database
        insertedStatutDossier = statutDossierRepository.save(statutDossier).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the statutDossier
        StatutDossier updatedStatutDossier = statutDossierRepository.findById(statutDossier.getId()).block();
        updatedStatutDossier
            .dateDebut(UPDATED_DATE_DEBUT)
            .dateFin(UPDATED_DATE_FIN)
            .codeStatut(UPDATED_CODE_STATUT)
            .motif(UPDATED_MOTIF)
            .cdAgent(UPDATED_CD_AGENT)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);
        StatutDossierDTO statutDossierDTO = statutDossierMapper.toDto(updatedStatutDossier);

        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, statutDossierDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(statutDossierDTO))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the StatutDossier in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedStatutDossierToMatchAllProperties(updatedStatutDossier);
    }

    @Test
    void putNonExistingStatutDossier() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        statutDossier.setId(longCount.incrementAndGet());

        // Create the StatutDossier
        StatutDossierDTO statutDossierDTO = statutDossierMapper.toDto(statutDossier);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, statutDossierDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(statutDossierDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the StatutDossier in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithIdMismatchStatutDossier() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        statutDossier.setId(longCount.incrementAndGet());

        // Create the StatutDossier
        StatutDossierDTO statutDossierDTO = statutDossierMapper.toDto(statutDossier);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(statutDossierDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the StatutDossier in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithMissingIdPathParamStatutDossier() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        statutDossier.setId(longCount.incrementAndGet());

        // Create the StatutDossier
        StatutDossierDTO statutDossierDTO = statutDossierMapper.toDto(statutDossier);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(statutDossierDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the StatutDossier in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void partialUpdateStatutDossierWithPatch() throws Exception {
        // Initialize the database
        insertedStatutDossier = statutDossierRepository.save(statutDossier).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the statutDossier using partial update
        StatutDossier partialUpdatedStatutDossier = new StatutDossier();
        partialUpdatedStatutDossier.setId(statutDossier.getId());

        partialUpdatedStatutDossier.timeCreation(UPDATED_TIME_CREATION).timeMaj(UPDATED_TIME_MAJ);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedStatutDossier.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedStatutDossier))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the StatutDossier in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertStatutDossierUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedStatutDossier, statutDossier),
            getPersistedStatutDossier(statutDossier)
        );
    }

    @Test
    void fullUpdateStatutDossierWithPatch() throws Exception {
        // Initialize the database
        insertedStatutDossier = statutDossierRepository.save(statutDossier).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the statutDossier using partial update
        StatutDossier partialUpdatedStatutDossier = new StatutDossier();
        partialUpdatedStatutDossier.setId(statutDossier.getId());

        partialUpdatedStatutDossier
            .dateDebut(UPDATED_DATE_DEBUT)
            .dateFin(UPDATED_DATE_FIN)
            .codeStatut(UPDATED_CODE_STATUT)
            .motif(UPDATED_MOTIF)
            .cdAgent(UPDATED_CD_AGENT)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedStatutDossier.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedStatutDossier))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the StatutDossier in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertStatutDossierUpdatableFieldsEquals(partialUpdatedStatutDossier, getPersistedStatutDossier(partialUpdatedStatutDossier));
    }

    @Test
    void patchNonExistingStatutDossier() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        statutDossier.setId(longCount.incrementAndGet());

        // Create the StatutDossier
        StatutDossierDTO statutDossierDTO = statutDossierMapper.toDto(statutDossier);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, statutDossierDTO.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(statutDossierDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the StatutDossier in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithIdMismatchStatutDossier() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        statutDossier.setId(longCount.incrementAndGet());

        // Create the StatutDossier
        StatutDossierDTO statutDossierDTO = statutDossierMapper.toDto(statutDossier);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(statutDossierDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the StatutDossier in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithMissingIdPathParamStatutDossier() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        statutDossier.setId(longCount.incrementAndGet());

        // Create the StatutDossier
        StatutDossierDTO statutDossierDTO = statutDossierMapper.toDto(statutDossier);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(statutDossierDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the StatutDossier in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void deleteStatutDossier() {
        // Initialize the database
        insertedStatutDossier = statutDossierRepository.save(statutDossier).block();

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the statutDossier
        webTestClient
            .delete()
            .uri(ENTITY_API_URL_ID, statutDossier.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isNoContent();

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return statutDossierRepository.count().block();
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

    protected StatutDossier getPersistedStatutDossier(StatutDossier statutDossier) {
        return statutDossierRepository.findById(statutDossier.getId()).block();
    }

    protected void assertPersistedStatutDossierToMatchAllProperties(StatutDossier expectedStatutDossier) {
        // Test fails because reactive api returns an empty object instead of null
        // assertStatutDossierAllPropertiesEquals(expectedStatutDossier, getPersistedStatutDossier(expectedStatutDossier));
        assertStatutDossierUpdatableFieldsEquals(expectedStatutDossier, getPersistedStatutDossier(expectedStatutDossier));
    }

    protected void assertPersistedStatutDossierToMatchUpdatableProperties(StatutDossier expectedStatutDossier) {
        // Test fails because reactive api returns an empty object instead of null
        // assertStatutDossierAllUpdatablePropertiesEquals(expectedStatutDossier, getPersistedStatutDossier(expectedStatutDossier));
        assertStatutDossierUpdatableFieldsEquals(expectedStatutDossier, getPersistedStatutDossier(expectedStatutDossier));
    }
}
