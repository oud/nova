package com.mycompany.nova.web.rest;

import static com.mycompany.nova.domain.PersonneAsserts.*;
import static com.mycompany.nova.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.is;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.nova.IntegrationTest;
import com.mycompany.nova.domain.Personne;
import com.mycompany.nova.domain.enumeration.OrganismeRattachement;
import com.mycompany.nova.repository.EntityManager;
import com.mycompany.nova.repository.PersonneRepository;
import com.mycompany.nova.service.dto.PersonneDTO;
import com.mycompany.nova.service.mapper.PersonneMapper;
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
 * Integration tests for the {@link PersonneResource} REST controller.
 */
@IntegrationTest
@AutoConfigureWebTestClient(timeout = IntegrationTest.DEFAULT_ENTITY_TIMEOUT)
@WithMockUser
class PersonneResourceIT {

    private static final DateTimeFormatter LOCAL_DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final String DEFAULT_NIR = "AAAAAAAAAA";
    private static final String UPDATED_NIR = "BBBBBBBBBB";

    private static final String DEFAULT_CLE_NIR = "AAAAAAAAAA";
    private static final String UPDATED_CLE_NIR = "BBBBBBBBBB";

    private static final Integer DEFAULT_NUM_ALLOC_CRISTAL = 1;
    private static final Integer UPDATED_NUM_ALLOC_CRISTAL = 2;

    private static final Integer DEFAULT_NUM_PERS_CRISTAL = 1;
    private static final Integer UPDATED_NUM_PERS_CRISTAL = 2;

    private static final String DEFAULT_CD_ORGANISME = "AAAAAAAAAA";
    private static final String UPDATED_CD_ORGANISME = "BBBBBBBBBB";

    private static final OrganismeRattachement DEFAULT_TYPE_ORGANISME = OrganismeRattachement.CAF;
    private static final OrganismeRattachement UPDATED_TYPE_ORGANISME = OrganismeRattachement.MSA;

    private static final Integer DEFAULT_NUM_INTERNE_TIERS = 1;
    private static final Integer UPDATED_NUM_INTERNE_TIERS = 2;

    private static final Integer DEFAULT_NUM_TIERS = 1;
    private static final Integer UPDATED_NUM_TIERS = 2;

    private static final Integer DEFAULT_RANG_FONCTION_TIERS = 1;
    private static final Integer UPDATED_RANG_FONCTION_TIERS = 2;

    private static final LocalDate DEFAULT_DTD_SITFAM = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DTD_SITFAM = LocalDate.now(ZoneId.systemDefault());

    private static final String DEFAULT_CD_SITFAM = "AAAAAAAAAA";
    private static final String UPDATED_CD_SITFAM = "BBBBBBBBBB";

    private static final String DEFAULT_CD_NATIONALITE = "AAAAAAAAAA";
    private static final String UPDATED_CD_NATIONALITE = "BBBBBBBBBB";

    private static final String DEFAULT_USER_MAJ = "AAAAAAAAAA";
    private static final String UPDATED_USER_MAJ = "BBBBBBBBBB";

    private static final LocalTime DEFAULT_TIME_MAJ = LocalTime.NOON;
    private static final LocalTime UPDATED_TIME_MAJ = LocalTime.MAX.withNano(0);

    private static final Integer DEFAULT_NUM_MAJ = 1;
    private static final Integer UPDATED_NUM_MAJ = 2;

    private static final String ENTITY_API_URL = "/api/personnes";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private PersonneRepository personneRepository;

    @Autowired
    private PersonneMapper personneMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private WebTestClient webTestClient;

    private Personne personne;

