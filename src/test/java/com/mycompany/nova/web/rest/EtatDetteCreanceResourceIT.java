package com.mycompany.nova.web.rest;

import static com.mycompany.nova.domain.EtatDetteCreanceAsserts.*;
import static com.mycompany.nova.web.rest.TestUtil.createUpdateProxyForBean;
import static com.mycompany.nova.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.is;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.nova.IntegrationTest;
import com.mycompany.nova.domain.EtatDetteCreance;
import com.mycompany.nova.domain.enumeration.TypeCreance;
import com.mycompany.nova.repository.EntityManager;
import com.mycompany.nova.repository.EtatDetteCreanceRepository;
import com.mycompany.nova.service.dto.EtatDetteCreanceDTO;
import com.mycompany.nova.service.mapper.EtatDetteCreanceMapper;
import java.math.BigDecimal;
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
 * Integration tests for the {@link EtatDetteCreanceResource} REST controller.
 */
@IntegrationTest
@AutoConfigureWebTestClient(timeout = IntegrationTest.DEFAULT_ENTITY_TIMEOUT)
@WithMockUser
class EtatDetteCreanceResourceIT {

    private static final DateTimeFormatter LOCAL_DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final TypeCreance DEFAULT_TYPE_CREANCE = TypeCreance.RTC;
    private static final TypeCreance UPDATED_TYPE_CREANCE = TypeCreance.ITC;

    private static final BigDecimal DEFAULT_MONTANT_RECOUVRE_INITIAL = new BigDecimal(1);
    private static final BigDecimal UPDATED_MONTANT_RECOUVRE_INITIAL = new BigDecimal(2);

    private static final String DEFAULT_USER_CREATION = "AAAAAAAAAA";
    private static final String UPDATED_USER_CREATION = "BBBBBBBBBB";

    private static final LocalTime DEFAULT_TIME_CREATION = LocalTime.NOON;
    private static final LocalTime UPDATED_TIME_CREATION = LocalTime.MAX.withNano(0);

    private static final String ENTITY_API_URL = "/api/etat-dette-creances";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private EtatDetteCreanceRepository etatDetteCreanceRepository;

    @Autowired
    private EtatDetteCreanceMapper etatDetteCreanceMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private WebTestClient webTestClient;

    private EtatDetteCreance etatDetteCreance;

    private EtatDetteCreance insertedEtatDetteCreance;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EtatDetteCreance createEntity() {
        return new EtatDetteCreance()
            .typeCreance(DEFAULT_TYPE_CREANCE)
            .montantRecouvreInitial(DEFAULT_MONTANT_RECOUVRE_INITIAL)
            .userCreation(DEFAULT_USER_CREATION)
            .timeCreation(DEFAULT_TIME_CREATION);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EtatDetteCreance createUpdatedEntity() {
        return new EtatDetteCreance()
            .typeCreance(UPDATED_TYPE_CREANCE)
            .montantRecouvreInitial(UPDATED_MONTANT_RECOUVRE_INITIAL)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION);
    }

    public static void deleteEntities(EntityManager em) {
        try {
            em.deleteAll(EtatDetteCreance.class).block();
        } catch (Exception e) {
            // It can fail, if other entities are still referring this - it will be removed later.
        }
    }

