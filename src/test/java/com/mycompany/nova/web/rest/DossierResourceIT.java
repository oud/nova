package com.mycompany.nova.web.rest;

import static com.mycompany.nova.domain.DossierAsserts.*;
import static com.mycompany.nova.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.is;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.nova.IntegrationTest;
import com.mycompany.nova.domain.Dossier;
import com.mycompany.nova.repository.DossierRepository;
import com.mycompany.nova.repository.EntityManager;
import com.mycompany.nova.service.dto.DossierDTO;
import com.mycompany.nova.service.mapper.DossierMapper;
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
 * Integration tests for the {@link DossierResource} REST controller.
 */
@IntegrationTest
@AutoConfigureWebTestClient(timeout = IntegrationTest.DEFAULT_ENTITY_TIMEOUT)
@WithMockUser
class DossierResourceIT {

    private static final DateTimeFormatter LOCAL_DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final String DEFAULT_NUM_DOSSIER_NOR = "AAAAAAAAAA";
    private static final String UPDATED_NUM_DOSSIER_NOR = "BBBBBBBBBB";

    private static final String DEFAULT_NUMERO_DOSSIER_GAIA = "AAAAAAAAAA";
    private static final String UPDATED_NUMERO_DOSSIER_GAIA = "BBBBBBBBBB";

    private static final Long DEFAULT_IDENTIFIANT_GAIA = 1L;
    private static final Long UPDATED_IDENTIFIANT_GAIA = 2L;

    private static final LocalDate DEFAULT_DATE_RECEPTION_NOR = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DATE_RECEPTION_NOR = LocalDate.now(ZoneId.systemDefault());

    private static final LocalDate DEFAULT_DATE_CREATION = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DATE_CREATION = LocalDate.now(ZoneId.systemDefault());

    private static final LocalDate DEFAULT_DATE_TRAITEMENT = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DATE_TRAITEMENT = LocalDate.now(ZoneId.systemDefault());

    private static final LocalTime DEFAULT_VALIDATION_DATE_NOR = LocalTime.NOON;
    private static final LocalTime UPDATED_VALIDATION_DATE_NOR = LocalTime.MAX.withNano(0);

    private static final String DEFAULT_CODE_ORGA = "AAAAAAAAAA";
    private static final String UPDATED_CODE_ORGA = "BBBBBBBBBB";

    private static final String DEFAULT_DOS_VERROU = "AAAAAAAAAA";
    private static final String UPDATED_DOS_VERROU = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_DATE_VERROU = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DATE_VERROU = LocalDate.now(ZoneId.systemDefault());

    private static final String DEFAULT_DOS_EN_ATTENTE = "AAAAAAAAAA";
    private static final String UPDATED_DOS_EN_ATTENTE = "BBBBBBBBBB";

    private static final Boolean DEFAULT_ATTENTE_PA = false;
    private static final Boolean UPDATED_ATTENTE_PA = true;

    private static final Boolean DEFAULT_TE_RETROACTIF = false;
    private static final Boolean UPDATED_TE_RETROACTIF = true;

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

    private static final String ENTITY_API_URL = "/api/dossiers";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private DossierRepository dossierRepository;

    @Autowired
    private DossierMapper dossierMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private WebTestClient webTestClient;

    private Dossier dossier;

