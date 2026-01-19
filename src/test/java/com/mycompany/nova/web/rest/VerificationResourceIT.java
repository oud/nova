package com.mycompany.nova.web.rest;

import static com.mycompany.nova.domain.VerificationAsserts.*;
import static com.mycompany.nova.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.is;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.nova.IntegrationTest;
import com.mycompany.nova.domain.Verification;
import com.mycompany.nova.domain.enumeration.MotifVerif;
import com.mycompany.nova.repository.EntityManager;
import com.mycompany.nova.repository.VerificationRepository;
import com.mycompany.nova.service.dto.VerificationDTO;
import com.mycompany.nova.service.mapper.VerificationMapper;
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
 * Integration tests for the {@link VerificationResource} REST controller.
 */
@IntegrationTest
@AutoConfigureWebTestClient(timeout = IntegrationTest.DEFAULT_ENTITY_TIMEOUT)
@WithMockUser
class VerificationResourceIT {

    private static final DateTimeFormatter LOCAL_DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final MotifVerif DEFAULT_MOTIF = MotifVerif.A_VERIFIER;
    private static final MotifVerif UPDATED_MOTIF = MotifVerif.A_VERIFIER_RJT;

    private static final LocalDate DEFAULT_DATE_VERIF = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DATE_VERIF = LocalDate.now(ZoneId.systemDefault());

    private static final LocalDate DEFAULT_DATE_ELIGIBLE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DATE_ELIGIBLE = LocalDate.now(ZoneId.systemDefault());

    private static final Integer DEFAULT_SCORE_VERIF = 1;
    private static final Integer UPDATED_SCORE_VERIF = 2;

    private static final String DEFAULT_CODE_AGENT_VERIF = "AAAAAAAAAA";
    private static final String UPDATED_CODE_AGENT_VERIF = "BBBBBBBBBB";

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

    private static final String ENTITY_API_URL = "/api/verifications";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private VerificationRepository verificationRepository;

    @Autowired
    private VerificationMapper verificationMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private WebTestClient webTestClient;

    private Verification verification;

    private Verification insertedVerification;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Verification createEntity() {
        return new Verification()
            .motif(DEFAULT_MOTIF)
            .dateVerif(DEFAULT_DATE_VERIF)
            .dateEligible(DEFAULT_DATE_ELIGIBLE)
            .scoreVerif(DEFAULT_SCORE_VERIF)
            .codeAgentVerif(DEFAULT_CODE_AGENT_VERIF)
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
    public static Verification createUpdatedEntity() {
        return new Verification()
            .motif(UPDATED_MOTIF)
            .dateVerif(UPDATED_DATE_VERIF)
            .dateEligible(UPDATED_DATE_ELIGIBLE)
            .scoreVerif(UPDATED_SCORE_VERIF)
            .codeAgentVerif(UPDATED_CODE_AGENT_VERIF)
            .cdAgent(UPDATED_CD_AGENT)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);
    }

    public static void deleteEntities(EntityManager em) {
        try {
            em.deleteAll(Verification.class).block();
        } catch (Exception e) {
            // It can fail, if other entities are still referring this - it will be removed later.
        }
    }

