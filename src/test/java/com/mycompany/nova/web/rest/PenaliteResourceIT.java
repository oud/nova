package com.mycompany.nova.web.rest;

import static com.mycompany.nova.domain.PenaliteAsserts.*;
import static com.mycompany.nova.web.rest.TestUtil.createUpdateProxyForBean;
import static com.mycompany.nova.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.is;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.nova.IntegrationTest;
import com.mycompany.nova.domain.Penalite;
import com.mycompany.nova.domain.enumeration.CodeMotifAnnulationPenalite;
import com.mycompany.nova.domain.enumeration.CodeMotifRemisePenalite;
import com.mycompany.nova.repository.EntityManager;
import com.mycompany.nova.repository.PenaliteRepository;
import com.mycompany.nova.service.dto.PenaliteDTO;
import com.mycompany.nova.service.mapper.PenaliteMapper;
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
 * Integration tests for the {@link PenaliteResource} REST controller.
 */
@IntegrationTest
@AutoConfigureWebTestClient(timeout = IntegrationTest.DEFAULT_ENTITY_TIMEOUT)
@WithMockUser
class PenaliteResourceIT {

    private static final DateTimeFormatter LOCAL_DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final BigDecimal DEFAULT_MT_IMPLANTE = new BigDecimal(1);
    private static final BigDecimal UPDATED_MT_IMPLANTE = new BigDecimal(2);

    private static final BigDecimal DEFAULT_MT_REMISE = new BigDecimal(1);
    private static final BigDecimal UPDATED_MT_REMISE = new BigDecimal(2);

    private static final BigDecimal DEFAULT_SOLDE = new BigDecimal(1);
    private static final BigDecimal UPDATED_SOLDE = new BigDecimal(2);

    private static final LocalDate DEFAULT_DT_PENALITE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DT_PENALITE = LocalDate.now(ZoneId.systemDefault());

    private static final LocalDate DEFAULT_DT_LIMITE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DT_LIMITE = LocalDate.now(ZoneId.systemDefault());

    private static final LocalDate DEFAULT_DT_RECOURS = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DT_RECOURS = LocalDate.now(ZoneId.systemDefault());

    private static final CodeMotifRemisePenalite DEFAULT_MOTIF_REMISE = CodeMotifRemisePenalite.BONNE_FOI_DEB;
    private static final CodeMotifRemisePenalite UPDATED_MOTIF_REMISE = CodeMotifRemisePenalite.RESS_INSUFF;

    private static final String DEFAULT_COMMENTAIRE_REMISE = "AAAAAAAAAA";
    private static final String UPDATED_COMMENTAIRE_REMISE = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_DT_DECISION_REMISE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DT_DECISION_REMISE = LocalDate.now(ZoneId.systemDefault());

    private static final Boolean DEFAULT_ACCORD_REMISE = false;
    private static final Boolean UPDATED_ACCORD_REMISE = true;

    private static final LocalDate DEFAULT_DT_ANNULATION = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DT_ANNULATION = LocalDate.now(ZoneId.systemDefault());

    private static final CodeMotifAnnulationPenalite DEFAULT_MOTIF_ANNULATION = CodeMotifAnnulationPenalite.ABDN_CREANCE;
    private static final CodeMotifAnnulationPenalite UPDATED_MOTIF_ANNULATION = CodeMotifAnnulationPenalite.ERREUR_CAF;

    private static final String DEFAULT_COMMENTAIRE_ANNULATION = "AAAAAAAAAA";
    private static final String UPDATED_COMMENTAIRE_ANNULATION = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_DT_ANNULATION_REMISE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DT_ANNULATION_REMISE = LocalDate.now(ZoneId.systemDefault());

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

    private static final String ENTITY_API_URL = "/api/penalites";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private PenaliteRepository penaliteRepository;

    @Autowired
    private PenaliteMapper penaliteMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private WebTestClient webTestClient;

    private Penalite penalite;

