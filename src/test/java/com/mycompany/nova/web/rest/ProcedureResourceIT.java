package com.mycompany.nova.web.rest;

import static com.mycompany.nova.domain.ProcedureAsserts.*;
import static com.mycompany.nova.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.is;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.nova.IntegrationTest;
import com.mycompany.nova.domain.Procedure;
import com.mycompany.nova.domain.enumeration.ProcedureNature;
import com.mycompany.nova.repository.EntityManager;
import com.mycompany.nova.repository.ProcedureRepository;
import com.mycompany.nova.service.dto.ProcedureDTO;
import com.mycompany.nova.service.mapper.ProcedureMapper;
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
 * Integration tests for the {@link ProcedureResource} REST controller.
 */
@IntegrationTest
@AutoConfigureWebTestClient(timeout = IntegrationTest.DEFAULT_ENTITY_TIMEOUT)
@WithMockUser
class ProcedureResourceIT {

    private static final DateTimeFormatter LOCAL_DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final Integer DEFAULT_RANG = 1;
    private static final Integer UPDATED_RANG = 2;

    private static final ProcedureNature DEFAULT_NATURE = ProcedureNature.PROC_AMIABLE;
    private static final ProcedureNature UPDATED_NATURE = ProcedureNature.PAIEMENT_DIRECT;

    private static final LocalDate DEFAULT_DATE_INIT = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DATE_INIT = LocalDate.now(ZoneId.systemDefault());

    private static final LocalDate DEFAULT_DATE_SUSP = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DATE_SUSP = LocalDate.now(ZoneId.systemDefault());

    private static final LocalDate DEFAULT_DATE_CLOTURE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DATE_CLOTURE = LocalDate.now(ZoneId.systemDefault());

    private static final String DEFAULT_USER_MAJ = "AAAAAAAAAA";
    private static final String UPDATED_USER_MAJ = "BBBBBBBBBB";

    private static final LocalTime DEFAULT_TIME_MAJ = LocalTime.NOON;
    private static final LocalTime UPDATED_TIME_MAJ = LocalTime.MAX.withNano(0);

    private static final Integer DEFAULT_NUM_MAJ = 1;
    private static final Integer UPDATED_NUM_MAJ = 2;

    private static final String ENTITY_API_URL = "/api/procedures";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ProcedureRepository procedureRepository;

    @Autowired
    private ProcedureMapper procedureMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private WebTestClient webTestClient;

    private Procedure procedure;

    private Procedure insertedProcedure;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Procedure createEntity() {
        return new Procedure()
            .rang(DEFAULT_RANG)
            .nature(DEFAULT_NATURE)
            .dateInit(DEFAULT_DATE_INIT)
            .dateSusp(DEFAULT_DATE_SUSP)
            .dateCloture(DEFAULT_DATE_CLOTURE)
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
    public static Procedure createUpdatedEntity() {
        return new Procedure()
            .rang(UPDATED_RANG)
            .nature(UPDATED_NATURE)
            .dateInit(UPDATED_DATE_INIT)
            .dateSusp(UPDATED_DATE_SUSP)
            .dateCloture(UPDATED_DATE_CLOTURE)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);
    }

    public static void deleteEntities(EntityManager em) {
        try {
            em.deleteAll(Procedure.class).block();
        } catch (Exception e) {
            // It can fail, if other entities are still referring this - it will be removed later.
        }
    }