    @BeforeEach
    void initTest() {
        verification = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedVerification != null) {
            verificationRepository.delete(insertedVerification).block();
            insertedVerification = null;
        }
        deleteEntities(em);
    }

    @Test
    void createVerification() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Verification
        VerificationDTO verificationDTO = verificationMapper.toDto(verification);
        var returnedVerificationDTO = webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(verificationDTO))
            .exchange()
            .expectStatus()
            .isCreated()
            .expectBody(VerificationDTO.class)
            .returnResult()
            .getResponseBody();

        // Validate the Verification in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedVerification = verificationMapper.toEntity(returnedVerificationDTO);
        assertVerificationUpdatableFieldsEquals(returnedVerification, getPersistedVerification(returnedVerification));

        insertedVerification = returnedVerification;
    }

    @Test
    void createVerificationWithExistingId() throws Exception {
        // Create the Verification with an existing ID
        verification.setId(1L);
        VerificationDTO verificationDTO = verificationMapper.toDto(verification);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(verificationDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Verification in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    void getAllVerifications() {
        // Initialize the database
        insertedVerification = verificationRepository.save(verification).block();

        // Get all the verificationList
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
            .value(hasItem(verification.getId().intValue()))
            .jsonPath("$.[*].motif")
            .value(hasItem(DEFAULT_MOTIF.toString()))
            .jsonPath("$.[*].dateVerif")
            .value(hasItem(DEFAULT_DATE_VERIF.toString()))
            .jsonPath("$.[*].dateEligible")
            .value(hasItem(DEFAULT_DATE_ELIGIBLE.toString()))
            .jsonPath("$.[*].scoreVerif")
            .value(hasItem(DEFAULT_SCORE_VERIF))
            .jsonPath("$.[*].codeAgentVerif")
            .value(hasItem(DEFAULT_CODE_AGENT_VERIF))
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
    void getVerification() {
        // Initialize the database
        insertedVerification = verificationRepository.save(verification).block();

        // Get the verification
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, verification.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isOk()
            .expectHeader()
            .contentType(MediaType.APPLICATION_JSON)
            .expectBody()
            .jsonPath("$.id")
            .value(is(verification.getId().intValue()))
            .jsonPath("$.motif")
            .value(is(DEFAULT_MOTIF.toString()))
            .jsonPath("$.dateVerif")
            .value(is(DEFAULT_DATE_VERIF.toString()))
            .jsonPath("$.dateEligible")
            .value(is(DEFAULT_DATE_ELIGIBLE.toString()))
            .jsonPath("$.scoreVerif")
            .value(is(DEFAULT_SCORE_VERIF))
            .jsonPath("$.codeAgentVerif")
            .value(is(DEFAULT_CODE_AGENT_VERIF))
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
    void getNonExistingVerification() {
        // Get the verification
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, Long.MAX_VALUE)
            .accept(MediaType.APPLICATION_PROBLEM_JSON)
            .exchange()
            .expectStatus()
            .isNotFound();
    }

    @Test
    void putExistingVerification() throws Exception {
        // Initialize the database
        insertedVerification = verificationRepository.save(verification).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the verification
        Verification updatedVerification = verificationRepository.findById(verification.getId()).block();
        updatedVerification
            .motif(UPDATED_MOTIF)
            .dateVerif(UPDATED_DATE_VERIF)
            .dateEligible(UPDATED_DATE_ELIGIBLE)
            .scoreVerif(UPDATED_SCORE_VERIF)
            .codeAgentVerif(UPDATED_CODE_AGENT_VERIF)
            .cdAgent(UPDATED_CD_AGENT)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);
        VerificationDTO verificationDTO = verificationMapper.toDto(updatedVerification);

        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, verificationDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(verificationDTO))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the Verification in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedVerificationToMatchAllProperties(updatedVerification);
    }

    @Test
    void putNonExistingVerification() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        verification.setId(longCount.incrementAndGet());

        // Create the Verification
        VerificationDTO verificationDTO = verificationMapper.toDto(verification);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, verificationDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(verificationDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Verification in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithIdMismatchVerification() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        verification.setId(longCount.incrementAndGet());

        // Create the Verification
        VerificationDTO verificationDTO = verificationMapper.toDto(verification);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(verificationDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Verification in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithMissingIdPathParamVerification() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        verification.setId(longCount.incrementAndGet());

        // Create the Verification
        VerificationDTO verificationDTO = verificationMapper.toDto(verification);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(verificationDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the Verification in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void partialUpdateVerificationWithPatch() throws Exception {
        // Initialize the database
        insertedVerification = verificationRepository.save(verification).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the verification using partial update
        Verification partialUpdatedVerification = new Verification();
        partialUpdatedVerification.setId(verification.getId());

        partialUpdatedVerification
            .motif(UPDATED_MOTIF)
            .codeAgentVerif(UPDATED_CODE_AGENT_VERIF)
            .cdAgent(UPDATED_CD_AGENT)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedVerification.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedVerification))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the Verification in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertVerificationUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedVerification, verification),
            getPersistedVerification(verification)
        );
    }

    @Test
    void fullUpdateVerificationWithPatch() throws Exception {
        // Initialize the database
        insertedVerification = verificationRepository.save(verification).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the verification using partial update
        Verification partialUpdatedVerification = new Verification();
        partialUpdatedVerification.setId(verification.getId());

        partialUpdatedVerification
            .motif(UPDATED_MOTIF)
            .dateVerif(UPDATED_DATE_VERIF)
            .dateEligible(UPDATED_DATE_ELIGIBLE)
            .scoreVerif(UPDATED_SCORE_VERIF)
            .codeAgentVerif(UPDATED_CODE_AGENT_VERIF)
            .cdAgent(UPDATED_CD_AGENT)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedVerification.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedVerification))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the Verification in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertVerificationUpdatableFieldsEquals(partialUpdatedVerification, getPersistedVerification(partialUpdatedVerification));
    }

    @Test
    void patchNonExistingVerification() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        verification.setId(longCount.incrementAndGet());

        // Create the Verification
        VerificationDTO verificationDTO = verificationMapper.toDto(verification);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, verificationDTO.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(verificationDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Verification in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithIdMismatchVerification() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        verification.setId(longCount.incrementAndGet());

        // Create the Verification
        VerificationDTO verificationDTO = verificationMapper.toDto(verification);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(verificationDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Verification in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithMissingIdPathParamVerification() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        verification.setId(longCount.incrementAndGet());

        // Create the Verification
        VerificationDTO verificationDTO = verificationMapper.toDto(verification);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(verificationDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the Verification in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void deleteVerification() {
        // Initialize the database
        insertedVerification = verificationRepository.save(verification).block();

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the verification
        webTestClient
            .delete()
            .uri(ENTITY_API_URL_ID, verification.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isNoContent();

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return verificationRepository.count().block();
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

    protected Verification getPersistedVerification(Verification verification) {
        return verificationRepository.findById(verification.getId()).block();
    }

    protected void assertPersistedVerificationToMatchAllProperties(Verification expectedVerification) {
        // Test fails because reactive api returns an empty object instead of null
        // assertVerificationAllPropertiesEquals(expectedVerification, getPersistedVerification(expectedVerification));
        assertVerificationUpdatableFieldsEquals(expectedVerification, getPersistedVerification(expectedVerification));
    }

    protected void assertPersistedVerificationToMatchUpdatableProperties(Verification expectedVerification) {
        // Test fails because reactive api returns an empty object instead of null
        // assertVerificationAllUpdatablePropertiesEquals(expectedVerification, getPersistedVerification(expectedVerification));
        assertVerificationUpdatableFieldsEquals(expectedVerification, getPersistedVerification(expectedVerification));
    }
}