    private Penalite insertedPenalite;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Penalite createEntity() {
        return new Penalite()
            .mtImplante(DEFAULT_MT_IMPLANTE)
            .mtRemise(DEFAULT_MT_REMISE)
            .solde(DEFAULT_SOLDE)
            .dtPenalite(DEFAULT_DT_PENALITE)
            .dtLimite(DEFAULT_DT_LIMITE)
            .dtRecours(DEFAULT_DT_RECOURS)
            .motifRemise(DEFAULT_MOTIF_REMISE)
            .commentaireRemise(DEFAULT_COMMENTAIRE_REMISE)
            .dtDecisionRemise(DEFAULT_DT_DECISION_REMISE)
            .accordRemise(DEFAULT_ACCORD_REMISE)
            .dtAnnulation(DEFAULT_DT_ANNULATION)
            .motifAnnulation(DEFAULT_MOTIF_ANNULATION)
            .commentaireAnnulation(DEFAULT_COMMENTAIRE_ANNULATION)
            .dtAnnulationRemise(DEFAULT_DT_ANNULATION_REMISE)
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
    public static Penalite createUpdatedEntity() {
        return new Penalite()
            .mtImplante(UPDATED_MT_IMPLANTE)
            .mtRemise(UPDATED_MT_REMISE)
            .solde(UPDATED_SOLDE)
            .dtPenalite(UPDATED_DT_PENALITE)
            .dtLimite(UPDATED_DT_LIMITE)
            .dtRecours(UPDATED_DT_RECOURS)
            .motifRemise(UPDATED_MOTIF_REMISE)
            .commentaireRemise(UPDATED_COMMENTAIRE_REMISE)
            .dtDecisionRemise(UPDATED_DT_DECISION_REMISE)
            .accordRemise(UPDATED_ACCORD_REMISE)
            .dtAnnulation(UPDATED_DT_ANNULATION)
            .motifAnnulation(UPDATED_MOTIF_ANNULATION)
            .commentaireAnnulation(UPDATED_COMMENTAIRE_ANNULATION)
            .dtAnnulationRemise(UPDATED_DT_ANNULATION_REMISE)
            .cdAgent(UPDATED_CD_AGENT)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);
    }

    public static void deleteEntities(EntityManager em) {
        try {
            em.deleteAll(Penalite.class).block();
        } catch (Exception e) {
            // It can fail, if other entities are still referring this - it will be removed later.
        }
    }