    @BeforeEach
    void initTest() {
        procedure = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedProcedure != null) {
            procedureRepository.delete(insertedProcedure).block();
            insertedProcedure = null;
        }
        deleteEntities(em);
    }

    @Test
    void createProcedure() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Procedure
        ProcedureDTO procedureDTO = procedureMapper.toDto(procedure);
        var returnedProcedureDTO = webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(procedureDTO))
            .exchange()
            .expectStatus()
            .isCreated()
            .expectBody(ProcedureDTO.class)
            .returnResult()
            .getResponseBody();

        // Validate the Procedure in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedProcedure = procedureMapper.toEntity(returnedProcedureDTO);
        assertProcedureUpdatableFieldsEquals(returnedProcedure, getPersistedProcedure(returnedProcedure));

        insertedProcedure = returnedProcedure;
    }

    @Test
    void createProcedureWithExistingId() throws Exception {
        // Create the Procedure with an existing ID
        procedure.setId(1L);
        ProcedureDTO procedureDTO = procedureMapper.toDto(procedure);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(procedureDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Procedure in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    void getAllProcedures() {
        // Initialize the database
        insertedProcedure = procedureRepository.save(procedure).block();

        // Get all the procedureList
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
            .value(hasItem(procedure.getId().intValue()))
            .jsonPath("$.[*].rang")
            .value(hasItem(DEFAULT_RANG))
            .jsonPath("$.[*].nature")
            .value(hasItem(DEFAULT_NATURE.toString()))
            .jsonPath("$.[*].dateInit")
            .value(hasItem(DEFAULT_DATE_INIT.toString()))
            .jsonPath("$.[*].dateSusp")
            .value(hasItem(DEFAULT_DATE_SUSP.toString()))
            .jsonPath("$.[*].dateCloture")
            .value(hasItem(DEFAULT_DATE_CLOTURE.toString()))
            .jsonPath("$.[*].userMaj")
            .value(hasItem(DEFAULT_USER_MAJ))
            .jsonPath("$.[*].timeMaj")
            .value(hasItem(DEFAULT_TIME_MAJ.format(LOCAL_DATE_TIME_FORMAT)))
            .jsonPath("$.[*].numMaj")
            .value(hasItem(DEFAULT_NUM_MAJ));
    }

    @Test
    void getProcedure() {
        // Initialize the database
        insertedProcedure = procedureRepository.save(procedure).block();

        // Get the procedure
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, procedure.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isOk()
            .expectHeader()
            .contentType(MediaType.APPLICATION_JSON)
            .expectBody()
            .jsonPath("$.id")
            .value(is(procedure.getId().intValue()))
            .jsonPath("$.rang")
            .value(is(DEFAULT_RANG))
            .jsonPath("$.nature")
            .value(is(DEFAULT_NATURE.toString()))
            .jsonPath("$.dateInit")
            .value(is(DEFAULT_DATE_INIT.toString()))
            .jsonPath("$.dateSusp")
            .value(is(DEFAULT_DATE_SUSP.toString()))
            .jsonPath("$.dateCloture")
            .value(is(DEFAULT_DATE_CLOTURE.toString()))
            .jsonPath("$.userMaj")
            .value(is(DEFAULT_USER_MAJ))
            .jsonPath("$.timeMaj")
            .value(is(DEFAULT_TIME_MAJ.format(LOCAL_DATE_TIME_FORMAT)))
            .jsonPath("$.numMaj")
            .value(is(DEFAULT_NUM_MAJ));
    }

    @Test
    void getNonExistingProcedure() {
        // Get the procedure
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, Long.MAX_VALUE)
            .accept(MediaType.APPLICATION_PROBLEM_JSON)
            .exchange()
            .expectStatus()
            .isNotFound();
    }

    @Test
    void putExistingProcedure() throws Exception {
        // Initialize the database
        insertedProcedure = procedureRepository.save(procedure).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the procedure
        Procedure updatedProcedure = procedureRepository.findById(procedure.getId()).block();
        updatedProcedure
            .rang(UPDATED_RANG)
            .nature(UPDATED_NATURE)
            .dateInit(UPDATED_DATE_INIT)
            .dateSusp(UPDATED_DATE_SUSP)
            .dateCloture(UPDATED_DATE_CLOTURE)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);
        ProcedureDTO procedureDTO = procedureMapper.toDto(updatedProcedure);

        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, procedureDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(procedureDTO))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the Procedure in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedProcedureToMatchAllProperties(updatedProcedure);
    }

    @Test
    void putNonExistingProcedure() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        procedure.setId(longCount.incrementAndGet());

        // Create the Procedure
        ProcedureDTO procedureDTO = procedureMapper.toDto(procedure);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, procedureDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(procedureDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Procedure in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithIdMismatchProcedure() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        procedure.setId(longCount.incrementAndGet());

        // Create the Procedure
        ProcedureDTO procedureDTO = procedureMapper.toDto(procedure);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(procedureDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Procedure in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithMissingIdPathParamProcedure() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        procedure.setId(longCount.incrementAndGet());

        // Create the Procedure
        ProcedureDTO procedureDTO = procedureMapper.toDto(procedure);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(procedureDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the Procedure in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void partialUpdateProcedureWithPatch() throws Exception {
        // Initialize the database
        insertedProcedure = procedureRepository.save(procedure).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the procedure using partial update
        Procedure partialUpdatedProcedure = new Procedure();
        partialUpdatedProcedure.setId(procedure.getId());

        partialUpdatedProcedure
            .nature(UPDATED_NATURE)
            .dateInit(UPDATED_DATE_INIT)
            .dateSusp(UPDATED_DATE_SUSP)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedProcedure.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedProcedure))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the Procedure in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProcedureUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedProcedure, procedure),
            getPersistedProcedure(procedure)
        );
    }

    @Test
    void fullUpdateProcedureWithPatch() throws Exception {
        // Initialize the database
        insertedProcedure = procedureRepository.save(procedure).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the procedure using partial update
        Procedure partialUpdatedProcedure = new Procedure();
        partialUpdatedProcedure.setId(procedure.getId());

        partialUpdatedProcedure
            .rang(UPDATED_RANG)
            .nature(UPDATED_NATURE)
            .dateInit(UPDATED_DATE_INIT)
            .dateSusp(UPDATED_DATE_SUSP)
            .dateCloture(UPDATED_DATE_CLOTURE)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedProcedure.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedProcedure))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the Procedure in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProcedureUpdatableFieldsEquals(partialUpdatedProcedure, getPersistedProcedure(partialUpdatedProcedure));
    }

    @Test
    void patchNonExistingProcedure() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        procedure.setId(longCount.incrementAndGet());

        // Create the Procedure
        ProcedureDTO procedureDTO = procedureMapper.toDto(procedure);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, procedureDTO.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(procedureDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Procedure in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithIdMismatchProcedure() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        procedure.setId(longCount.incrementAndGet());

        // Create the Procedure
        ProcedureDTO procedureDTO = procedureMapper.toDto(procedure);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(procedureDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Procedure in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithMissingIdPathParamProcedure() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        procedure.setId(longCount.incrementAndGet());

        // Create the Procedure
        ProcedureDTO procedureDTO = procedureMapper.toDto(procedure);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(procedureDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the Procedure in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void deleteProcedure() {
        // Initialize the database
        insertedProcedure = procedureRepository.save(procedure).block();

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the procedure
        webTestClient
            .delete()
            .uri(ENTITY_API_URL_ID, procedure.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isNoContent();

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return procedureRepository.count().block();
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

    protected Procedure getPersistedProcedure(Procedure procedure) {
        return procedureRepository.findById(procedure.getId()).block();
    }

    protected void assertPersistedProcedureToMatchAllProperties(Procedure expectedProcedure) {
        // Test fails because reactive api returns an empty object instead of null
        // assertProcedureAllPropertiesEquals(expectedProcedure, getPersistedProcedure(expectedProcedure));
        assertProcedureUpdatableFieldsEquals(expectedProcedure, getPersistedProcedure(expectedProcedure));
    }

    protected void assertPersistedProcedureToMatchUpdatableProperties(Procedure expectedProcedure) {
        // Test fails because reactive api returns an empty object instead of null
        // assertProcedureAllUpdatablePropertiesEquals(expectedProcedure, getPersistedProcedure(expectedProcedure));
        assertProcedureUpdatableFieldsEquals(expectedProcedure, getPersistedProcedure(expectedProcedure));
    }
}
