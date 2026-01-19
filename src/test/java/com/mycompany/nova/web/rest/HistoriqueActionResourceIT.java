package com.mycompany.nova.web.rest;

import static com.mycompany.nova.domain.HistoriqueActionAsserts.*;
import static com.mycompany.nova.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.is;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.nova.IntegrationTest;
import com.mycompany.nova.domain.HistoriqueAction;
import com.mycompany.nova.domain.enumeration.OrigineAction;
import com.mycompany.nova.repository.EntityManager;
import com.mycompany.nova.repository.HistoriqueActionRepository;
import com.mycompany.nova.service.dto.HistoriqueActionDTO;
import com.mycompany.nova.service.mapper.HistoriqueActionMapper;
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
 * Integration tests for the {@link HistoriqueActionResource} REST controller.
 */
@IntegrationTest
@AutoConfigureWebTestClient(timeout = IntegrationTest.DEFAULT_ENTITY_TIMEOUT)
@WithMockUser
class HistoriqueActionResourceIT {

    private static final DateTimeFormatter LOCAL_DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final String DEFAULT_CODE_ORGA = "AAAAAAAAAA";
    private static final String UPDATED_CODE_ORGA = "BBBBBBBBBB";

    private static final String DEFAULT_LIBELLE = "AAAAAAAAAA";
    private static final String UPDATED_LIBELLE = "BBBBBBBBBB";

    private static final String DEFAULT_DETAIL = "AAAAAAAAAA";
    private static final String UPDATED_DETAIL = "BBBBBBBBBB";

    private static final String DEFAULT_VALEUR_AV = "AAAAAAAAAA";
    private static final String UPDATED_VALEUR_AV = "BBBBBBBBBB";

    private static final String DEFAULT_VALEUR_AP = "AAAAAAAAAA";
    private static final String UPDATED_VALEUR_AP = "BBBBBBBBBB";

    private static final LocalTime DEFAULT_DATE = LocalTime.NOON;
    private static final LocalTime UPDATED_DATE = LocalTime.MAX.withNano(0);

    private static final OrigineAction DEFAULT_ORIGINE = OrigineAction.REC;
    private static final OrigineAction UPDATED_ORIGINE = OrigineAction.EUA;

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

    private static final String ENTITY_API_URL = "/api/historique-actions";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private HistoriqueActionRepository historiqueActionRepository;

    @Autowired
    private HistoriqueActionMapper historiqueActionMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private WebTestClient webTestClient;

    private HistoriqueAction historiqueAction;

    private HistoriqueAction insertedHistoriqueAction;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static HistoriqueAction createEntity() {
        return new HistoriqueAction()
            .codeOrga(DEFAULT_CODE_ORGA)
            .libelle(DEFAULT_LIBELLE)
            .detail(DEFAULT_DETAIL)
            .valeurAv(DEFAULT_VALEUR_AV)
            .valeurAp(DEFAULT_VALEUR_AP)
            .date(DEFAULT_DATE)
            .origine(DEFAULT_ORIGINE)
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
    public static HistoriqueAction createUpdatedEntity() {
        return new HistoriqueAction()
            .codeOrga(UPDATED_CODE_ORGA)
            .libelle(UPDATED_LIBELLE)
            .detail(UPDATED_DETAIL)
            .valeurAv(UPDATED_VALEUR_AV)
            .valeurAp(UPDATED_VALEUR_AP)
            .date(UPDATED_DATE)
            .origine(UPDATED_ORIGINE)
            .cdAgent(UPDATED_CD_AGENT)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);
    }

    public static void deleteEntities(EntityManager em) {
        try {
            em.deleteAll(HistoriqueAction.class).block();
        } catch (Exception e) {
            // It can fail, if other entities are still referring this - it will be removed later.
        }
    }