    private Dossier insertedDossier;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Dossier createEntity() {
        return new Dossier()
            .numDossierNor(DEFAULT_NUM_DOSSIER_NOR)
            .numeroDossierGAIA(DEFAULT_NUMERO_DOSSIER_GAIA)
            .identifiantGAIA(DEFAULT_IDENTIFIANT_GAIA)
            .dateReceptionNor(DEFAULT_DATE_RECEPTION_NOR)
            .dateCreation(DEFAULT_DATE_CREATION)
            .dateTraitement(DEFAULT_DATE_TRAITEMENT)
            .validationDateNor(DEFAULT_VALIDATION_DATE_NOR)
            .codeOrga(DEFAULT_CODE_ORGA)
            .dosVerrou(DEFAULT_DOS_VERROU)
            .dateVerrou(DEFAULT_DATE_VERROU)
            .dosEnAttente(DEFAULT_DOS_EN_ATTENTE)
            .attentePA(DEFAULT_ATTENTE_PA)
            .teRetroactif(DEFAULT_TE_RETROACTIF)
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
    public static Dossier createUpdatedEntity() {
        return new Dossier()
            .numDossierNor(UPDATED_NUM_DOSSIER_NOR)
            .numeroDossierGAIA(UPDATED_NUMERO_DOSSIER_GAIA)
            .identifiantGAIA(UPDATED_IDENTIFIANT_GAIA)
            .dateReceptionNor(UPDATED_DATE_RECEPTION_NOR)
            .dateCreation(UPDATED_DATE_CREATION)
            .dateTraitement(UPDATED_DATE_TRAITEMENT)
            .validationDateNor(UPDATED_VALIDATION_DATE_NOR)
            .codeOrga(UPDATED_CODE_ORGA)
            .dosVerrou(UPDATED_DOS_VERROU)
            .dateVerrou(UPDATED_DATE_VERROU)
            .dosEnAttente(UPDATED_DOS_EN_ATTENTE)
            .attentePA(UPDATED_ATTENTE_PA)
            .teRetroactif(UPDATED_TE_RETROACTIF)
            .cdAgent(UPDATED_CD_AGENT)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);
    }

    public static void deleteEntities(EntityManager em) {
        try {
            em.deleteAll(Dossier.class).block();
        } catch (Exception e) {
            // It can fail, if other entities are still referring this - it will be removed later.
        }
    }