    @BeforeEach
    void initTest() {
        etatDetteCreance = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedEtatDetteCreance != null) {
            etatDetteCreanceRepository.delete(insertedEtatDetteCreance).block();
            insertedEtatDetteCreance = null;
        }
        deleteEntities(em);
    }

    @Test
    void createEtatDetteCreance() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the EtatDetteCreance
        EtatDetteCreanceDTO etatDetteCreanceDTO = etatDetteCreanceMapper.toDto(etatDetteCreance);
        var returnedEtatDetteCreanceDTO = webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(etatDetteCreanceDTO))
            .exchange()
            .expectStatus()
            .isCreated()
            .expectBody(EtatDetteCreanceDTO.class)
            .returnResult()
            .getResponseBody();

        // Validate the EtatDetteCreance in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedEtatDetteCreance = etatDetteCreanceMapper.toEntity(returnedEtatDetteCreanceDTO);
        assertEtatDetteCreanceUpdatableFieldsEquals(returnedEtatDetteCreance, getPersistedEtatDetteCreance(returnedEtatDetteCreance));

        insertedEtatDetteCreance = returnedEtatDetteCreance;
    }

    @Test
    void createEtatDetteCreanceWithExistingId() throws Exception {
        // Create the EtatDetteCreance with an existing ID
        etatDetteCreance.setId(1L);
        EtatDetteCreanceDTO etatDetteCreanceDTO = etatDetteCreanceMapper.toDto(etatDetteCreance);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(etatDetteCreanceDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the EtatDetteCreance in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    void getAllEtatDetteCreances() {
        // Initialize the database
        insertedEtatDetteCreance = etatDetteCreanceRepository.save(etatDetteCreance).block();

        // Get all the etatDetteCreanceList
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
            .value(hasItem(etatDetteCreance.getId().intValue()))
            .jsonPath("$.[*].typeCreance")
            .value(hasItem(DEFAULT_TYPE_CREANCE.toString()))
            .jsonPath("$.[*].montantRecouvreInitial")
            .value(hasItem(sameNumber(DEFAULT_MONTANT_RECOUVRE_INITIAL)))
            .jsonPath("$.[*].userCreation")
            .value(hasItem(DEFAULT_USER_CREATION))
            .jsonPath("$.[*].timeCreation")
            .value(hasItem(DEFAULT_TIME_CREATION.format(LOCAL_DATE_TIME_FORMAT)));
    }

    @Test
    void getEtatDetteCreance() {
        // Initialize the database
        insertedEtatDetteCreance = etatDetteCreanceRepository.save(etatDetteCreance).block();

        // Get the etatDetteCreance
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, etatDetteCreance.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isOk()
            .expectHeader()
            .contentType(MediaType.APPLICATION_JSON)
            .expectBody()
            .jsonPath("$.id")
            .value(is(etatDetteCreance.getId().intValue()))
            .jsonPath("$.typeCreance")
            .value(is(DEFAULT_TYPE_CREANCE.toString()))
            .jsonPath("$.montantRecouvreInitial")
            .value(is(sameNumber(DEFAULT_MONTANT_RECOUVRE_INITIAL)))
            .jsonPath("$.userCreation")
            .value(is(DEFAULT_USER_CREATION))
            .jsonPath("$.timeCreation")
            .value(is(DEFAULT_TIME_CREATION.format(LOCAL_DATE_TIME_FORMAT)));
    }

    @Test
    void getNonExistingEtatDetteCreance() {
        // Get the etatDetteCreance
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, Long.MAX_VALUE)
            .accept(MediaType.APPLICATION_PROBLEM_JSON)
            .exchange()
            .expectStatus()
            .isNotFound();
    }

    @Test
    void putExistingEtatDetteCreance() throws Exception {
        // Initialize the database
        insertedEtatDetteCreance = etatDetteCreanceRepository.save(etatDetteCreance).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the etatDetteCreance
        EtatDetteCreance updatedEtatDetteCreance = etatDetteCreanceRepository.findById(etatDetteCreance.getId()).block();
        updatedEtatDetteCreance
            .typeCreance(UPDATED_TYPE_CREANCE)
            .montantRecouvreInitial(UPDATED_MONTANT_RECOUVRE_INITIAL)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION);
        EtatDetteCreanceDTO etatDetteCreanceDTO = etatDetteCreanceMapper.toDto(updatedEtatDetteCreance);

        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, etatDetteCreanceDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(etatDetteCreanceDTO))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the EtatDetteCreance in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedEtatDetteCreanceToMatchAllProperties(updatedEtatDetteCreance);
    }

    @Test
    void putNonExistingEtatDetteCreance() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        etatDetteCreance.setId(longCount.incrementAndGet());

        // Create the EtatDetteCreance
        EtatDetteCreanceDTO etatDetteCreanceDTO = etatDetteCreanceMapper.toDto(etatDetteCreance);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, etatDetteCreanceDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(etatDetteCreanceDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the EtatDetteCreance in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithIdMismatchEtatDetteCreance() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        etatDetteCreance.setId(longCount.incrementAndGet());

        // Create the EtatDetteCreance
        EtatDetteCreanceDTO etatDetteCreanceDTO = etatDetteCreanceMapper.toDto(etatDetteCreance);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(etatDetteCreanceDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the EtatDetteCreance in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithMissingIdPathParamEtatDetteCreance() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        etatDetteCreance.setId(longCount.incrementAndGet());

        // Create the EtatDetteCreance
        EtatDetteCreanceDTO etatDetteCreanceDTO = etatDetteCreanceMapper.toDto(etatDetteCreance);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(etatDetteCreanceDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the EtatDetteCreance in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void partialUpdateEtatDetteCreanceWithPatch() throws Exception {
        // Initialize the database
        insertedEtatDetteCreance = etatDetteCreanceRepository.save(etatDetteCreance).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the etatDetteCreance using partial update
        EtatDetteCreance partialUpdatedEtatDetteCreance = new EtatDetteCreance();
        partialUpdatedEtatDetteCreance.setId(etatDetteCreance.getId());

        partialUpdatedEtatDetteCreance.montantRecouvreInitial(UPDATED_MONTANT_RECOUVRE_INITIAL).timeCreation(UPDATED_TIME_CREATION);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedEtatDetteCreance.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedEtatDetteCreance))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the EtatDetteCreance in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEtatDetteCreanceUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedEtatDetteCreance, etatDetteCreance),
            getPersistedEtatDetteCreance(etatDetteCreance)
        );
    }

    @Test
    void fullUpdateEtatDetteCreanceWithPatch() throws Exception {
        // Initialize the database
        insertedEtatDetteCreance = etatDetteCreanceRepository.save(etatDetteCreance).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the etatDetteCreance using partial update
        EtatDetteCreance partialUpdatedEtatDetteCreance = new EtatDetteCreance();
        partialUpdatedEtatDetteCreance.setId(etatDetteCreance.getId());

        partialUpdatedEtatDetteCreance
            .typeCreance(UPDATED_TYPE_CREANCE)
            .montantRecouvreInitial(UPDATED_MONTANT_RECOUVRE_INITIAL)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedEtatDetteCreance.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedEtatDetteCreance))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the EtatDetteCreance in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEtatDetteCreanceUpdatableFieldsEquals(
            partialUpdatedEtatDetteCreance,
            getPersistedEtatDetteCreance(partialUpdatedEtatDetteCreance)
        );
    }

    @Test
    void patchNonExistingEtatDetteCreance() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        etatDetteCreance.setId(longCount.incrementAndGet());

        // Create the EtatDetteCreance
        EtatDetteCreanceDTO etatDetteCreanceDTO = etatDetteCreanceMapper.toDto(etatDetteCreance);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, etatDetteCreanceDTO.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(etatDetteCreanceDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the EtatDetteCreance in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithIdMismatchEtatDetteCreance() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        etatDetteCreance.setId(longCount.incrementAndGet());

        // Create the EtatDetteCreance
        EtatDetteCreanceDTO etatDetteCreanceDTO = etatDetteCreanceMapper.toDto(etatDetteCreance);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(etatDetteCreanceDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the EtatDetteCreance in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithMissingIdPathParamEtatDetteCreance() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        etatDetteCreance.setId(longCount.incrementAndGet());

        // Create the EtatDetteCreance
        EtatDetteCreanceDTO etatDetteCreanceDTO = etatDetteCreanceMapper.toDto(etatDetteCreance);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(etatDetteCreanceDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the EtatDetteCreance in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void deleteEtatDetteCreance() {
        // Initialize the database
        insertedEtatDetteCreance = etatDetteCreanceRepository.save(etatDetteCreance).block();

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the etatDetteCreance
        webTestClient
            .delete()
            .uri(ENTITY_API_URL_ID, etatDetteCreance.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isNoContent();

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return etatDetteCreanceRepository.count().block();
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

    protected EtatDetteCreance getPersistedEtatDetteCreance(EtatDetteCreance etatDetteCreance) {
        return etatDetteCreanceRepository.findById(etatDetteCreance.getId()).block();
    }

    protected void assertPersistedEtatDetteCreanceToMatchAllProperties(EtatDetteCreance expectedEtatDetteCreance) {
        // Test fails because reactive api returns an empty object instead of null
        // assertEtatDetteCreanceAllPropertiesEquals(expectedEtatDetteCreance, getPersistedEtatDetteCreance(expectedEtatDetteCreance));
        assertEtatDetteCreanceUpdatableFieldsEquals(expectedEtatDetteCreance, getPersistedEtatDetteCreance(expectedEtatDetteCreance));
    }

    protected void assertPersistedEtatDetteCreanceToMatchUpdatableProperties(EtatDetteCreance expectedEtatDetteCreance) {
        // Test fails because reactive api returns an empty object instead of null
        // assertEtatDetteCreanceAllUpdatablePropertiesEquals(expectedEtatDetteCreance, getPersistedEtatDetteCreance(expectedEtatDetteCreance));
        assertEtatDetteCreanceUpdatableFieldsEquals(expectedEtatDetteCreance, getPersistedEtatDetteCreance(expectedEtatDetteCreance));
    }
}