    @BeforeEach
    void initTest() {
        penalite = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedPenalite != null) {
            penaliteRepository.delete(insertedPenalite).block();
            insertedPenalite = null;
        }
        deleteEntities(em);
    }

    @Test
    void createPenalite() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Penalite
        PenaliteDTO penaliteDTO = penaliteMapper.toDto(penalite);
        var returnedPenaliteDTO = webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(penaliteDTO))
            .exchange()
            .expectStatus()
            .isCreated()
            .expectBody(PenaliteDTO.class)
            .returnResult()
            .getResponseBody();

        // Validate the Penalite in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedPenalite = penaliteMapper.toEntity(returnedPenaliteDTO);
        assertPenaliteUpdatableFieldsEquals(returnedPenalite, getPersistedPenalite(returnedPenalite));

        insertedPenalite = returnedPenalite;
    }

    @Test
    void createPenaliteWithExistingId() throws Exception {
        // Create the Penalite with an existing ID
        penalite.setId(1L);
        PenaliteDTO penaliteDTO = penaliteMapper.toDto(penalite);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(penaliteDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Penalite in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    void getAllPenalites() {
        // Initialize the database
        insertedPenalite = penaliteRepository.save(penalite).block();

        // Get all the penaliteList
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
            .value(hasItem(penalite.getId().intValue()))
            .jsonPath("$.[*].mtImplante")
            .value(hasItem(sameNumber(DEFAULT_MT_IMPLANTE)))
            .jsonPath("$.[*].mtRemise")
            .value(hasItem(sameNumber(DEFAULT_MT_REMISE)))
            .jsonPath("$.[*].solde")
            .value(hasItem(sameNumber(DEFAULT_SOLDE)))
            .jsonPath("$.[*].dtPenalite")
            .value(hasItem(DEFAULT_DT_PENALITE.toString()))
            .jsonPath("$.[*].dtLimite")
            .value(hasItem(DEFAULT_DT_LIMITE.toString()))
            .jsonPath("$.[*].dtRecours")
            .value(hasItem(DEFAULT_DT_RECOURS.toString()))
            .jsonPath("$.[*].motifRemise")
            .value(hasItem(DEFAULT_MOTIF_REMISE.toString()))
            .jsonPath("$.[*].commentaireRemise")
            .value(hasItem(DEFAULT_COMMENTAIRE_REMISE))
            .jsonPath("$.[*].dtDecisionRemise")
            .value(hasItem(DEFAULT_DT_DECISION_REMISE.toString()))
            .jsonPath("$.[*].accordRemise")
            .value(hasItem(DEFAULT_ACCORD_REMISE))
            .jsonPath("$.[*].dtAnnulation")
            .value(hasItem(DEFAULT_DT_ANNULATION.toString()))
            .jsonPath("$.[*].motifAnnulation")
            .value(hasItem(DEFAULT_MOTIF_ANNULATION.toString()))
            .jsonPath("$.[*].commentaireAnnulation")
            .value(hasItem(DEFAULT_COMMENTAIRE_ANNULATION))
            .jsonPath("$.[*].dtAnnulationRemise")
            .value(hasItem(DEFAULT_DT_ANNULATION_REMISE.toString()))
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
    void getPenalite() {
        // Initialize the database
        insertedPenalite = penaliteRepository.save(penalite).block();

        // Get the penalite
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, penalite.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isOk()
            .expectHeader()
            .contentType(MediaType.APPLICATION_JSON)
            .expectBody()
            .jsonPath("$.id")
            .value(is(penalite.getId().intValue()))
            .jsonPath("$.mtImplante")
            .value(is(sameNumber(DEFAULT_MT_IMPLANTE)))
            .jsonPath("$.mtRemise")
            .value(is(sameNumber(DEFAULT_MT_REMISE)))
            .jsonPath("$.solde")
            .value(is(sameNumber(DEFAULT_SOLDE)))
            .jsonPath("$.dtPenalite")
            .value(is(DEFAULT_DT_PENALITE.toString()))
            .jsonPath("$.dtLimite")
            .value(is(DEFAULT_DT_LIMITE.toString()))
            .jsonPath("$.dtRecours")
            .value(is(DEFAULT_DT_RECOURS.toString()))
            .jsonPath("$.motifRemise")
            .value(is(DEFAULT_MOTIF_REMISE.toString()))
            .jsonPath("$.commentaireRemise")
            .value(is(DEFAULT_COMMENTAIRE_REMISE))
            .jsonPath("$.dtDecisionRemise")
            .value(is(DEFAULT_DT_DECISION_REMISE.toString()))
            .jsonPath("$.accordRemise")
            .value(is(DEFAULT_ACCORD_REMISE))
            .jsonPath("$.dtAnnulation")
            .value(is(DEFAULT_DT_ANNULATION.toString()))
            .jsonPath("$.motifAnnulation")
            .value(is(DEFAULT_MOTIF_ANNULATION.toString()))
            .jsonPath("$.commentaireAnnulation")
            .value(is(DEFAULT_COMMENTAIRE_ANNULATION))
            .jsonPath("$.dtAnnulationRemise")
            .value(is(DEFAULT_DT_ANNULATION_REMISE.toString()))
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
    void getNonExistingPenalite() {
        // Get the penalite
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, Long.MAX_VALUE)
            .accept(MediaType.APPLICATION_PROBLEM_JSON)
            .exchange()
            .expectStatus()
            .isNotFound();
    }

    @Test
    void putExistingPenalite() throws Exception {
        // Initialize the database
        insertedPenalite = penaliteRepository.save(penalite).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the penalite
        Penalite updatedPenalite = penaliteRepository.findById(penalite.getId()).block();
        updatedPenalite
            .mtImplante(UPDATED_MT_IMPLANTE)
            .mtRemise(UPDATED_MT_REMISE)
            .solde(UPDATED_SOLDE)
            .dtPenalite(UPDATED_DT_PENALITE)
            .dtLimite(UPDATED_DT_LIMITE)
            .dtRecours(UPDATED_DT_RECOURS)
            .motifRemise(UPDATED_MOTIF_REMISE)
            .commentaireRemise(UPDATED_COMMENTAIRE_REMISE)
            .dtDecisionRemise(UPDATED_DT_DECISION_REMISE)
            .accordRemise(UPDATED_ACCORD_REMISE)
            .dtAnnulation(UPDATED_DT_ANNULATION)
            .motifAnnulation(UPDATED_MOTIF_ANNULATION)
            .commentaireAnnulation(UPDATED_COMMENTAIRE_ANNULATION)
            .dtAnnulationRemise(UPDATED_DT_ANNULATION_REMISE)
            .cdAgent(UPDATED_CD_AGENT)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);
        PenaliteDTO penaliteDTO = penaliteMapper.toDto(updatedPenalite);

        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, penaliteDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(penaliteDTO))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the Penalite in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedPenaliteToMatchAllProperties(updatedPenalite);
    }

    @Test
    void putNonExistingPenalite() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        penalite.setId(longCount.incrementAndGet());

        // Create the Penalite
        PenaliteDTO penaliteDTO = penaliteMapper.toDto(penalite);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, penaliteDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(penaliteDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Penalite in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithIdMismatchPenalite() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        penalite.setId(longCount.incrementAndGet());

        // Create the Penalite
        PenaliteDTO penaliteDTO = penaliteMapper.toDto(penalite);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(penaliteDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Penalite in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithMissingIdPathParamPenalite() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        penalite.setId(longCount.incrementAndGet());

        // Create the Penalite
        PenaliteDTO penaliteDTO = penaliteMapper.toDto(penalite);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(penaliteDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the Penalite in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void partialUpdatePenaliteWithPatch() throws Exception {
        // Initialize the database
        insertedPenalite = penaliteRepository.save(penalite).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the penalite using partial update
        Penalite partialUpdatedPenalite = new Penalite();
        partialUpdatedPenalite.setId(penalite.getId());

        partialUpdatedPenalite
            .mtImplante(UPDATED_MT_IMPLANTE)
            .dtLimite(UPDATED_DT_LIMITE)
            .dtRecours(UPDATED_DT_RECOURS)
            .motifRemise(UPDATED_MOTIF_REMISE)
            .accordRemise(UPDATED_ACCORD_REMISE)
            .dtAnnulation(UPDATED_DT_ANNULATION)
            .commentaireAnnulation(UPDATED_COMMENTAIRE_ANNULATION)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .userMaj(UPDATED_USER_MAJ);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedPenalite.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedPenalite))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the Penalite in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPenaliteUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedPenalite, penalite), getPersistedPenalite(penalite));
    }

    @Test
    void fullUpdatePenaliteWithPatch() throws Exception {
        // Initialize the database
        insertedPenalite = penaliteRepository.save(penalite).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the penalite using partial update
        Penalite partialUpdatedPenalite = new Penalite();
        partialUpdatedPenalite.setId(penalite.getId());

        partialUpdatedPenalite
            .mtImplante(UPDATED_MT_IMPLANTE)
            .mtRemise(UPDATED_MT_REMISE)
            .solde(UPDATED_SOLDE)
            .dtPenalite(UPDATED_DT_PENALITE)
            .dtLimite(UPDATED_DT_LIMITE)
            .dtRecours(UPDATED_DT_RECOURS)
            .motifRemise(UPDATED_MOTIF_REMISE)
            .commentaireRemise(UPDATED_COMMENTAIRE_REMISE)
            .dtDecisionRemise(UPDATED_DT_DECISION_REMISE)
            .accordRemise(UPDATED_ACCORD_REMISE)
            .dtAnnulation(UPDATED_DT_ANNULATION)
            .motifAnnulation(UPDATED_MOTIF_ANNULATION)
            .commentaireAnnulation(UPDATED_COMMENTAIRE_ANNULATION)
            .dtAnnulationRemise(UPDATED_DT_ANNULATION_REMISE)
            .cdAgent(UPDATED_CD_AGENT)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedPenalite.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedPenalite))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the Penalite in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPenaliteUpdatableFieldsEquals(partialUpdatedPenalite, getPersistedPenalite(partialUpdatedPenalite));
    }

    @Test
    void patchNonExistingPenalite() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        penalite.setId(longCount.incrementAndGet());

        // Create the Penalite
        PenaliteDTO penaliteDTO = penaliteMapper.toDto(penalite);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, penaliteDTO.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(penaliteDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Penalite in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithIdMismatchPenalite() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        penalite.setId(longCount.incrementAndGet());

        // Create the Penalite
        PenaliteDTO penaliteDTO = penaliteMapper.toDto(penalite);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(penaliteDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Penalite in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithMissingIdPathParamPenalite() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        penalite.setId(longCount.incrementAndGet());

        // Create the Penalite
        PenaliteDTO penaliteDTO = penaliteMapper.toDto(penalite);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(penaliteDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the Penalite in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void deletePenalite() {
        // Initialize the database
        insertedPenalite = penaliteRepository.save(penalite).block();

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the penalite
        webTestClient
            .delete()
            .uri(ENTITY_API_URL_ID, penalite.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isNoContent();

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return penaliteRepository.count().block();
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

    protected Penalite getPersistedPenalite(Penalite penalite) {
        return penaliteRepository.findById(penalite.getId()).block();
    }

    protected void assertPersistedPenaliteToMatchAllProperties(Penalite expectedPenalite) {
        // Test fails because reactive api returns an empty object instead of null
        // assertPenaliteAllPropertiesEquals(expectedPenalite, getPersistedPenalite(expectedPenalite));
        assertPenaliteUpdatableFieldsEquals(expectedPenalite, getPersistedPenalite(expectedPenalite));
    }

    protected void assertPersistedPenaliteToMatchUpdatableProperties(Penalite expectedPenalite) {
        // Test fails because reactive api returns an empty object instead of null
        // assertPenaliteAllUpdatablePropertiesEquals(expectedPenalite, getPersistedPenalite(expectedPenalite));
        assertPenaliteUpdatableFieldsEquals(expectedPenalite, getPersistedPenalite(expectedPenalite));
    }
}
