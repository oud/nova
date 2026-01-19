package com.mycompany.nova.web.rest;

import static com.mycompany.nova.domain.MoisSolvabiliteAsserts.*;
import static com.mycompany.nova.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.is;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.nova.IntegrationTest;
import com.mycompany.nova.domain.MoisSolvabilite;
import com.mycompany.nova.domain.enumeration.CodeEtatSolvabilite;
import com.mycompany.nova.repository.EntityManager;
import com.mycompany.nova.repository.MoisSolvabiliteRepository;
import com.mycompany.nova.service.dto.MoisSolvabiliteDTO;
import com.mycompany.nova.service.mapper.MoisSolvabiliteMapper;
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
 * Integration tests for the {@link MoisSolvabiliteResource} REST controller.
 */
@IntegrationTest
@AutoConfigureWebTestClient(timeout = IntegrationTest.DEFAULT_ENTITY_TIMEOUT)
@WithMockUser
class MoisSolvabiliteResourceIT {

    private static final DateTimeFormatter LOCAL_DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final LocalDate DEFAULT_MOIS = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_MOIS = LocalDate.now(ZoneId.systemDefault());

    private static final CodeEtatSolvabilite DEFAULT_CODE_ETAT = CodeEtatSolvabilite.NC;
    private static final CodeEtatSolvabilite UPDATED_CODE_ETAT = CodeEtatSolvabilite.INS;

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

    private static final String ENTITY_API_URL = "/api/mois-solvabilites";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MoisSolvabiliteRepository moisSolvabiliteRepository;

    @Autowired
    private MoisSolvabiliteMapper moisSolvabiliteMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private WebTestClient webTestClient;

    private MoisSolvabilite moisSolvabilite;

    private MoisSolvabilite insertedMoisSolvabilite;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MoisSolvabilite createEntity() {
        return new MoisSolvabilite()
            .mois(DEFAULT_MOIS)
            .codeEtat(DEFAULT_CODE_ETAT)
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
    public static MoisSolvabilite createUpdatedEntity() {
        return new MoisSolvabilite()
            .mois(UPDATED_MOIS)
            .codeEtat(UPDATED_CODE_ETAT)
            .cdAgent(UPDATED_CD_AGENT)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);
    }

    public static void deleteEntities(EntityManager em) {
        try {
            em.deleteAll(MoisSolvabilite.class).block();
        } catch (Exception e) {
            // It can fail, if other entities are still referring this - it will be removed later.
        }
    }

