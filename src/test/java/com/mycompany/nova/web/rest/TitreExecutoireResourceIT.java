package com.mycompany.nova.web.rest;

import static com.mycompany.nova.domain.TitreExecutoireAsserts.*;
import static com.mycompany.nova.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.is;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.nova.IntegrationTest;
import com.mycompany.nova.domain.TitreExecutoire;
import com.mycompany.nova.repository.EntityManager;
import com.mycompany.nova.repository.TitreExecutoireRepository;
import com.mycompany.nova.service.dto.TitreExecutoireDTO;
import com.mycompany.nova.service.mapper.TitreExecutoireMapper;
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
 * Integration tests for the {@link TitreExecutoireResource} REST controller.
 */
@IntegrationTest
@AutoConfigureWebTestClient(timeout = IntegrationTest.DEFAULT_ENTITY_TIMEOUT)
@WithMockUser
class TitreExecutoireResourceIT {

    private static final DateTimeFormatter LOCAL_DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final String DEFAULT_USER_MAJ = "AAAAAAAAAA";
    private static final String UPDATED_USER_MAJ = "BBBBBBBBBB";

    private static final LocalTime DEFAULT_TIME_MAJ = LocalTime.NOON;
    private static final LocalTime UPDATED_TIME_MAJ = LocalTime.MAX.withNano(0);

    private static final Integer DEFAULT_NUM_MAJ = 1;
    private static final Integer UPDATED_NUM_MAJ = 2;

    private static final String ENTITY_API_URL = "/api/titre-executoires";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TitreExecutoireRepository titreExecutoireRepository;

    @Autowired
    private TitreExecutoireMapper titreExecutoireMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private WebTestClient webTestClient;

    private TitreExecutoire titreExecutoire;

    private TitreExecutoire insertedTitreExecutoire;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TitreExecutoire createEntity() {
        return new TitreExecutoire().userMaj(DEFAULT_USER_MAJ).timeMaj(DEFAULT_TIME_MAJ).numMaj(DEFAULT_NUM_MAJ);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TitreExecutoire createUpdatedEntity() {
        return new TitreExecutoire().userMaj(UPDATED_USER_MAJ).timeMaj(UPDATED_TIME_MAJ).numMaj(UPDATED_NUM_MAJ);
    }

    public static void deleteEntities(EntityManager em) {
        try {
            em.deleteAll(TitreExecutoire.class).block();
        } catch (Exception e) {
            // It can fail, if other entities are still referring this - it will be removed later.
        }
    }

    @BeforeEach
    void initTest() {
        titreExecutoire = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedTitreExecutoire != null) {
            titreExecutoireRepository.delete(insertedTitreExecutoire).block();
            insertedTitreExecutoire = null;
        }
        deleteEntities(em);
    }

