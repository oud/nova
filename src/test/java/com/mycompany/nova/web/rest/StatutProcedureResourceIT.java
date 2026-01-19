package com.mycompany.nova.web.rest;

import static com.mycompany.nova.domain.StatutProcedureAsserts.*;
import static com.mycompany.nova.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.is;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.nova.IntegrationTest;
import com.mycompany.nova.domain.StatutProcedure;
import com.mycompany.nova.domain.enumeration.ProcedureMotif;
import com.mycompany.nova.domain.enumeration.ProcedureStatut;
import com.mycompany.nova.repository.EntityManager;
import com.mycompany.nova.repository.StatutProcedureRepository;
import com.mycompany.nova.service.dto.StatutProcedureDTO;
import com.mycompany.nova.service.mapper.StatutProcedureMapper;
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
 * Integration tests for the {@link StatutProcedureResource} REST controller.
 */
@IntegrationTest
@AutoConfigureWebTestClient(timeout = IntegrationTest.DEFAULT_ENTITY_TIMEOUT)
@WithMockUser
class StatutProcedureResourceIT {

    private static final DateTimeFormatter LOCAL_DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final ProcedureStatut DEFAULT_STATUT = ProcedureStatut.A_INITIALISER;
    private static final ProcedureStatut UPDATED_STATUT = ProcedureStatut.INITIALISE;

    private static final ProcedureMotif DEFAULT_MOTIF = ProcedureMotif.DETTE_SOLDEE;
    private static final ProcedureMotif UPDATED_MOTIF = ProcedureMotif.PAS_REC_FORCE;

    private static final LocalDate DEFAULT_DATE_DEBUT = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DATE_DEBUT = LocalDate.now(ZoneId.systemDefault());

    private static final LocalDate DEFAULT_DATE_FIN = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DATE_FIN = LocalDate.now(ZoneId.systemDefault());

    private static final String DEFAULT_COMMENTAIRE = "AAAAAAAAAA";
    private static final String UPDATED_COMMENTAIRE = "BBBBBBBBBB";

    private static final String DEFAULT_MOTIF_DETAIL_CLO_PRO = "AAAAAAAAAA";
    private static final String UPDATED_MOTIF_DETAIL_CLO_PRO = "BBBBBBBBBB";

    private static final Boolean DEFAULT_FLAG_IF_EN_COURS = false;
    private static final Boolean UPDATED_FLAG_IF_EN_COURS = true;

    private static final Boolean DEFAULT_FLAG_ENVOI_COURRIER = false;
    private static final Boolean UPDATED_FLAG_ENVOI_COURRIER = true;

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

    private static final String ENTITY_API_URL = "/api/statut-procedures";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private StatutProcedureRepository statutProcedureRepository;

    @Autowired
    private StatutProcedureMapper statutProcedureMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private WebTestClient webTestClient;

    private StatutProcedure statutProcedure;

    private StatutProcedure insertedStatutProcedure;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static StatutProcedure createEntity() {
        return new StatutProcedure()
            .statut(DEFAULT_STATUT)
            .motif(DEFAULT_MOTIF)
            .dateDebut(DEFAULT_DATE_DEBUT)
            .dateFin(DEFAULT_DATE_FIN)
            .commentaire(DEFAULT_COMMENTAIRE)
            .motifDetailCloPro(DEFAULT_MOTIF_DETAIL_CLO_PRO)
            .flagIfEnCours(DEFAULT_FLAG_IF_EN_COURS)
            .flagEnvoiCourrier(DEFAULT_FLAG_ENVOI_COURRIER)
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
    public static StatutProcedure createUpdatedEntity() {
        return new StatutProcedure()
            .statut(UPDATED_STATUT)
            .motif(UPDATED_MOTIF)
            .dateDebut(UPDATED_DATE_DEBUT)
            .dateFin(UPDATED_DATE_FIN)
            .commentaire(UPDATED_COMMENTAIRE)
            .motifDetailCloPro(UPDATED_MOTIF_DETAIL_CLO_PRO)
            .flagIfEnCours(UPDATED_FLAG_IF_EN_COURS)
            .flagEnvoiCourrier(UPDATED_FLAG_ENVOI_COURRIER)
            .cdAgent(UPDATED_CD_AGENT)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);
    }

