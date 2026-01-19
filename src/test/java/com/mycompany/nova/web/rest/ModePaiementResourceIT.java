package com.mycompany.nova.web.rest;

import static com.mycompany.nova.domain.ModePaiementAsserts.*;
import static com.mycompany.nova.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.is;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.nova.IntegrationTest;
import com.mycompany.nova.domain.ModePaiement;
import com.mycompany.nova.domain.enumeration.ModalitePaiement;
import com.mycompany.nova.repository.EntityManager;
import com.mycompany.nova.repository.ModePaiementRepository;
import com.mycompany.nova.service.dto.ModePaiementDTO;
import com.mycompany.nova.service.mapper.ModePaiementMapper;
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
 * Integration tests for the {@link ModePaiementResource} REST controller.
 */
@IntegrationTest
@AutoConfigureWebTestClient(timeout = IntegrationTest.DEFAULT_ENTITY_TIMEOUT)
@WithMockUser
class ModePaiementResourceIT {

    private static final DateTimeFormatter LOCAL_DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final ModalitePaiement DEFAULT_CODE = ModalitePaiement.PRELEVEMENT;
    private static final ModalitePaiement UPDATED_CODE = ModalitePaiement.VIREMENT;

    private static final LocalDate DEFAULT_DATE_EFFET = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DATE_EFFET = LocalDate.now(ZoneId.systemDefault());

    private static final String DEFAULT_USER_MAJ = "AAAAAAAAAA";
    private static final String UPDATED_USER_MAJ = "BBBBBBBBBB";

    private static final LocalTime DEFAULT_TIME_MAJ = LocalTime.NOON;
    private static final LocalTime UPDATED_TIME_MAJ = LocalTime.MAX.withNano(0);

    private static final Integer DEFAULT_NUM_MAJ = 1;
    private static final Integer UPDATED_NUM_MAJ = 2;

    private static final String ENTITY_API_URL = "/api/mode-paiements";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ModePaiementRepository modePaiementRepository;

    @Autowired
    private ModePaiementMapper modePaiementMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private WebTestClient webTestClient;

    private ModePaiement modePaiement;

    private ModePaiement insertedModePaiement;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ModePaiement createEntity() {
        return new ModePaiement()
            .code(DEFAULT_CODE)
            .dateEffet(DEFAULT_DATE_EFFET)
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
    public static ModePaiement createUpdatedEntity() {
        return new ModePaiement()
            .code(UPDATED_CODE)
            .dateEffet(UPDATED_DATE_EFFET)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);
    }

    public static void deleteEntities(EntityManager em) {
        try {
            em.deleteAll(ModePaiement.class).block();
        } catch (Exception e) {
            // It can fail, if other entities are still referring this - it will be removed later.
        }
    }

