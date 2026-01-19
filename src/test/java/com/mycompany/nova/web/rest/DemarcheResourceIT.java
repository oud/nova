package com.mycompany.nova.web.rest;

import static com.mycompany.nova.domain.DemarcheAsserts.*;
import static com.mycompany.nova.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.is;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.nova.IntegrationTest;
import com.mycompany.nova.domain.Demarche;
import com.mycompany.nova.domain.enumeration.DemarcheStatut;
import com.mycompany.nova.domain.enumeration.OrigineDemarche;
import com.mycompany.nova.repository.DemarcheRepository;
import com.mycompany.nova.repository.EntityManager;
import com.mycompany.nova.service.dto.DemarcheDTO;
import com.mycompany.nova.service.mapper.DemarcheMapper;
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
 * Integration tests for the {@link DemarcheResource} REST controller.
 */
@IntegrationTest
@AutoConfigureWebTestClient(timeout = IntegrationTest.DEFAULT_ENTITY_TIMEOUT)
@WithMockUser
class DemarcheResourceIT {

    private static final DateTimeFormatter LOCAL_DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final LocalDate DEFAULT_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DATE = LocalDate.now(ZoneId.systemDefault());

    private static final String DEFAULT_NUMERO = "AAAAAAAAAA";
    private static final String UPDATED_NUMERO = "BBBBBBBBBB";

    private static final OrigineDemarche DEFAULT_ORIGINE = OrigineDemarche.DEFAILLANCE;
    private static final OrigineDemarche UPDATED_ORIGINE = OrigineDemarche.ARRIERE;

    private static final DemarcheStatut DEFAULT_STATUT = DemarcheStatut.INITIAL;
    private static final DemarcheStatut UPDATED_STATUT = DemarcheStatut.EN_ATTENTE;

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

    private static final String ENTITY_API_URL = "/api/demarches";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private DemarcheRepository demarcheRepository;

    @Autowired
    private DemarcheMapper demarcheMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private WebTestClient webTestClient;

    private Demarche demarche;

    private Demarche insertedDemarche;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Demarche createEntity() {
        return new Demarche()
            .date(DEFAULT_DATE)
            .numero(DEFAULT_NUMERO)
            .origine(DEFAULT_ORIGINE)
            .statut(DEFAULT_STATUT)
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
    public static Demarche createUpdatedEntity() {
        return new Demarche()
            .date(UPDATED_DATE)
            .numero(UPDATED_NUMERO)
            .origine(UPDATED_ORIGINE)
            .statut(UPDATED_STATUT)
            .cdAgent(UPDATED_CD_AGENT)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);
    }

    public static void deleteEntities(EntityManager em) {
        try {
            em.deleteAll(Demarche.class).block();
        } catch (Exception e) {
            // It can fail, if other entities are still referring this - it will be removed later.
        }
    }

