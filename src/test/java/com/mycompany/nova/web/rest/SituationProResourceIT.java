package com.mycompany.nova.web.rest;

import static com.mycompany.nova.domain.SituationProAsserts.*;
import static com.mycompany.nova.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.is;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.nova.IntegrationTest;
import com.mycompany.nova.domain.SituationPro;
import com.mycompany.nova.repository.EntityManager;
import com.mycompany.nova.repository.SituationProRepository;
import com.mycompany.nova.service.dto.SituationProDTO;
import com.mycompany.nova.service.mapper.SituationProMapper;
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
 * Integration tests for the {@link SituationProResource} REST controller.
 */
@IntegrationTest
@AutoConfigureWebTestClient(timeout = IntegrationTest.DEFAULT_ENTITY_TIMEOUT)
@WithMockUser
class SituationProResourceIT {

    private static final DateTimeFormatter LOCAL_DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final LocalDate DEFAULT_DATE_DEBUT = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DATE_DEBUT = LocalDate.now(ZoneId.systemDefault());

    private static final LocalDate DEFAULT_DATE_FIN = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DATE_FIN = LocalDate.now(ZoneId.systemDefault());

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_COMMENTAIRE = "AAAAAAAAAA";
    private static final String UPDATED_COMMENTAIRE = "BBBBBBBBBB";

    private static final Long DEFAULT_ID_DEBITEUR = 1L;
    private static final Long UPDATED_ID_DEBITEUR = 2L;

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

    private static final String ENTITY_API_URL = "/api/situation-pros";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private SituationProRepository situationProRepository;

    @Autowired
    private SituationProMapper situationProMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private WebTestClient webTestClient;

    private SituationPro situationPro;

    private SituationPro insertedSituationPro;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static SituationPro createEntity() {
        return new SituationPro()
            .dateDebut(DEFAULT_DATE_DEBUT)
            .dateFin(DEFAULT_DATE_FIN)
            .code(DEFAULT_CODE)
            .commentaire(DEFAULT_COMMENTAIRE)
            .idDebiteur(DEFAULT_ID_DEBITEUR)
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
    public static SituationPro createUpdatedEntity() {
        return new SituationPro()
            .dateDebut(UPDATED_DATE_DEBUT)
            .dateFin(UPDATED_DATE_FIN)
            .code(UPDATED_CODE)
            .commentaire(UPDATED_COMMENTAIRE)
            .idDebiteur(UPDATED_ID_DEBITEUR)
            .cdAgent(UPDATED_CD_AGENT)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);
    }

    public static void deleteEntities(EntityManager em) {
        try {
            em.deleteAll(SituationPro.class).block();
        } catch (Exception e) {
            // It can fail, if other entities are still referring this - it will be removed later.
        }
    }