    @BeforeEach
    void initTest() {
        moisSolvabilite = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedMoisSolvabilite != null) {
            moisSolvabiliteRepository.delete(insertedMoisSolvabilite).block();
            insertedMoisSolvabilite = null;
        }
        deleteEntities(em);
    }

    @Test
    void createMoisSolvabilite() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MoisSolvabilite
        MoisSolvabiliteDTO moisSolvabiliteDTO = moisSolvabiliteMapper.toDto(moisSolvabilite);
        var returnedMoisSolvabiliteDTO = webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(moisSolvabiliteDTO))
            .exchange()
            .expectStatus()
            .isCreated()
            .expectBody(MoisSolvabiliteDTO.class)
            .returnResult()
            .getResponseBody();

        // Validate the MoisSolvabilite in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMoisSolvabilite = moisSolvabiliteMapper.toEntity(returnedMoisSolvabiliteDTO);
        assertMoisSolvabiliteUpdatableFieldsEquals(returnedMoisSolvabilite, getPersistedMoisSolvabilite(returnedMoisSolvabilite));

        insertedMoisSolvabilite = returnedMoisSolvabilite;
    }

    @Test
    void createMoisSolvabiliteWithExistingId() throws Exception {
        // Create the MoisSolvabilite with an existing ID
        moisSolvabilite.setId(1L);
        MoisSolvabiliteDTO moisSolvabiliteDTO = moisSolvabiliteMapper.toDto(moisSolvabilite);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(moisSolvabiliteDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the MoisSolvabilite in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    void getAllMoisSolvabilites() {
        // Initialize the database
        insertedMoisSolvabilite = moisSolvabiliteRepository.save(moisSolvabilite).block();

        // Get all the moisSolvabiliteList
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
            .value(hasItem(moisSolvabilite.getId().intValue()))
            .jsonPath("$.[*].mois")
            .value(hasItem(DEFAULT_MOIS.toString()))
            .jsonPath("$.[*].codeEtat")
            .value(hasItem(DEFAULT_CODE_ETAT.toString()))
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
    void getMoisSolvabilite() {
        // Initialize the database
        insertedMoisSolvabilite = moisSolvabiliteRepository.save(moisSolvabilite).block();

        // Get the moisSolvabilite
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, moisSolvabilite.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isOk()
            .expectHeader()
            .contentType(MediaType.APPLICATION_JSON)
            .expectBody()
            .jsonPath("$.id")
            .value(is(moisSolvabilite.getId().intValue()))
            .jsonPath("$.mois")
            .value(is(DEFAULT_MOIS.toString()))
            .jsonPath("$.codeEtat")
            .value(is(DEFAULT_CODE_ETAT.toString()))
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
    void getNonExistingMoisSolvabilite() {
        // Get the moisSolvabilite
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, Long.MAX_VALUE)
            .accept(MediaType.APPLICATION_PROBLEM_JSON)
            .exchange()
            .expectStatus()
            .isNotFound();
    }

    @Test
    void putExistingMoisSolvabilite() throws Exception {
        // Initialize the database
        insertedMoisSolvabilite = moisSolvabiliteRepository.save(moisSolvabilite).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the moisSolvabilite
        MoisSolvabilite updatedMoisSolvabilite = moisSolvabiliteRepository.findById(moisSolvabilite.getId()).block();
        updatedMoisSolvabilite
            .mois(UPDATED_MOIS)
            .codeEtat(UPDATED_CODE_ETAT)
            .cdAgent(UPDATED_CD_AGENT)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);
        MoisSolvabiliteDTO moisSolvabiliteDTO = moisSolvabiliteMapper.toDto(updatedMoisSolvabilite);

        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, moisSolvabiliteDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(moisSolvabiliteDTO))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the MoisSolvabilite in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMoisSolvabiliteToMatchAllProperties(updatedMoisSolvabilite);
    }

    @Test
    void putNonExistingMoisSolvabilite() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        moisSolvabilite.setId(longCount.incrementAndGet());

        // Create the MoisSolvabilite
        MoisSolvabiliteDTO moisSolvabiliteDTO = moisSolvabiliteMapper.toDto(moisSolvabilite);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, moisSolvabiliteDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(moisSolvabiliteDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the MoisSolvabilite in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithIdMismatchMoisSolvabilite() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        moisSolvabilite.setId(longCount.incrementAndGet());

        // Create the MoisSolvabilite
        MoisSolvabiliteDTO moisSolvabiliteDTO = moisSolvabiliteMapper.toDto(moisSolvabilite);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(moisSolvabiliteDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the MoisSolvabilite in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithMissingIdPathParamMoisSolvabilite() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        moisSolvabilite.setId(longCount.incrementAndGet());

        // Create the MoisSolvabilite
        MoisSolvabiliteDTO moisSolvabiliteDTO = moisSolvabiliteMapper.toDto(moisSolvabilite);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(moisSolvabiliteDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the MoisSolvabilite in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void partialUpdateMoisSolvabiliteWithPatch() throws Exception {
        // Initialize the database
        insertedMoisSolvabilite = moisSolvabiliteRepository.save(moisSolvabilite).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the moisSolvabilite using partial update
        MoisSolvabilite partialUpdatedMoisSolvabilite = new MoisSolvabilite();
        partialUpdatedMoisSolvabilite.setId(moisSolvabilite.getId());

        partialUpdatedMoisSolvabilite.userCreation(UPDATED_USER_CREATION).timeCreation(UPDATED_TIME_CREATION);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedMoisSolvabilite.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedMoisSolvabilite))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the MoisSolvabilite in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMoisSolvabiliteUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMoisSolvabilite, moisSolvabilite),
            getPersistedMoisSolvabilite(moisSolvabilite)
        );
    }

    @Test
    void fullUpdateMoisSolvabiliteWithPatch() throws Exception {
        // Initialize the database
        insertedMoisSolvabilite = moisSolvabiliteRepository.save(moisSolvabilite).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the moisSolvabilite using partial update
        MoisSolvabilite partialUpdatedMoisSolvabilite = new MoisSolvabilite();
        partialUpdatedMoisSolvabilite.setId(moisSolvabilite.getId());

        partialUpdatedMoisSolvabilite
            .mois(UPDATED_MOIS)
            .codeEtat(UPDATED_CODE_ETAT)
            .cdAgent(UPDATED_CD_AGENT)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedMoisSolvabilite.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedMoisSolvabilite))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the MoisSolvabilite in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMoisSolvabiliteUpdatableFieldsEquals(
            partialUpdatedMoisSolvabilite,
            getPersistedMoisSolvabilite(partialUpdatedMoisSolvabilite)
        );
    }

    @Test
    void patchNonExistingMoisSolvabilite() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        moisSolvabilite.setId(longCount.incrementAndGet());

        // Create the MoisSolvabilite
        MoisSolvabiliteDTO moisSolvabiliteDTO = moisSolvabiliteMapper.toDto(moisSolvabilite);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, moisSolvabiliteDTO.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(moisSolvabiliteDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the MoisSolvabilite in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithIdMismatchMoisSolvabilite() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        moisSolvabilite.setId(longCount.incrementAndGet());

        // Create the MoisSolvabilite
        MoisSolvabiliteDTO moisSolvabiliteDTO = moisSolvabiliteMapper.toDto(moisSolvabilite);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(moisSolvabiliteDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the MoisSolvabilite in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithMissingIdPathParamMoisSolvabilite() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        moisSolvabilite.setId(longCount.incrementAndGet());

        // Create the MoisSolvabilite
        MoisSolvabiliteDTO moisSolvabiliteDTO = moisSolvabiliteMapper.toDto(moisSolvabilite);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(moisSolvabiliteDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the MoisSolvabilite in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void deleteMoisSolvabilite() {
        // Initialize the database
        insertedMoisSolvabilite = moisSolvabiliteRepository.save(moisSolvabilite).block();

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the moisSolvabilite
        webTestClient
            .delete()
            .uri(ENTITY_API_URL_ID, moisSolvabilite.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isNoContent();

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return moisSolvabiliteRepository.count().block();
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

    protected MoisSolvabilite getPersistedMoisSolvabilite(MoisSolvabilite moisSolvabilite) {
        return moisSolvabiliteRepository.findById(moisSolvabilite.getId()).block();
    }

    protected void assertPersistedMoisSolvabiliteToMatchAllProperties(MoisSolvabilite expectedMoisSolvabilite) {
        // Test fails because reactive api returns an empty object instead of null
        // assertMoisSolvabiliteAllPropertiesEquals(expectedMoisSolvabilite, getPersistedMoisSolvabilite(expectedMoisSolvabilite));
        assertMoisSolvabiliteUpdatableFieldsEquals(expectedMoisSolvabilite, getPersistedMoisSolvabilite(expectedMoisSolvabilite));
    }

    protected void assertPersistedMoisSolvabiliteToMatchUpdatableProperties(MoisSolvabilite expectedMoisSolvabilite) {
        // Test fails because reactive api returns an empty object instead of null
        // assertMoisSolvabiliteAllUpdatablePropertiesEquals(expectedMoisSolvabilite, getPersistedMoisSolvabilite(expectedMoisSolvabilite));
        assertMoisSolvabiliteUpdatableFieldsEquals(expectedMoisSolvabilite, getPersistedMoisSolvabilite(expectedMoisSolvabilite));
    }
}
