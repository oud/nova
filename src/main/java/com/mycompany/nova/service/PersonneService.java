package com.mycompany.nova.service;

import com.mycompany.nova.service.dto.PersonneDTO;
import org.springframework.data.domain.Pageable;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Interface for managing {@link com.mycompany.nova.domain.Personne}.
 */
public interface PersonneService {
    /**
     * Save a personne.
     *
     * @param personneDTO the entity to save.
     * @return the persisted entity.
     */
    Mono<PersonneDTO> save(PersonneDTO personneDTO);

    /**
     * Updates a personne.
     *
     * @param personneDTO the entity to update.
     * @return the persisted entity.
     */
    Mono<PersonneDTO> update(PersonneDTO personneDTO);

    /**
     * Partially updates a personne.
     *
     * @param personneDTO the entity to update partially.
     * @return the persisted entity.
     */
    Mono<PersonneDTO> partialUpdate(PersonneDTO personneDTO);

    /**
     * Get all the personnes.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Flux<PersonneDTO> findAll(Pageable pageable);

    /**
     * Returns the number of personnes available.
     * @return the number of entities in the database.
     *
     */
    Mono<Long> countAll();

    /**
     * Get the "id" personne.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Mono<PersonneDTO> findOne(Long id);

    /**
     * Delete the "id" personne.
     *
     * @param id the id of the entity.
     * @return a Mono to signal the deletion
     */
    Mono<Void> delete(Long id);
}