    public static void deleteEntities(EntityManager em) {
        try {
            em.deleteAll(StatutProcedure.class).block();
        } catch (Exception e) {
            // It can fail, if other entities are still referring this - it will be removed later.
        }
    }

    @BeforeEach
    void initTest() {
        statutProcedure = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedStatutProcedure != null) {
            statutProcedureRepository.delete(insertedStatutProcedure).block();
            insertedStatutProcedure = null;
        }
        deleteEntities(em);
    }

    @Test
    void createStatutProcedure() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the StatutProcedure
        StatutProcedureDTO statutProcedureDTO = statutProcedureMapper.toDto(statutProcedure);
        var returnedStatutProcedureDTO = webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(statutProcedureDTO))
            .exchange()
            .expectStatus()
            .isCreated()
            .expectBody(StatutProcedureDTO.class)
            .returnResult()
            .getResponseBody();

        // Validate the StatutProcedure in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedStatutProcedure = statutProcedureMapper.toEntity(returnedStatutProcedureDTO);
        assertStatutProcedureUpdatableFieldsEquals(returnedStatutProcedure, getPersistedStatutProcedure(returnedStatutProcedure));

        insertedStatutProcedure = returnedStatutProcedure;
    }

    @Test
    void createStatutProcedureWithExistingId() throws Exception {
        // Create the StatutProcedure with an existing ID
        statutProcedure.setId(1L);
        StatutProcedureDTO statutProcedureDTO = statutProcedureMapper.toDto(statutProcedure);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(statutProcedureDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the StatutProcedure in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    void getAllStatutProcedures() {
        // Initialize the database
        insertedStatutProcedure = statutProcedureRepository.save(statutProcedure).block();

        // Get all the statutProcedureList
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
            .value(hasItem(statutProcedure.getId().intValue()))
            .jsonPath("$.[*].statut")
            .value(hasItem(DEFAULT_STATUT.toString()))
            .jsonPath("$.[*].motif")
            .value(hasItem(DEFAULT_MOTIF.toString()))
            .jsonPath("$.[*].dateDebut")
            .value(hasItem(DEFAULT_DATE_DEBUT.toString()))
            .jsonPath("$.[*].dateFin")
            .value(hasItem(DEFAULT_DATE_FIN.toString()))
            .jsonPath("$.[*].commentaire")
            .value(hasItem(DEFAULT_COMMENTAIRE))
            .jsonPath("$.[*].motifDetailCloPro")
            .value(hasItem(DEFAULT_MOTIF_DETAIL_CLO_PRO))
            .jsonPath("$.[*].flagIfEnCours")
            .value(hasItem(DEFAULT_FLAG_IF_EN_COURS))
            .jsonPath("$.[*].flagEnvoiCourrier")
            .value(hasItem(DEFAULT_FLAG_ENVOI_COURRIER))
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
    void getStatutProcedure() {
        // Initialize the database
        insertedStatutProcedure = statutProcedureRepository.save(statutProcedure).block();

        // Get the statutProcedure
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, statutProcedure.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isOk()
            .expectHeader()
            .contentType(MediaType.APPLICATION_JSON)
            .expectBody()
            .jsonPath("$.id")
            .value(is(statutProcedure.getId().intValue()))
            .jsonPath("$.statut")
            .value(is(DEFAULT_STATUT.toString()))
            .jsonPath("$.motif")
            .value(is(DEFAULT_MOTIF.toString()))
            .jsonPath("$.dateDebut")
            .value(is(DEFAULT_DATE_DEBUT.toString()))
            .jsonPath("$.dateFin")
            .value(is(DEFAULT_DATE_FIN.toString()))
            .jsonPath("$.commentaire")
            .value(is(DEFAULT_COMMENTAIRE))
            .jsonPath("$.motifDetailCloPro")
            .value(is(DEFAULT_MOTIF_DETAIL_CLO_PRO))
            .jsonPath("$.flagIfEnCours")
            .value(is(DEFAULT_FLAG_IF_EN_COURS))
            .jsonPath("$.flagEnvoiCourrier")
            .value(is(DEFAULT_FLAG_ENVOI_COURRIER))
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
    void getNonExistingStatutProcedure() {
        // Get the statutProcedure
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, Long.MAX_VALUE)
            .accept(MediaType.APPLICATION_PROBLEM_JSON)
            .exchange()
            .expectStatus()
            .isNotFound();
    }

    @Test
    void putExistingStatutProcedure() throws Exception {
        // Initialize the database
        insertedStatutProcedure = statutProcedureRepository.save(statutProcedure).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the statutProcedure
        StatutProcedure updatedStatutProcedure = statutProcedureRepository.findById(statutProcedure.getId()).block();
        updatedStatutProcedure
            .statut(UPDATED_STATUT)
            .motif(UPDATED_MOTIF)
            .dateDebut(UPDATED_DATE_DEBUT)
            .dateFin(UPDATED_DATE_FIN)
            .commentaire(UPDATED_COMMENTAIRE)
            .motifDetailCloPro(UPDATED_MOTIF_DETAIL_CLO_PRO)
            .flagIfEnCours(UPDATED_FLAG_IF_EN_COURS)
            .flagEnvoiCourrier(UPDATED_FLAG_ENVOI_COURRIER)
            .cdAgent(UPDATED_CD_AGENT)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);
        StatutProcedureDTO statutProcedureDTO = statutProcedureMapper.toDto(updatedStatutProcedure);

        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, statutProcedureDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(statutProcedureDTO))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the StatutProcedure in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedStatutProcedureToMatchAllProperties(updatedStatutProcedure);
    }

    @Test
    void putNonExistingStatutProcedure() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        statutProcedure.setId(longCount.incrementAndGet());

        // Create the StatutProcedure
        StatutProcedureDTO statutProcedureDTO = statutProcedureMapper.toDto(statutProcedure);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, statutProcedureDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(statutProcedureDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the StatutProcedure in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithIdMismatchStatutProcedure() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        statutProcedure.setId(longCount.incrementAndGet());

        // Create the StatutProcedure
        StatutProcedureDTO statutProcedureDTO = statutProcedureMapper.toDto(statutProcedure);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(statutProcedureDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the StatutProcedure in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithMissingIdPathParamStatutProcedure() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        statutProcedure.setId(longCount.incrementAndGet());

        // Create the StatutProcedure
        StatutProcedureDTO statutProcedureDTO = statutProcedureMapper.toDto(statutProcedure);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(statutProcedureDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the StatutProcedure in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void partialUpdateStatutProcedureWithPatch() throws Exception {
        // Initialize the database
        insertedStatutProcedure = statutProcedureRepository.save(statutProcedure).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the statutProcedure using partial update
        StatutProcedure partialUpdatedStatutProcedure = new StatutProcedure();
        partialUpdatedStatutProcedure.setId(statutProcedure.getId());

        partialUpdatedStatutProcedure
            .statut(UPDATED_STATUT)
            .motif(UPDATED_MOTIF)
            .dateDebut(UPDATED_DATE_DEBUT)
            .dateFin(UPDATED_DATE_FIN)
            .commentaire(UPDATED_COMMENTAIRE)
            .motifDetailCloPro(UPDATED_MOTIF_DETAIL_CLO_PRO)
            .flagIfEnCours(UPDATED_FLAG_IF_EN_COURS)
            .cdAgent(UPDATED_CD_AGENT)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .timeMaj(UPDATED_TIME_MAJ);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedStatutProcedure.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedStatutProcedure))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the StatutProcedure in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertStatutProcedureUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedStatutProcedure, statutProcedure),
            getPersistedStatutProcedure(statutProcedure)
        );
    }

    @Test
    void fullUpdateStatutProcedureWithPatch() throws Exception {
        // Initialize the database
        insertedStatutProcedure = statutProcedureRepository.save(statutProcedure).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the statutProcedure using partial update
        StatutProcedure partialUpdatedStatutProcedure = new StatutProcedure();
        partialUpdatedStatutProcedure.setId(statutProcedure.getId());

        partialUpdatedStatutProcedure
            .statut(UPDATED_STATUT)
            .motif(UPDATED_MOTIF)
            .dateDebut(UPDATED_DATE_DEBUT)
            .dateFin(UPDATED_DATE_FIN)
            .commentaire(UPDATED_COMMENTAIRE)
            .motifDetailCloPro(UPDATED_MOTIF_DETAIL_CLO_PRO)
            .flagIfEnCours(UPDATED_FLAG_IF_EN_COURS)
            .flagEnvoiCourrier(UPDATED_FLAG_ENVOI_COURRIER)
            .cdAgent(UPDATED_CD_AGENT)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedStatutProcedure.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedStatutProcedure))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the StatutProcedure in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertStatutProcedureUpdatableFieldsEquals(
            partialUpdatedStatutProcedure,
            getPersistedStatutProcedure(partialUpdatedStatutProcedure)
        );
    }

    @Test
    void patchNonExistingStatutProcedure() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        statutProcedure.setId(longCount.incrementAndGet());

        // Create the StatutProcedure
        StatutProcedureDTO statutProcedureDTO = statutProcedureMapper.toDto(statutProcedure);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, statutProcedureDTO.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(statutProcedureDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the StatutProcedure in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithIdMismatchStatutProcedure() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        statutProcedure.setId(longCount.incrementAndGet());

        // Create the StatutProcedure
        StatutProcedureDTO statutProcedureDTO = statutProcedureMapper.toDto(statutProcedure);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(statutProcedureDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the StatutProcedure in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithMissingIdPathParamStatutProcedure() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        statutProcedure.setId(longCount.incrementAndGet());

        // Create the StatutProcedure
        StatutProcedureDTO statutProcedureDTO = statutProcedureMapper.toDto(statutProcedure);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(statutProcedureDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the StatutProcedure in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void deleteStatutProcedure() {
        // Initialize the database
        insertedStatutProcedure = statutProcedureRepository.save(statutProcedure).block();

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the statutProcedure
        webTestClient
            .delete()
            .uri(ENTITY_API_URL_ID, statutProcedure.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isNoContent();

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return statutProcedureRepository.count().block();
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

    protected StatutProcedure getPersistedStatutProcedure(StatutProcedure statutProcedure) {
        return statutProcedureRepository.findById(statutProcedure.getId()).block();
    }

    protected void assertPersistedStatutProcedureToMatchAllProperties(StatutProcedure expectedStatutProcedure) {
        // Test fails because reactive api returns an empty object instead of null
        // assertStatutProcedureAllPropertiesEquals(expectedStatutProcedure, getPersistedStatutProcedure(expectedStatutProcedure));
        assertStatutProcedureUpdatableFieldsEquals(expectedStatutProcedure, getPersistedStatutProcedure(expectedStatutProcedure));
    }

    protected void assertPersistedStatutProcedureToMatchUpdatableProperties(StatutProcedure expectedStatutProcedure) {
        // Test fails because reactive api returns an empty object instead of null
        // assertStatutProcedureAllUpdatablePropertiesEquals(expectedStatutProcedure, getPersistedStatutProcedure(expectedStatutProcedure));
        assertStatutProcedureUpdatableFieldsEquals(expectedStatutProcedure, getPersistedStatutProcedure(expectedStatutProcedure));
    }
}