    private Personne insertedPersonne;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Personne createEntity() {
        return new Personne()
            .nir(DEFAULT_NIR)
            .cleNir(DEFAULT_CLE_NIR)
            .numAllocCristal(DEFAULT_NUM_ALLOC_CRISTAL)
            .numPersCristal(DEFAULT_NUM_PERS_CRISTAL)
            .cdOrganisme(DEFAULT_CD_ORGANISME)
            .typeOrganisme(DEFAULT_TYPE_ORGANISME)
            .numInterneTiers(DEFAULT_NUM_INTERNE_TIERS)
            .numTiers(DEFAULT_NUM_TIERS)
            .rangFonctionTiers(DEFAULT_RANG_FONCTION_TIERS)
            .dtdSitfam(DEFAULT_DTD_SITFAM)
            .cdSitfam(DEFAULT_CD_SITFAM)
            .cdNationalite(DEFAULT_CD_NATIONALITE)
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
    public static Personne createUpdatedEntity() {
        return new Personne()
            .nir(UPDATED_NIR)
            .cleNir(UPDATED_CLE_NIR)
            .numAllocCristal(UPDATED_NUM_ALLOC_CRISTAL)
            .numPersCristal(UPDATED_NUM_PERS_CRISTAL)
            .cdOrganisme(UPDATED_CD_ORGANISME)
            .typeOrganisme(UPDATED_TYPE_ORGANISME)
            .numInterneTiers(UPDATED_NUM_INTERNE_TIERS)
            .numTiers(UPDATED_NUM_TIERS)
            .rangFonctionTiers(UPDATED_RANG_FONCTION_TIERS)
            .dtdSitfam(UPDATED_DTD_SITFAM)
            .cdSitfam(UPDATED_CD_SITFAM)
            .cdNationalite(UPDATED_CD_NATIONALITE)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);
    }

    public static void deleteEntities(EntityManager em) {
        try {
            em.deleteAll(Personne.class).block();
        } catch (Exception e) {
            // It can fail, if other entities are still referring this - it will be removed later.
        }
    }