    @BeforeEach
    void initTest() {
        modePaiement = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedModePaiement != null) {
            modePaiementRepository.delete(insertedModePaiement).block();
            insertedModePaiement = null;
        }
        deleteEntities(em);
    }

    @Test
    void createModePaiement() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ModePaiement
        ModePaiementDTO modePaiementDTO = modePaiementMapper.toDto(modePaiement);
        var returnedModePaiementDTO = webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(modePaiementDTO))
            .exchange()
            .expectStatus()
            .isCreated()
            .expectBody(ModePaiementDTO.class)
            .returnResult()
            .getResponseBody();

        // Validate the ModePaiement in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedModePaiement = modePaiementMapper.toEntity(returnedModePaiementDTO);
        assertModePaiementUpdatableFieldsEquals(returnedModePaiement, getPersistedModePaiement(returnedModePaiement));

        insertedModePaiement = returnedModePaiement;
    }

    @Test
    void createModePaiementWithExistingId() throws Exception {
        // Create the ModePaiement with an existing ID
        modePaiement.setId(1L);
        ModePaiementDTO modePaiementDTO = modePaiementMapper.toDto(modePaiement);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(modePaiementDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the ModePaiement in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    void getAllModePaiements() {
        // Initialize the database
        insertedModePaiement = modePaiementRepository.save(modePaiement).block();

        // Get all the modePaiementList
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
            .value(hasItem(modePaiement.getId().intValue()))
            .jsonPath("$.[*].code")
            .value(hasItem(DEFAULT_CODE.toString()))
            .jsonPath("$.[*].dateEffet")
            .value(hasItem(DEFAULT_DATE_EFFET.toString()))
            .jsonPath("$.[*].userMaj")
            .value(hasItem(DEFAULT_USER_MAJ))
            .jsonPath("$.[*].timeMaj")
            .value(hasItem(DEFAULT_TIME_MAJ.format(LOCAL_DATE_TIME_FORMAT)))
            .jsonPath("$.[*].numMaj")
            .value(hasItem(DEFAULT_NUM_MAJ));
    }

    @Test
    void getModePaiement() {
        // Initialize the database
        insertedModePaiement = modePaiementRepository.save(modePaiement).block();

        // Get the modePaiement
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, modePaiement.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isOk()
            .expectHeader()
            .contentType(MediaType.APPLICATION_JSON)
            .expectBody()
            .jsonPath("$.id")
            .value(is(modePaiement.getId().intValue()))
            .jsonPath("$.code")
            .value(is(DEFAULT_CODE.toString()))
            .jsonPath("$.dateEffet")
            .value(is(DEFAULT_DATE_EFFET.toString()))
            .jsonPath("$.userMaj")
            .value(is(DEFAULT_USER_MAJ))
            .jsonPath("$.timeMaj")
            .value(is(DEFAULT_TIME_MAJ.format(LOCAL_DATE_TIME_FORMAT)))
            .jsonPath("$.numMaj")
            .value(is(DEFAULT_NUM_MAJ));
    }

    @Test
    void getNonExistingModePaiement() {
        // Get the modePaiement
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, Long.MAX_VALUE)
            .accept(MediaType.APPLICATION_PROBLEM_JSON)
            .exchange()
            .expectStatus()
            .isNotFound();
    }

    @Test
    void putExistingModePaiement() throws Exception {
        // Initialize the database
        insertedModePaiement = modePaiementRepository.save(modePaiement).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the modePaiement
        ModePaiement updatedModePaiement = modePaiementRepository.findById(modePaiement.getId()).block();
        updatedModePaiement
            .code(UPDATED_CODE)
            .dateEffet(UPDATED_DATE_EFFET)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);
        ModePaiementDTO modePaiementDTO = modePaiementMapper.toDto(updatedModePaiement);

        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, modePaiementDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(modePaiementDTO))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the ModePaiement in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedModePaiementToMatchAllProperties(updatedModePaiement);
    }

    @Test
    void putNonExistingModePaiement() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        modePaiement.setId(longCount.incrementAndGet());

        // Create the ModePaiement
        ModePaiementDTO modePaiementDTO = modePaiementMapper.toDto(modePaiement);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, modePaiementDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(modePaiementDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the ModePaiement in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithIdMismatchModePaiement() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        modePaiement.setId(longCount.incrementAndGet());

        // Create the ModePaiement
        ModePaiementDTO modePaiementDTO = modePaiementMapper.toDto(modePaiement);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(modePaiementDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the ModePaiement in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithMissingIdPathParamModePaiement() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        modePaiement.setId(longCount.incrementAndGet());

        // Create the ModePaiement
        ModePaiementDTO modePaiementDTO = modePaiementMapper.toDto(modePaiement);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(modePaiementDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the ModePaiement in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void partialUpdateModePaiementWithPatch() throws Exception {
        // Initialize the database
        insertedModePaiement = modePaiementRepository.save(modePaiement).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the modePaiement using partial update
        ModePaiement partialUpdatedModePaiement = new ModePaiement();
        partialUpdatedModePaiement.setId(modePaiement.getId());

        partialUpdatedModePaiement.numMaj(UPDATED_NUM_MAJ);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedModePaiement.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedModePaiement))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the ModePaiement in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertModePaiementUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedModePaiement, modePaiement),
            getPersistedModePaiement(modePaiement)
        );
    }

    @Test
    void fullUpdateModePaiementWithPatch() throws Exception {
        // Initialize the database
        insertedModePaiement = modePaiementRepository.save(modePaiement).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the modePaiement using partial update
        ModePaiement partialUpdatedModePaiement = new ModePaiement();
        partialUpdatedModePaiement.setId(modePaiement.getId());

        partialUpdatedModePaiement
            .code(UPDATED_CODE)
            .dateEffet(UPDATED_DATE_EFFET)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedModePaiement.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedModePaiement))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the ModePaiement in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertModePaiementUpdatableFieldsEquals(partialUpdatedModePaiement, getPersistedModePaiement(partialUpdatedModePaiement));
    }

    @Test
    void patchNonExistingModePaiement() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        modePaiement.setId(longCount.incrementAndGet());

        // Create the ModePaiement
        ModePaiementDTO modePaiementDTO = modePaiementMapper.toDto(modePaiement);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, modePaiementDTO.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(modePaiementDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the ModePaiement in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithIdMismatchModePaiement() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        modePaiement.setId(longCount.incrementAndGet());

        // Create the ModePaiement
        ModePaiementDTO modePaiementDTO = modePaiementMapper.toDto(modePaiement);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(modePaiementDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the ModePaiement in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithMissingIdPathParamModePaiement() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        modePaiement.setId(longCount.incrementAndGet());

        // Create the ModePaiement
        ModePaiementDTO modePaiementDTO = modePaiementMapper.toDto(modePaiement);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(modePaiementDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the ModePaiement in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void deleteModePaiement() {
        // Initialize the database
        insertedModePaiement = modePaiementRepository.save(modePaiement).block();

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the modePaiement
        webTestClient
            .delete()
            .uri(ENTITY_API_URL_ID, modePaiement.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isNoContent();

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return modePaiementRepository.count().block();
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

    protected ModePaiement getPersistedModePaiement(ModePaiement modePaiement) {
        return modePaiementRepository.findById(modePaiement.getId()).block();
    }

    protected void assertPersistedModePaiementToMatchAllProperties(ModePaiement expectedModePaiement) {
        // Test fails because reactive api returns an empty object instead of null
        // assertModePaiementAllPropertiesEquals(expectedModePaiement, getPersistedModePaiement(expectedModePaiement));
        assertModePaiementUpdatableFieldsEquals(expectedModePaiement, getPersistedModePaiement(expectedModePaiement));
    }

    protected void assertPersistedModePaiementToMatchUpdatableProperties(ModePaiement expectedModePaiement) {
        // Test fails because reactive api returns an empty object instead of null
        // assertModePaiementAllUpdatablePropertiesEquals(expectedModePaiement, getPersistedModePaiement(expectedModePaiement));
        assertModePaiementUpdatableFieldsEquals(expectedModePaiement, getPersistedModePaiement(expectedModePaiement));
    }
}