    @Test
    void createTitreExecutoire() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TitreExecutoire
        TitreExecutoireDTO titreExecutoireDTO = titreExecutoireMapper.toDto(titreExecutoire);
        var returnedTitreExecutoireDTO = webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(titreExecutoireDTO))
            .exchange()
            .expectStatus()
            .isCreated()
            .expectBody(TitreExecutoireDTO.class)
            .returnResult()
            .getResponseBody();

        // Validate the TitreExecutoire in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedTitreExecutoire = titreExecutoireMapper.toEntity(returnedTitreExecutoireDTO);
        assertTitreExecutoireUpdatableFieldsEquals(returnedTitreExecutoire, getPersistedTitreExecutoire(returnedTitreExecutoire));

        insertedTitreExecutoire = returnedTitreExecutoire;
    }

    @Test
    void createTitreExecutoireWithExistingId() throws Exception {
        // Create the TitreExecutoire with an existing ID
        titreExecutoire.setId(1L);
        TitreExecutoireDTO titreExecutoireDTO = titreExecutoireMapper.toDto(titreExecutoire);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(titreExecutoireDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the TitreExecutoire in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    void getAllTitreExecutoires() {
        // Initialize the database
        insertedTitreExecutoire = titreExecutoireRepository.save(titreExecutoire).block();

        // Get all the titreExecutoireList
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
            .value(hasItem(titreExecutoire.getId().intValue()))
            .jsonPath("$.[*].userMaj")
            .value(hasItem(DEFAULT_USER_MAJ))
            .jsonPath("$.[*].timeMaj")
            .value(hasItem(DEFAULT_TIME_MAJ.format(LOCAL_DATE_TIME_FORMAT)))
            .jsonPath("$.[*].numMaj")
            .value(hasItem(DEFAULT_NUM_MAJ));
    }

    @Test
    void getTitreExecutoire() {
        // Initialize the database
        insertedTitreExecutoire = titreExecutoireRepository.save(titreExecutoire).block();

        // Get the titreExecutoire
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, titreExecutoire.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isOk()
            .expectHeader()
            .contentType(MediaType.APPLICATION_JSON)
            .expectBody()
            .jsonPath("$.id")
            .value(is(titreExecutoire.getId().intValue()))
            .jsonPath("$.userMaj")
            .value(is(DEFAULT_USER_MAJ))
            .jsonPath("$.timeMaj")
            .value(is(DEFAULT_TIME_MAJ.format(LOCAL_DATE_TIME_FORMAT)))
            .jsonPath("$.numMaj")
            .value(is(DEFAULT_NUM_MAJ));
    }

    @Test
    void getNonExistingTitreExecutoire() {
        // Get the titreExecutoire
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, Long.MAX_VALUE)
            .accept(MediaType.APPLICATION_PROBLEM_JSON)
            .exchange()
            .expectStatus()
            .isNotFound();
    }

    @Test
    void putExistingTitreExecutoire() throws Exception {
        // Initialize the database
        insertedTitreExecutoire = titreExecutoireRepository.save(titreExecutoire).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the titreExecutoire
        TitreExecutoire updatedTitreExecutoire = titreExecutoireRepository.findById(titreExecutoire.getId()).block();
        updatedTitreExecutoire.userMaj(UPDATED_USER_MAJ).timeMaj(UPDATED_TIME_MAJ).numMaj(UPDATED_NUM_MAJ);
        TitreExecutoireDTO titreExecutoireDTO = titreExecutoireMapper.toDto(updatedTitreExecutoire);

        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, titreExecutoireDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(titreExecutoireDTO))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the TitreExecutoire in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTitreExecutoireToMatchAllProperties(updatedTitreExecutoire);
    }

    @Test
    void putNonExistingTitreExecutoire() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        titreExecutoire.setId(longCount.incrementAndGet());

        // Create the TitreExecutoire
        TitreExecutoireDTO titreExecutoireDTO = titreExecutoireMapper.toDto(titreExecutoire);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, titreExecutoireDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(titreExecutoireDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the TitreExecutoire in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithIdMismatchTitreExecutoire() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        titreExecutoire.setId(longCount.incrementAndGet());

        // Create the TitreExecutoire
        TitreExecutoireDTO titreExecutoireDTO = titreExecutoireMapper.toDto(titreExecutoire);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(titreExecutoireDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the TitreExecutoire in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithMissingIdPathParamTitreExecutoire() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        titreExecutoire.setId(longCount.incrementAndGet());

        // Create the TitreExecutoire
        TitreExecutoireDTO titreExecutoireDTO = titreExecutoireMapper.toDto(titreExecutoire);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(titreExecutoireDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the TitreExecutoire in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void partialUpdateTitreExecutoireWithPatch() throws Exception {
        // Initialize the database
        insertedTitreExecutoire = titreExecutoireRepository.save(titreExecutoire).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the titreExecutoire using partial update
        TitreExecutoire partialUpdatedTitreExecutoire = new TitreExecutoire();
        partialUpdatedTitreExecutoire.setId(titreExecutoire.getId());

        partialUpdatedTitreExecutoire.userMaj(UPDATED_USER_MAJ).timeMaj(UPDATED_TIME_MAJ);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedTitreExecutoire.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedTitreExecutoire))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the TitreExecutoire in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTitreExecutoireUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTitreExecutoire, titreExecutoire),
            getPersistedTitreExecutoire(titreExecutoire)
        );
    }

    @Test
    void fullUpdateTitreExecutoireWithPatch() throws Exception {
        // Initialize the database
        insertedTitreExecutoire = titreExecutoireRepository.save(titreExecutoire).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the titreExecutoire using partial update
        TitreExecutoire partialUpdatedTitreExecutoire = new TitreExecutoire();
        partialUpdatedTitreExecutoire.setId(titreExecutoire.getId());

        partialUpdatedTitreExecutoire.userMaj(UPDATED_USER_MAJ).timeMaj(UPDATED_TIME_MAJ).numMaj(UPDATED_NUM_MAJ);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedTitreExecutoire.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedTitreExecutoire))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the TitreExecutoire in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTitreExecutoireUpdatableFieldsEquals(
            partialUpdatedTitreExecutoire,
            getPersistedTitreExecutoire(partialUpdatedTitreExecutoire)
        );
    }

    @Test
    void patchNonExistingTitreExecutoire() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        titreExecutoire.setId(longCount.incrementAndGet());

        // Create the TitreExecutoire
        TitreExecutoireDTO titreExecutoireDTO = titreExecutoireMapper.toDto(titreExecutoire);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, titreExecutoireDTO.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(titreExecutoireDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the TitreExecutoire in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithIdMismatchTitreExecutoire() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        titreExecutoire.setId(longCount.incrementAndGet());

        // Create the TitreExecutoire
        TitreExecutoireDTO titreExecutoireDTO = titreExecutoireMapper.toDto(titreExecutoire);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(titreExecutoireDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the TitreExecutoire in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithMissingIdPathParamTitreExecutoire() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        titreExecutoire.setId(longCount.incrementAndGet());

        // Create the TitreExecutoire
        TitreExecutoireDTO titreExecutoireDTO = titreExecutoireMapper.toDto(titreExecutoire);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(titreExecutoireDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the TitreExecutoire in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void deleteTitreExecutoire() {
        // Initialize the database
        insertedTitreExecutoire = titreExecutoireRepository.save(titreExecutoire).block();

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the titreExecutoire
        webTestClient
            .delete()
            .uri(ENTITY_API_URL_ID, titreExecutoire.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isNoContent();

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return titreExecutoireRepository.count().block();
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

    protected TitreExecutoire getPersistedTitreExecutoire(TitreExecutoire titreExecutoire) {
        return titreExecutoireRepository.findById(titreExecutoire.getId()).block();
    }

    protected void assertPersistedTitreExecutoireToMatchAllProperties(TitreExecutoire expectedTitreExecutoire) {
        // Test fails because reactive api returns an empty object instead of null
        // assertTitreExecutoireAllPropertiesEquals(expectedTitreExecutoire, getPersistedTitreExecutoire(expectedTitreExecutoire));
        assertTitreExecutoireUpdatableFieldsEquals(expectedTitreExecutoire, getPersistedTitreExecutoire(expectedTitreExecutoire));
    }

    protected void assertPersistedTitreExecutoireToMatchUpdatableProperties(TitreExecutoire expectedTitreExecutoire) {
        // Test fails because reactive api returns an empty object instead of null
        // assertTitreExecutoireAllUpdatablePropertiesEquals(expectedTitreExecutoire, getPersistedTitreExecutoire(expectedTitreExecutoire));
        assertTitreExecutoireUpdatableFieldsEquals(expectedTitreExecutoire, getPersistedTitreExecutoire(expectedTitreExecutoire));
    }
}