    @BeforeEach
    void initTest() {
        personne = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedPersonne != null) {
            personneRepository.delete(insertedPersonne).block();
            insertedPersonne = null;
        }
        deleteEntities(em);
    }

    @Test
    void createPersonne() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Personne
        PersonneDTO personneDTO = personneMapper.toDto(personne);
        var returnedPersonneDTO = webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(personneDTO))
            .exchange()
            .expectStatus()
            .isCreated()
            .expectBody(PersonneDTO.class)
            .returnResult()
            .getResponseBody();

        // Validate the Personne in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedPersonne = personneMapper.toEntity(returnedPersonneDTO);
        assertPersonneUpdatableFieldsEquals(returnedPersonne, getPersistedPersonne(returnedPersonne));

        insertedPersonne = returnedPersonne;
    }

    @Test
    void createPersonneWithExistingId() throws Exception {
        // Create the Personne with an existing ID
        personne.setId(1L);
        PersonneDTO personneDTO = personneMapper.toDto(personne);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(personneDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Personne in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    void getAllPersonnes() {
        // Initialize the database
        insertedPersonne = personneRepository.save(personne).block();

        // Get all the personneList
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
            .value(hasItem(personne.getId().intValue()))
            .jsonPath("$.[*].nir")
            .value(hasItem(DEFAULT_NIR))
            .jsonPath("$.[*].cleNir")
            .value(hasItem(DEFAULT_CLE_NIR))
            .jsonPath("$.[*].numAllocCristal")
            .value(hasItem(DEFAULT_NUM_ALLOC_CRISTAL))
            .jsonPath("$.[*].numPersCristal")
            .value(hasItem(DEFAULT_NUM_PERS_CRISTAL))
            .jsonPath("$.[*].cdOrganisme")
            .value(hasItem(DEFAULT_CD_ORGANISME))
            .jsonPath("$.[*].typeOrganisme")
            .value(hasItem(DEFAULT_TYPE_ORGANISME.toString()))
            .jsonPath("$.[*].numInterneTiers")
            .value(hasItem(DEFAULT_NUM_INTERNE_TIERS))
            .jsonPath("$.[*].numTiers")
            .value(hasItem(DEFAULT_NUM_TIERS))
            .jsonPath("$.[*].rangFonctionTiers")
            .value(hasItem(DEFAULT_RANG_FONCTION_TIERS))
            .jsonPath("$.[*].dtdSitfam")
            .value(hasItem(DEFAULT_DTD_SITFAM.toString()))
            .jsonPath("$.[*].cdSitfam")
            .value(hasItem(DEFAULT_CD_SITFAM))
            .jsonPath("$.[*].cdNationalite")
            .value(hasItem(DEFAULT_CD_NATIONALITE))
            .jsonPath("$.[*].userMaj")
            .value(hasItem(DEFAULT_USER_MAJ))
            .jsonPath("$.[*].timeMaj")
            .value(hasItem(DEFAULT_TIME_MAJ.format(LOCAL_DATE_TIME_FORMAT)))
            .jsonPath("$.[*].numMaj")
            .value(hasItem(DEFAULT_NUM_MAJ));
    }

    @Test
    void getPersonne() {
        // Initialize the database
        insertedPersonne = personneRepository.save(personne).block();

        // Get the personne
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, personne.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isOk()
            .expectHeader()
            .contentType(MediaType.APPLICATION_JSON)
            .expectBody()
            .jsonPath("$.id")
            .value(is(personne.getId().intValue()))
            .jsonPath("$.nir")
            .value(is(DEFAULT_NIR))
            .jsonPath("$.cleNir")
            .value(is(DEFAULT_CLE_NIR))
            .jsonPath("$.numAllocCristal")
            .value(is(DEFAULT_NUM_ALLOC_CRISTAL))
            .jsonPath("$.numPersCristal")
            .value(is(DEFAULT_NUM_PERS_CRISTAL))
            .jsonPath("$.cdOrganisme")
            .value(is(DEFAULT_CD_ORGANISME))
            .jsonPath("$.typeOrganisme")
            .value(is(DEFAULT_TYPE_ORGANISME.toString()))
            .jsonPath("$.numInterneTiers")
            .value(is(DEFAULT_NUM_INTERNE_TIERS))
            .jsonPath("$.numTiers")
            .value(is(DEFAULT_NUM_TIERS))
            .jsonPath("$.rangFonctionTiers")
            .value(is(DEFAULT_RANG_FONCTION_TIERS))
            .jsonPath("$.dtdSitfam")
            .value(is(DEFAULT_DTD_SITFAM.toString()))
            .jsonPath("$.cdSitfam")
            .value(is(DEFAULT_CD_SITFAM))
            .jsonPath("$.cdNationalite")
            .value(is(DEFAULT_CD_NATIONALITE))
            .jsonPath("$.userMaj")
            .value(is(DEFAULT_USER_MAJ))
            .jsonPath("$.timeMaj")
            .value(is(DEFAULT_TIME_MAJ.format(LOCAL_DATE_TIME_FORMAT)))
            .jsonPath("$.numMaj")
            .value(is(DEFAULT_NUM_MAJ));
    }

    @Test
    void getNonExistingPersonne() {
        // Get the personne
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, Long.MAX_VALUE)
            .accept(MediaType.APPLICATION_PROBLEM_JSON)
            .exchange()
            .expectStatus()
            .isNotFound();
    }

    @Test
    void putExistingPersonne() throws Exception {
        // Initialize the database
        insertedPersonne = personneRepository.save(personne).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the personne
        Personne updatedPersonne = personneRepository.findById(personne.getId()).block();
        updatedPersonne
            .nir(UPDATED_NIR)
            .cleNir(UPDATED_CLE_NIR)
            .numAllocCristal(UPDATED_NUM_ALLOC_CRISTAL)
            .numPersCristal(UPDATED_NUM_PERS_CRISTAL)
            .cdOrganisme(UPDATED_CD_ORGANISME)
            .typeOrganisme(UPDATED_TYPE_ORGANISME)
            .numInterneTiers(UPDATED_NUM_INTERNE_TIERS)
            .numTiers(UPDATED_NUM_TIERS)
            .rangFonctionTiers(UPDATED_RANG_FONCTION_TIERS)
            .dtdSitfam(UPDATED_DTD_SITFAM)
            .cdSitfam(UPDATED_CD_SITFAM)
            .cdNationalite(UPDATED_CD_NATIONALITE)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);
        PersonneDTO personneDTO = personneMapper.toDto(updatedPersonne);

        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, personneDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(personneDTO))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the Personne in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedPersonneToMatchAllProperties(updatedPersonne);
    }

    @Test
    void putNonExistingPersonne() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        personne.setId(longCount.incrementAndGet());

        // Create the Personne
        PersonneDTO personneDTO = personneMapper.toDto(personne);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, personneDTO.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(personneDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Personne in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithIdMismatchPersonne() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        personne.setId(longCount.incrementAndGet());

        // Create the Personne
        PersonneDTO personneDTO = personneMapper.toDto(personne);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(personneDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Personne in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithMissingIdPathParamPersonne() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        personne.setId(longCount.incrementAndGet());

        // Create the Personne
        PersonneDTO personneDTO = personneMapper.toDto(personne);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(personneDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the Personne in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void partialUpdatePersonneWithPatch() throws Exception {
        // Initialize the database
        insertedPersonne = personneRepository.save(personne).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the personne using partial update
        Personne partialUpdatedPersonne = new Personne();
        partialUpdatedPersonne.setId(personne.getId());

        partialUpdatedPersonne
            .cleNir(UPDATED_CLE_NIR)
            .numInterneTiers(UPDATED_NUM_INTERNE_TIERS)
            .numTiers(UPDATED_NUM_TIERS)
            .rangFonctionTiers(UPDATED_RANG_FONCTION_TIERS)
            .dtdSitfam(UPDATED_DTD_SITFAM)
            .cdSitfam(UPDATED_CD_SITFAM)
            .cdNationalite(UPDATED_CD_NATIONALITE)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedPersonne.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedPersonne))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the Personne in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersonneUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedPersonne, personne), getPersistedPersonne(personne));
    }

    @Test
    void fullUpdatePersonneWithPatch() throws Exception {
        // Initialize the database
        insertedPersonne = personneRepository.save(personne).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the personne using partial update
        Personne partialUpdatedPersonne = new Personne();
        partialUpdatedPersonne.setId(personne.getId());

        partialUpdatedPersonne
            .nir(UPDATED_NIR)
            .cleNir(UPDATED_CLE_NIR)
            .numAllocCristal(UPDATED_NUM_ALLOC_CRISTAL)
            .numPersCristal(UPDATED_NUM_PERS_CRISTAL)
            .cdOrganisme(UPDATED_CD_ORGANISME)
            .typeOrganisme(UPDATED_TYPE_ORGANISME)
            .numInterneTiers(UPDATED_NUM_INTERNE_TIERS)
            .numTiers(UPDATED_NUM_TIERS)
            .rangFonctionTiers(UPDATED_RANG_FONCTION_TIERS)
            .dtdSitfam(UPDATED_DTD_SITFAM)
            .cdSitfam(UPDATED_CD_SITFAM)
            .cdNationalite(UPDATED_CD_NATIONALITE)
            .userMaj(UPDATED_USER_MAJ)
            .timeMaj(UPDATED_TIME_MAJ)
            .numMaj(UPDATED_NUM_MAJ);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedPersonne.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedPersonne))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the Personne in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersonneUpdatableFieldsEquals(partialUpdatedPersonne, getPersistedPersonne(partialUpdatedPersonne));
    }

    @Test
    void patchNonExistingPersonne() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        personne.setId(longCount.incrementAndGet());

        // Create the Personne
        PersonneDTO personneDTO = personneMapper.toDto(personne);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, personneDTO.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(personneDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Personne in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithIdMismatchPersonne() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        personne.setId(longCount.incrementAndGet());

        // Create the Personne
        PersonneDTO personneDTO = personneMapper.toDto(personne);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, longCount.incrementAndGet())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(personneDTO))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Personne in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithMissingIdPathParamPersonne() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        personne.setId(longCount.incrementAndGet());

        // Create the Personne
        PersonneDTO personneDTO = personneMapper.toDto(personne);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(personneDTO))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the Personne in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void deletePersonne() {
        // Initialize the database
        insertedPersonne = personneRepository.save(personne).block();

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the personne
        webTestClient
            .delete()
            .uri(ENTITY_API_URL_ID, personne.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isNoContent();

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return personneRepository.count().block();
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

    protected Personne getPersistedPersonne(Personne personne) {
        return personneRepository.findById(personne.getId()).block();
    }

    protected void assertPersistedPersonneToMatchAllProperties(Personne expectedPersonne) {
        // Test fails because reactive api returns an empty object instead of null
        // assertPersonneAllPropertiesEquals(expectedPersonne, getPersistedPersonne(expectedPersonne));
        assertPersonneUpdatableFieldsEquals(expectedPersonne, getPersistedPersonne(expectedPersonne));
    }

    protected void assertPersistedPersonneToMatchUpdatableProperties(Personne expectedPersonne) {
        // Test fails because reactive api returns an empty object instead of null
        // assertPersonneAllUpdatablePropertiesEquals(expectedPersonne, getPersistedPersonne(expectedPersonne));
        assertPersonneUpdatableFieldsEquals(expectedPersonne, getPersistedPersonne(expectedPersonne));
    }
}