    @BeforeEach
    void initTest() {
        situationPro = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedSituationPro != null) {
            situationProRepository.delete(insertedSituationPro).block();
            insertedSituationPro = null;
        }
        deleteEntities(em);
    }

    @Test
    void createSituationPro() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the SituationPro
        SituationProDTO situationProDTO = situationProMapper.toDto(situationPro);
        var returnedSituationProDTO = webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(situationProDTO))
            .exchange()
            .expectStatus()
            .isCreated()
            .expectBody(SituationProDTO.class)
            .returnResult()
            .getResponseBody();

        // Validate the SituationPro in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedSituationPro = situationProMapper.toEntity(returnedSituationProDTO);
        assertSituationProUpdatableFieldsEquals(returnedSituationPro, getPersistedSituationPro(returnedSituationPro));

        insertedSituationPro = returnedSituationPro;
    }

    @Test
    void createSituationProWithExistingId() throws Exception {
        // Create the SituationPro with an existing ID
        situationPro.setId(1L);
        SituationProDTO situationProDTO = situationProMapper.toDto(situationPro);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(situationProDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the SituationPro in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    void getAllSituationPros() {
        // Initialize the database
        insertedSituationPro = situationProRepository.save(situationPro).block();

        // Get all the situationProList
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
            .value(hasItem(situationPro.getId().intValue()))
            .jsonPath("$.[*].dateDebut")
            .value(hasItem(DEFAULT_DATE_DEBUT.toString()))
            .jsonPath("$.[*].dateFin")
            .value(hasItem(DEFAULT_DATE_FIN.toString()))
            .jsonPath("$.[*].code")
            .value(hasItem(DEFAULT_CODE))
            .jsonPath("$.[*].commentaire")
            .value(hasItem(DEFAULT_COMMENTAIRE))
            .jsonPath("$.[*].idDebiteur")
            .value(hasItem(DEFAULT_ID_DEBITEUR.intValue()))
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
    void getSituationPro() {
        // Initialize the database
        insertedSituationPro = situationProRepository.save(situationPro).block();

        // Get the situationPro
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, situationPro.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isOk()
            .expectHeader()
            .contentType(MediaType.APPLICATION_JSON)
            .expectBody()
            .jsonPath("$.id")
            .value(is(situationPro.getId().intValue()))
            .jsonPath("$.dateDebut")
            .value(is(DEFAULT_DATE_DEBUT.toString()))
            .jsonPath("$.dateFin")
            .value(is(DEFAULT_DATE_FIN.toString()))
            .jsonPath("$.code")
            .value(is(DEFAULT_CODE))
            .jsonPath("$.commentaire")
            .value(is(DEFAULT_COMMENTAIRE))
            .jsonPath("$.idDebiteur")
            .value(is(DEFAULT_ID_DEBITEUR.intValue()))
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
    void getNonExistingSituationPro() {
        // Get the situationPro
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, Long.MAX_VALUE)
            .accept(MediaType.APPLICATION_PROBLEM_JSON)
            .exchange()
            .expectStatus()
            .isNotFound();
    }

    @Test
    void putExistingSituationPro() throws Exception {
        // Initialize the database
        insertedSituationPro = situationProRepository.save(situationPro).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the situationPro
        SituationPro updatedSituationPro = situationProRepository.findById(situationPro.getId()).block();
        updatedSituationPro
            .dateDebut(UPDATED_DATE_DEBUT)
            .dateFin(UPDATED_DATE_FIN)
            .code(UPDATED_CODE)
            .commentaire(UPDATED_COMMENTAIRE)
            .idDebiteur(UPDATED_ID_DEBITEUR)
            .cdAgent(UPDATED_CD_AGENT)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);
        SituationProDTO situationProDTO = situationProMapper.toDto(updatedSituationPro);

        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, situationProDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(situationProDTO))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the SituationPro in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedSituationProToMatchAllProperties(updatedSituationPro);
    }

    @Test
    void putNonExistingSituationPro() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        situationPro.setId(longCount.incrementAndGet());

        // Create the SituationPro
        SituationProDTO situationProDTO = situationProMapper.toDto(situationPro);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, situationProDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(situationProDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the SituationPro in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithIdMismatchSituationPro() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        situationPro.setId(longCount.incrementAndGet());

        // Create the SituationPro
        SituationProDTO situationProDTO = situationProMapper.toDto(situationPro);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(situationProDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the SituationPro in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithMissingIdPathParamSituationPro() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        situationPro.setId(longCount.incrementAndGet());

        // Create the SituationPro
        SituationProDTO situationProDTO = situationProMapper.toDto(situationPro);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(situationProDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the SituationPro in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void partialUpdateSituationProWithPatch() throws Exception {
        // Initialize the database
        insertedSituationPro = situationProRepository.save(situationPro).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the situationPro using partial update
        SituationPro partialUpdatedSituationPro = new SituationPro();
        partialUpdatedSituationPro.setId(situationPro.getId());

        partialUpdatedSituationPro
            .dateDebut(UPDATED_DATE_DEBUT)
            .dateFin(UPDATED_DATE_FIN)
            .commentaire(UPDATED_COMMENTAIRE)
            .idDebiteur(UPDATED_ID_DEBITEUR)
            .userMaj(UPDATED_USER_MAJ)
            .numMaj(UPDATED_NUM_MAJ);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedSituationPro.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedSituationPro))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the SituationPro in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSituationProUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedSituationPro, situationPro),
            getPersistedSituationPro(situationPro)
        );
    }

    @Test
    void fullUpdateSituationProWithPatch() throws Exception {
        // Initialize the database
        insertedSituationPro = situationProRepository.save(situationPro).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the situationPro using partial update
        SituationPro partialUpdatedSituationPro = new SituationPro();
        partialUpdatedSituationPro.setId(situationPro.getId());

        partialUpdatedSituationPro
            .dateDebut(UPDATED_DATE_DEBUT)
            .dateFin(UPDATED_DATE_FIN)
            .code(UPDATED_CODE)
            .commentaire(UPDATED_COMMENTAIRE)
            .idDebiteur(UPDATED_ID_DEBITEUR)
            .cdAgent(UPDATED_CD_AGENT)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedSituationPro.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedSituationPro))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the SituationPro in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSituationProUpdatableFieldsEquals(partialUpdatedSituationPro, getPersistedSituationPro(partialUpdatedSituationPro));
    }

    @Test
    void patchNonExistingSituationPro() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        situationPro.setId(longCount.incrementAndGet());

        // Create the SituationPro
        SituationProDTO situationProDTO = situationProMapper.toDto(situationPro);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, situationProDTO.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(situationProDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the SituationPro in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithIdMismatchSituationPro() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        situationPro.setId(longCount.incrementAndGet());

        // Create the SituationPro
        SituationProDTO situationProDTO = situationProMapper.toDto(situationPro);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(situationProDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the SituationPro in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithMissingIdPathParamSituationPro() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        situationPro.setId(longCount.incrementAndGet());

        // Create the SituationPro
        SituationProDTO situationProDTO = situationProMapper.toDto(situationPro);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(situationProDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the SituationPro in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void deleteSituationPro() {
        // Initialize the database
        insertedSituationPro = situationProRepository.save(situationPro).block();

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the situationPro
        webTestClient
            .delete()
            .uri(ENTITY_API_URL_ID, situationPro.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isNoContent();

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return situationProRepository.count().block();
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

    protected SituationPro getPersistedSituationPro(SituationPro situationPro) {
        return situationProRepository.findById(situationPro.getId()).block();
    }

    protected void assertPersistedSituationProToMatchAllProperties(SituationPro expectedSituationPro) {
        // Test fails because reactive api returns an empty object instead of null
        // assertSituationProAllPropertiesEquals(expectedSituationPro, getPersistedSituationPro(expectedSituationPro));
        assertSituationProUpdatableFieldsEquals(expectedSituationPro, getPersistedSituationPro(expectedSituationPro));
    }

    protected void assertPersistedSituationProToMatchUpdatableProperties(SituationPro expectedSituationPro) {
        // Test fails because reactive api returns an empty object instead of null
        // assertSituationProAllUpdatablePropertiesEquals(expectedSituationPro, getPersistedSituationPro(expectedSituationPro));
        assertSituationProUpdatableFieldsEquals(expectedSituationPro, getPersistedSituationPro(expectedSituationPro));
    }
}