    @BeforeEach
    void initTest() {
        historiqueAction = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedHistoriqueAction != null) {
            historiqueActionRepository.delete(insertedHistoriqueAction).block();
            insertedHistoriqueAction = null;
        }
        deleteEntities(em);
    }

    @Test
    void createHistoriqueAction() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the HistoriqueAction
        HistoriqueActionDTO historiqueActionDTO = historiqueActionMapper.toDto(historiqueAction);
        var returnedHistoriqueActionDTO = webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(historiqueActionDTO))
            .exchange()
            .expectStatus()
            .isCreated()
            .expectBody(HistoriqueActionDTO.class)
            .returnResult()
            .getResponseBody();

        // Validate the HistoriqueAction in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedHistoriqueAction = historiqueActionMapper.toEntity(returnedHistoriqueActionDTO);
        assertHistoriqueActionUpdatableFieldsEquals(returnedHistoriqueAction, getPersistedHistoriqueAction(returnedHistoriqueAction));

        insertedHistoriqueAction = returnedHistoriqueAction;
    }

    @Test
    void createHistoriqueActionWithExistingId() throws Exception {
        // Create the HistoriqueAction with an existing ID
        historiqueAction.setId(1L);
        HistoriqueActionDTO historiqueActionDTO = historiqueActionMapper.toDto(historiqueAction);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(historiqueActionDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the HistoriqueAction in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    void getAllHistoriqueActions() {
        // Initialize the database
        insertedHistoriqueAction = historiqueActionRepository.save(historiqueAction).block();

        // Get all the historiqueActionList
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
            .value(hasItem(historiqueAction.getId().intValue()))
            .jsonPath("$.[*].codeOrga")
            .value(hasItem(DEFAULT_CODE_ORGA))
            .jsonPath("$.[*].libelle")
            .value(hasItem(DEFAULT_LIBELLE))
            .jsonPath("$.[*].detail")
            .value(hasItem(DEFAULT_DETAIL))
            .jsonPath("$.[*].valeurAv")
            .value(hasItem(DEFAULT_VALEUR_AV))
            .jsonPath("$.[*].valeurAp")
            .value(hasItem(DEFAULT_VALEUR_AP))
            .jsonPath("$.[*].date")
            .value(hasItem(DEFAULT_DATE.format(LOCAL_DATE_TIME_FORMAT)))
            .jsonPath("$.[*].origine")
            .value(hasItem(DEFAULT_ORIGINE.toString()))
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
    void getHistoriqueAction() {
        // Initialize the database
        insertedHistoriqueAction = historiqueActionRepository.save(historiqueAction).block();

        // Get the historiqueAction
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, historiqueAction.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isOk()
            .expectHeader()
            .contentType(MediaType.APPLICATION_JSON)
            .expectBody()
            .jsonPath("$.id")
            .value(is(historiqueAction.getId().intValue()))
            .jsonPath("$.codeOrga")
            .value(is(DEFAULT_CODE_ORGA))
            .jsonPath("$.libelle")
            .value(is(DEFAULT_LIBELLE))
            .jsonPath("$.detail")
            .value(is(DEFAULT_DETAIL))
            .jsonPath("$.valeurAv")
            .value(is(DEFAULT_VALEUR_AV))
            .jsonPath("$.valeurAp")
            .value(is(DEFAULT_VALEUR_AP))
            .jsonPath("$.date")
            .value(is(DEFAULT_DATE.format(LOCAL_DATE_TIME_FORMAT)))
            .jsonPath("$.origine")
            .value(is(DEFAULT_ORIGINE.toString()))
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
    void getNonExistingHistoriqueAction() {
        // Get the historiqueAction
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, Long.MAX_VALUE)
            .accept(MediaType.APPLICATION_PROBLEM_JSON)
            .exchange()
            .expectStatus()
            .isNotFound();
    }

    @Test
    void putExistingHistoriqueAction() throws Exception {
        // Initialize the database
        insertedHistoriqueAction = historiqueActionRepository.save(historiqueAction).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the historiqueAction
        HistoriqueAction updatedHistoriqueAction = historiqueActionRepository.findById(historiqueAction.getId()).block();
        updatedHistoriqueAction
            .codeOrga(UPDATED_CODE_ORGA)
            .libelle(UPDATED_LIBELLE)
            .detail(UPDATED_DETAIL)
            .valeurAv(UPDATED_VALEUR_AV)
            .valeurAp(UPDATED_VALEUR_AP)
            .date(UPDATED_DATE)
            .origine(UPDATED_ORIGINE)
            .cdAgent(UPDATED_CD_AGENT)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);
        HistoriqueActionDTO historiqueActionDTO = historiqueActionMapper.toDto(updatedHistoriqueAction);

        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, historiqueActionDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(historiqueActionDTO))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the HistoriqueAction in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedHistoriqueActionToMatchAllProperties(updatedHistoriqueAction);
    }

    @Test
    void putNonExistingHistoriqueAction() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        historiqueAction.setId(longCount.incrementAndGet());

        // Create the HistoriqueAction
        HistoriqueActionDTO historiqueActionDTO = historiqueActionMapper.toDto(historiqueAction);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, historiqueActionDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(historiqueActionDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the HistoriqueAction in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithIdMismatchHistoriqueAction() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        historiqueAction.setId(longCount.incrementAndGet());

        // Create the HistoriqueAction
        HistoriqueActionDTO historiqueActionDTO = historiqueActionMapper.toDto(historiqueAction);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(historiqueActionDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the HistoriqueAction in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithMissingIdPathParamHistoriqueAction() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        historiqueAction.setId(longCount.incrementAndGet());

        // Create the HistoriqueAction
        HistoriqueActionDTO historiqueActionDTO = historiqueActionMapper.toDto(historiqueAction);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(historiqueActionDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the HistoriqueAction in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void partialUpdateHistoriqueActionWithPatch() throws Exception {
        // Initialize the database
        insertedHistoriqueAction = historiqueActionRepository.save(historiqueAction).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the historiqueAction using partial update
        HistoriqueAction partialUpdatedHistoriqueAction = new HistoriqueAction();
        partialUpdatedHistoriqueAction.setId(historiqueAction.getId());

        partialUpdatedHistoriqueAction
            .libelle(UPDATED_LIBELLE)
            .origine(UPDATED_ORIGINE)
            .userCreation(UPDATED_USER_CREATION)
            .numMaj(UPDATED_NUM_MAJ);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedHistoriqueAction.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedHistoriqueAction))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the HistoriqueAction in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertHistoriqueActionUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedHistoriqueAction, historiqueAction),
            getPersistedHistoriqueAction(historiqueAction)
        );
    }

    @Test
    void fullUpdateHistoriqueActionWithPatch() throws Exception {
        // Initialize the database
        insertedHistoriqueAction = historiqueActionRepository.save(historiqueAction).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the historiqueAction using partial update
        HistoriqueAction partialUpdatedHistoriqueAction = new HistoriqueAction();
        partialUpdatedHistoriqueAction.setId(historiqueAction.getId());

        partialUpdatedHistoriqueAction
            .codeOrga(UPDATED_CODE_ORGA)
            .libelle(UPDATED_LIBELLE)
            .detail(UPDATED_DETAIL)
            .valeurAv(UPDATED_VALEUR_AV)
            .valeurAp(UPDATED_VALEUR_AP)
            .date(UPDATED_DATE)
            .origine(UPDATED_ORIGINE)
            .cdAgent(UPDATED_CD_AGENT)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedHistoriqueAction.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedHistoriqueAction))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the HistoriqueAction in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertHistoriqueActionUpdatableFieldsEquals(
            partialUpdatedHistoriqueAction,
            getPersistedHistoriqueAction(partialUpdatedHistoriqueAction)
        );
    }

    @Test
    void patchNonExistingHistoriqueAction() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        historiqueAction.setId(longCount.incrementAndGet());

        // Create the HistoriqueAction
        HistoriqueActionDTO historiqueActionDTO = historiqueActionMapper.toDto(historiqueAction);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, historiqueActionDTO.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(historiqueActionDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the HistoriqueAction in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithIdMismatchHistoriqueAction() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        historiqueAction.setId(longCount.incrementAndGet());

        // Create the HistoriqueAction
        HistoriqueActionDTO historiqueActionDTO = historiqueActionMapper.toDto(historiqueAction);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(historiqueActionDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the HistoriqueAction in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithMissingIdPathParamHistoriqueAction() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        historiqueAction.setId(longCount.incrementAndGet());

        // Create the HistoriqueAction
        HistoriqueActionDTO historiqueActionDTO = historiqueActionMapper.toDto(historiqueAction);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(historiqueActionDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the HistoriqueAction in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void deleteHistoriqueAction() {
        // Initialize the database
        insertedHistoriqueAction = historiqueActionRepository.save(historiqueAction).block();

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the historiqueAction
        webTestClient
            .delete()
            .uri(ENTITY_API_URL_ID, historiqueAction.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isNoContent();

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return historiqueActionRepository.count().block();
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

    protected HistoriqueAction getPersistedHistoriqueAction(HistoriqueAction historiqueAction) {
        return historiqueActionRepository.findById(historiqueAction.getId()).block();
    }

    protected void assertPersistedHistoriqueActionToMatchAllProperties(HistoriqueAction expectedHistoriqueAction) {
        // Test fails because reactive api returns an empty object instead of null
        // assertHistoriqueActionAllPropertiesEquals(expectedHistoriqueAction, getPersistedHistoriqueAction(expectedHistoriqueAction));
        assertHistoriqueActionUpdatableFieldsEquals(expectedHistoriqueAction, getPersistedHistoriqueAction(expectedHistoriqueAction));
    }

    protected void assertPersistedHistoriqueActionToMatchUpdatableProperties(HistoriqueAction expectedHistoriqueAction) {
        // Test fails because reactive api returns an empty object instead of null
        // assertHistoriqueActionAllUpdatablePropertiesEquals(expectedHistoriqueAction, getPersistedHistoriqueAction(expectedHistoriqueAction));
        assertHistoriqueActionUpdatableFieldsEquals(expectedHistoriqueAction, getPersistedHistoriqueAction(expectedHistoriqueAction));
    }
}