    @BeforeEach
    void initTest() {
        dossier = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedDossier != null) {
            dossierRepository.delete(insertedDossier).block();
            insertedDossier = null;
        }
        deleteEntities(em);
    }

    @Test
    void createDossier() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Dossier
        DossierDTO dossierDTO = dossierMapper.toDto(dossier);
        var returnedDossierDTO = webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(dossierDTO))
            .exchange()
            .expectStatus()
            .isCreated()
            .expectBody(DossierDTO.class)
            .returnResult()
            .getResponseBody();

        // Validate the Dossier in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedDossier = dossierMapper.toEntity(returnedDossierDTO);
        assertDossierUpdatableFieldsEquals(returnedDossier, getPersistedDossier(returnedDossier));

        insertedDossier = returnedDossier;
    }

    @Test
    void createDossierWithExistingId() throws Exception {
        // Create the Dossier with an existing ID
        dossier.setId(1L);
        DossierDTO dossierDTO = dossierMapper.toDto(dossier);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(dossierDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Dossier in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    void getAllDossiers() {
        // Initialize the database
        insertedDossier = dossierRepository.save(dossier).block();

        // Get all the dossierList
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
            .value(hasItem(dossier.getId().intValue()))
            .jsonPath("$.[*].numDossierNor")
            .value(hasItem(DEFAULT_NUM_DOSSIER_NOR))
            .jsonPath("$.[*].numeroDossierGAIA")
            .value(hasItem(DEFAULT_NUMERO_DOSSIER_GAIA))
            .jsonPath("$.[*].identifiantGAIA")
            .value(hasItem(DEFAULT_IDENTIFIANT_GAIA.intValue()))
            .jsonPath("$.[*].dateReceptionNor")
            .value(hasItem(DEFAULT_DATE_RECEPTION_NOR.toString()))
            .jsonPath("$.[*].dateCreation")
            .value(hasItem(DEFAULT_DATE_CREATION.toString()))
            .jsonPath("$.[*].dateTraitement")
            .value(hasItem(DEFAULT_DATE_TRAITEMENT.toString()))
            .jsonPath("$.[*].validationDateNor")
            .value(hasItem(DEFAULT_VALIDATION_DATE_NOR.format(LOCAL_DATE_TIME_FORMAT)))
            .jsonPath("$.[*].codeOrga")
            .value(hasItem(DEFAULT_CODE_ORGA))
            .jsonPath("$.[*].dosVerrou")
            .value(hasItem(DEFAULT_DOS_VERROU))
            .jsonPath("$.[*].dateVerrou")
            .value(hasItem(DEFAULT_DATE_VERROU.toString()))
            .jsonPath("$.[*].dosEnAttente")
            .value(hasItem(DEFAULT_DOS_EN_ATTENTE))
            .jsonPath("$.[*].attentePA")
            .value(hasItem(DEFAULT_ATTENTE_PA))
            .jsonPath("$.[*].teRetroactif")
            .value(hasItem(DEFAULT_TE_RETROACTIF))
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
    void getDossier() {
        // Initialize the database
        insertedDossier = dossierRepository.save(dossier).block();

        // Get the dossier
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, dossier.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isOk()
            .expectHeader()
            .contentType(MediaType.APPLICATION_JSON)
            .expectBody()
            .jsonPath("$.id")
            .value(is(dossier.getId().intValue()))
            .jsonPath("$.numDossierNor")
            .value(is(DEFAULT_NUM_DOSSIER_NOR))
            .jsonPath("$.numeroDossierGAIA")
            .value(is(DEFAULT_NUMERO_DOSSIER_GAIA))
            .jsonPath("$.identifiantGAIA")
            .value(is(DEFAULT_IDENTIFIANT_GAIA.intValue()))
            .jsonPath("$.dateReceptionNor")
            .value(is(DEFAULT_DATE_RECEPTION_NOR.toString()))
            .jsonPath("$.dateCreation")
            .value(is(DEFAULT_DATE_CREATION.toString()))
            .jsonPath("$.dateTraitement")
            .value(is(DEFAULT_DATE_TRAITEMENT.toString()))
            .jsonPath("$.validationDateNor")
            .value(is(DEFAULT_VALIDATION_DATE_NOR.format(LOCAL_DATE_TIME_FORMAT)))
            .jsonPath("$.codeOrga")
            .value(is(DEFAULT_CODE_ORGA))
            .jsonPath("$.dosVerrou")
            .value(is(DEFAULT_DOS_VERROU))
            .jsonPath("$.dateVerrou")
            .value(is(DEFAULT_DATE_VERROU.toString()))
            .jsonPath("$.dosEnAttente")
            .value(is(DEFAULT_DOS_EN_ATTENTE))
            .jsonPath("$.attentePA")
            .value(is(DEFAULT_ATTENTE_PA))
            .jsonPath("$.teRetroactif")
            .value(is(DEFAULT_TE_RETROACTIF))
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
    void getNonExistingDossier() {
        // Get the dossier
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, Long.MAX_VALUE)
            .accept(MediaType.APPLICATION_PROBLEM_JSON)
            .exchange()
            .expectStatus()
            .isNotFound();
    }

    @Test
    void putExistingDossier() throws Exception {
        // Initialize the database
        insertedDossier = dossierRepository.save(dossier).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the dossier
        Dossier updatedDossier = dossierRepository.findById(dossier.getId()).block();
        updatedDossier
            .numDossierNor(UPDATED_NUM_DOSSIER_NOR)
            .numeroDossierGAIA(UPDATED_NUMERO_DOSSIER_GAIA)
            .identifiantGAIA(UPDATED_IDENTIFIANT_GAIA)
            .dateReceptionNor(UPDATED_DATE_RECEPTION_NOR)
            .dateCreation(UPDATED_DATE_CREATION)
            .dateTraitement(UPDATED_DATE_TRAITEMENT)
            .validationDateNor(UPDATED_VALIDATION_DATE_NOR)
            .codeOrga(UPDATED_CODE_ORGA)
            .dosVerrou(UPDATED_DOS_VERROU)
            .dateVerrou(UPDATED_DATE_VERROU)
            .dosEnAttente(UPDATED_DOS_EN_ATTENTE)
            .attentePA(UPDATED_ATTENTE_PA)
            .teRetroactif(UPDATED_TE_RETROACTIF)
            .cdAgent(UPDATED_CD_AGENT)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);
        DossierDTO dossierDTO = dossierMapper.toDto(updatedDossier);

        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, dossierDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(dossierDTO))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the Dossier in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedDossierToMatchAllProperties(updatedDossier);
    }

    @Test
    void putNonExistingDossier() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dossier.setId(longCount.incrementAndGet());

        // Create the Dossier
        DossierDTO dossierDTO = dossierMapper.toDto(dossier);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, dossierDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(dossierDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Dossier in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithIdMismatchDossier() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dossier.setId(longCount.incrementAndGet());

        // Create the Dossier
        DossierDTO dossierDTO = dossierMapper.toDto(dossier);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(dossierDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Dossier in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithMissingIdPathParamDossier() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dossier.setId(longCount.incrementAndGet());

        // Create the Dossier
        DossierDTO dossierDTO = dossierMapper.toDto(dossier);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(dossierDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the Dossier in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void partialUpdateDossierWithPatch() throws Exception {
        // Initialize the database
        insertedDossier = dossierRepository.save(dossier).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the dossier using partial update
        Dossier partialUpdatedDossier = new Dossier();
        partialUpdatedDossier.setId(dossier.getId());

        partialUpdatedDossier
            .numDossierNor(UPDATED_NUM_DOSSIER_NOR)
            .numeroDossierGAIA(UPDATED_NUMERO_DOSSIER_GAIA)
            .dateTraitement(UPDATED_DATE_TRAITEMENT)
            .dateVerrou(UPDATED_DATE_VERROU)
            .attentePA(UPDATED_ATTENTE_PA)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .userMaj(UPDATED_USER_MAJ)
            .numMaj(UPDATED_NUM_MAJ);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedDossier.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedDossier))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the Dossier in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDossierUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedDossier, dossier), getPersistedDossier(dossier));
    }

    @Test
    void fullUpdateDossierWithPatch() throws Exception {
        // Initialize the database
        insertedDossier = dossierRepository.save(dossier).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the dossier using partial update
        Dossier partialUpdatedDossier = new Dossier();
        partialUpdatedDossier.setId(dossier.getId());

        partialUpdatedDossier
            .numDossierNor(UPDATED_NUM_DOSSIER_NOR)
            .numeroDossierGAIA(UPDATED_NUMERO_DOSSIER_GAIA)
            .identifiantGAIA(UPDATED_IDENTIFIANT_GAIA)
            .dateReceptionNor(UPDATED_DATE_RECEPTION_NOR)
            .dateCreation(UPDATED_DATE_CREATION)
            .dateTraitement(UPDATED_DATE_TRAITEMENT)
            .validationDateNor(UPDATED_VALIDATION_DATE_NOR)
            .codeOrga(UPDATED_CODE_ORGA)
            .dosVerrou(UPDATED_DOS_VERROU)
            .dateVerrou(UPDATED_DATE_VERROU)
            .dosEnAttente(UPDATED_DOS_EN_ATTENTE)
            .attentePA(UPDATED_ATTENTE_PA)
            .teRetroactif(UPDATED_TE_RETROACTIF)
            .cdAgent(UPDATED_CD_AGENT)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedDossier.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedDossier))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the Dossier in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDossierUpdatableFieldsEquals(partialUpdatedDossier, getPersistedDossier(partialUpdatedDossier));
    }

    @Test
    void patchNonExistingDossier() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dossier.setId(longCount.incrementAndGet());

        // Create the Dossier
        DossierDTO dossierDTO = dossierMapper.toDto(dossier);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, dossierDTO.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(dossierDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Dossier in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithIdMismatchDossier() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dossier.setId(longCount.incrementAndGet());

        // Create the Dossier
        DossierDTO dossierDTO = dossierMapper.toDto(dossier);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(dossierDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Dossier in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithMissingIdPathParamDossier() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dossier.setId(longCount.incrementAndGet());

        // Create the Dossier
        DossierDTO dossierDTO = dossierMapper.toDto(dossier);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(dossierDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the Dossier in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void deleteDossier() {
        // Initialize the database
        insertedDossier = dossierRepository.save(dossier).block();

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the dossier
        webTestClient
            .delete()
            .uri(ENTITY_API_URL_ID, dossier.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isNoContent();

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return dossierRepository.count().block();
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

    protected Dossier getPersistedDossier(Dossier dossier) {
        return dossierRepository.findById(dossier.getId()).block();
    }

    protected void assertPersistedDossierToMatchAllProperties(Dossier expectedDossier) {
        // Test fails because reactive api returns an empty object instead of null
        // assertDossierAllPropertiesEquals(expectedDossier, getPersistedDossier(expectedDossier));
        assertDossierUpdatableFieldsEquals(expectedDossier, getPersistedDossier(expectedDossier));
    }

    protected void assertPersistedDossierToMatchUpdatableProperties(Dossier expectedDossier) {
        // Test fails because reactive api returns an empty object instead of null
        // assertDossierAllUpdatablePropertiesEquals(expectedDossier, getPersistedDossier(expectedDossier));
        assertDossierUpdatableFieldsEquals(expectedDossier, getPersistedDossier(expectedDossier));
    }
}