    @BeforeEach
    void initTest() {
        demarche = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedDemarche != null) {
            demarcheRepository.delete(insertedDemarche).block();
            insertedDemarche = null;
        }
        deleteEntities(em);
    }

    @Test
    void createDemarche() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Demarche
        DemarcheDTO demarcheDTO = demarcheMapper.toDto(demarche);
        var returnedDemarcheDTO = webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(demarcheDTO))
            .exchange()
            .expectStatus()
            .isCreated()
            .expectBody(DemarcheDTO.class)
            .returnResult()
            .getResponseBody();

        // Validate the Demarche in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedDemarche = demarcheMapper.toEntity(returnedDemarcheDTO);
        assertDemarcheUpdatableFieldsEquals(returnedDemarche, getPersistedDemarche(returnedDemarche));

        insertedDemarche = returnedDemarche;
    }

    @Test
    void createDemarcheWithExistingId() throws Exception {
        // Create the Demarche with an existing ID
        demarche.setId(1L);
        DemarcheDTO demarcheDTO = demarcheMapper.toDto(demarche);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(demarcheDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Demarche in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    void getAllDemarches() {
        // Initialize the database
        insertedDemarche = demarcheRepository.save(demarche).block();

        // Get all the demarcheList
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
            .value(hasItem(demarche.getId().intValue()))
            .jsonPath("$.[*].date")
            .value(hasItem(DEFAULT_DATE.toString()))
            .jsonPath("$.[*].numero")
            .value(hasItem(DEFAULT_NUMERO))
            .jsonPath("$.[*].origine")
            .value(hasItem(DEFAULT_ORIGINE.toString()))
            .jsonPath("$.[*].statut")
            .value(hasItem(DEFAULT_STATUT.toString()))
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
    void getDemarche() {
        // Initialize the database
        insertedDemarche = demarcheRepository.save(demarche).block();

        // Get the demarche
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, demarche.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isOk()
            .expectHeader()
            .contentType(MediaType.APPLICATION_JSON)
            .expectBody()
            .jsonPath("$.id")
            .value(is(demarche.getId().intValue()))
            .jsonPath("$.date")
            .value(is(DEFAULT_DATE.toString()))
            .jsonPath("$.numero")
            .value(is(DEFAULT_NUMERO))
            .jsonPath("$.origine")
            .value(is(DEFAULT_ORIGINE.toString()))
            .jsonPath("$.statut")
            .value(is(DEFAULT_STATUT.toString()))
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
    void getNonExistingDemarche() {
        // Get the demarche
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, Long.MAX_VALUE)
            .accept(MediaType.APPLICATION_PROBLEM_JSON)
            .exchange()
            .expectStatus()
            .isNotFound();
    }

    @Test
    void putExistingDemarche() throws Exception {
        // Initialize the database
        insertedDemarche = demarcheRepository.save(demarche).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the demarche
        Demarche updatedDemarche = demarcheRepository.findById(demarche.getId()).block();
        updatedDemarche
            .date(UPDATED_DATE)
            .numero(UPDATED_NUMERO)
            .origine(UPDATED_ORIGINE)
            .statut(UPDATED_STATUT)
            .cdAgent(UPDATED_CD_AGENT)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);
        DemarcheDTO demarcheDTO = demarcheMapper.toDto(updatedDemarche);

        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, demarcheDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(demarcheDTO))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the Demarche in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedDemarcheToMatchAllProperties(updatedDemarche);
    }

    @Test
    void putNonExistingDemarche() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        demarche.setId(longCount.incrementAndGet());

        // Create the Demarche
        DemarcheDTO demarcheDTO = demarcheMapper.toDto(demarche);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, demarcheDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(demarcheDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Demarche in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithIdMismatchDemarche() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        demarche.setId(longCount.incrementAndGet());

        // Create the Demarche
        DemarcheDTO demarcheDTO = demarcheMapper.toDto(demarche);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(demarcheDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Demarche in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithMissingIdPathParamDemarche() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        demarche.setId(longCount.incrementAndGet());

        // Create the Demarche
        DemarcheDTO demarcheDTO = demarcheMapper.toDto(demarche);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(demarcheDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the Demarche in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void partialUpdateDemarcheWithPatch() throws Exception {
        // Initialize the database
        insertedDemarche = demarcheRepository.save(demarche).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the demarche using partial update
        Demarche partialUpdatedDemarche = new Demarche();
        partialUpdatedDemarche.setId(demarche.getId());

        partialUpdatedDemarche
            .numero(UPDATED_NUMERO)
            .origine(UPDATED_ORIGINE)
            .statut(UPDATED_STATUT)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedDemarche.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedDemarche))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the Demarche in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDemarcheUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedDemarche, demarche), getPersistedDemarche(demarche));
    }

    @Test
    void fullUpdateDemarcheWithPatch() throws Exception {
        // Initialize the database
        insertedDemarche = demarcheRepository.save(demarche).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the demarche using partial update
        Demarche partialUpdatedDemarche = new Demarche();
        partialUpdatedDemarche.setId(demarche.getId());

        partialUpdatedDemarche
            .date(UPDATED_DATE)
            .numero(UPDATED_NUMERO)
            .origine(UPDATED_ORIGINE)
            .statut(UPDATED_STATUT)
            .cdAgent(UPDATED_CD_AGENT)
            .userCreation(UPDATED_USER_CREATION)
            .timeCreation(UPDATED_TIME_CREATION)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedDemarche.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedDemarche))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the Demarche in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDemarcheUpdatableFieldsEquals(partialUpdatedDemarche, getPersistedDemarche(partialUpdatedDemarche));
    }

    @Test
    void patchNonExistingDemarche() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        demarche.setId(longCount.incrementAndGet());

        // Create the Demarche
        DemarcheDTO demarcheDTO = demarcheMapper.toDto(demarche);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, demarcheDTO.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(demarcheDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Demarche in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithIdMismatchDemarche() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        demarche.setId(longCount.incrementAndGet());

        // Create the Demarche
        DemarcheDTO demarcheDTO = demarcheMapper.toDto(demarche);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(demarcheDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Demarche in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithMissingIdPathParamDemarche() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        demarche.setId(longCount.incrementAndGet());

        // Create the Demarche
        DemarcheDTO demarcheDTO = demarcheMapper.toDto(demarche);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(demarcheDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the Demarche in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void deleteDemarche() {
        // Initialize the database
        insertedDemarche = demarcheRepository.save(demarche).block();

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the demarche
        webTestClient
            .delete()
            .uri(ENTITY_API_URL_ID, demarche.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isNoContent();

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return demarcheRepository.count().block();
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

    protected Demarche getPersistedDemarche(Demarche demarche) {
        return demarcheRepository.findById(demarche.getId()).block();
    }

    protected void assertPersistedDemarcheToMatchAllProperties(Demarche expectedDemarche) {
        // Test fails because reactive api returns an empty object instead of null
        // assertDemarcheAllPropertiesEquals(expectedDemarche, getPersistedDemarche(expectedDemarche));
        assertDemarcheUpdatableFieldsEquals(expectedDemarche, getPersistedDemarche(expectedDemarche));
    }

    protected void assertPersistedDemarcheToMatchUpdatableProperties(Demarche expectedDemarche) {
        // Test fails because reactive api returns an empty object instead of null
        // assertDemarcheAllUpdatablePropertiesEquals(expectedDemarche, getPersistedDemarche(expectedDemarche));
        assertDemarcheUpdatableFieldsEquals(expectedDemarche, getPersistedDemarche(expectedDemarche));
    }
}
